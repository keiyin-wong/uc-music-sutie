package com.unified.music.api.services;

import java.io.IOException;
import java.sql.SQLException;

import javax.annotation.PostConstruct;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.ClientRequestContext;
import javax.ws.rs.client.ClientRequestFilter;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Response;

import org.apache.commons.codec.binary.Base64;
import org.glassfish.jersey.client.authentication.HttpAuthenticationFeature;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.rest.spec.model.SubscribeRequest;
import com.unified.ups.rest.spec.model.SubscribeResponse;
import com.unified.ups.rest.spec.model.SwitchBundleRequest;
import com.unified.ups.rest.spec.model.TerminateRequest;
import com.unified.ups.rest.spec.model.TerminateRequestByGroupId;
import com.unified.ups.rest.spec.model.TerminateResponse;
import com.unified.ups.rest.spec.resources.QueryEndpoint;
import com.unified.ups.rest.spec.resources.SubscriptionEndpoint;

@Service
public class UpsServices {
	
	@Autowired
	ProfileDAO profileDAO;
	
    @Value("${ups-rest.url}") private String upsRestUrl;
    @Value("${ups-rest.username}") private String upsUsername;
    @Value("${ups-rest.password}") private String upsPassword;
    @Value("${ups-rest.apiKey}") private String upsApiKey;
    
    @Value("${ups-rest.default.bundle-group-id}") private int upsDefaultBundleGroup;
    @Value("${ups-rest.default.bundle-id}") private int upsDefaultBundle;
    @Value("${ups-rest.default.channel-id}") private int upsDefaultChannelId;
    
    private String upsBasicAuth;
    private SubscriptionEndpoint upsSubscriptionEndpoint;
    private QueryEndpoint upsQueryEndpoint;
    
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    @PostConstruct
    public void init(){
    	// TODO more configuration
		HttpAuthenticationFeature basicAuth = HttpAuthenticationFeature.basic(upsUsername, upsPassword);

		Client client = ClientBuilder.newBuilder()
				.register(basicAuth)
				.register(new ApiKeyHeaderRequestFilter())
				.build();
    	WebTarget target = client.target(this.upsRestUrl);



    	
    	this.upsSubscriptionEndpoint = WebResourceFactory.newResource(SubscriptionEndpoint.class, target);
    	this.upsQueryEndpoint = WebResourceFactory.newResource(QueryEndpoint.class, target);
    }
    
	public Response query(String referenceId, long msisdn) {
		return this.upsQueryEndpoint.query( referenceId, "" + msisdn, null, upsDefaultChannelId);
	}
	
	public Response subscribe(SubscribeRequest subRequest) {
		return this.upsSubscriptionEndpoint.subscribe(subRequest);
	}
	
	public Response switchBundle(SwitchBundleRequest switchRequest) {
		return this.upsSubscriptionEndpoint.switchBundle(switchRequest);
	}
	
	public Response terminate(TerminateRequest termRequest) {
		return this.upsSubscriptionEndpoint.terminate(termRequest);
	}
	
	public Response terminateByGroup(TerminateRequestByGroupId termRequest) {
		return this.upsSubscriptionEndpoint.terminateByGroup(termRequest);
	}
	
	public boolean triggerUpsSub(String referenceId, long msisdn, int mappedUpsChannelId, int servicePackageId, int queueId, int languageId)
			throws SQLException {
		
		int bundleId = getUpsBundleIdByServicePackageId(servicePackageId);
		
		SubscribeRequest subRequest = new SubscribeRequest();
		subRequest.setReferenceId(referenceId);
		subRequest.setChannel(mappedUpsChannelId);  
		subRequest.setBundleId(bundleId);  
		subRequest.setMsisdn("" + msisdn );
		
		if(languageId > 0){
			subRequest.setLanguageId(languageId);			
		}
		
		logger.info("Sending subscription request to UPS: msisdn: {}, channelId: {}, bundleId: {}, languageId: {}", 
				msisdn, mappedUpsChannelId, bundleId, languageId);
		
		Response upsResponse = this.upsSubscriptionEndpoint.subscribe(subRequest);
		if(upsResponse.hasEntity()){
			upsResponse.bufferEntity();
			SubscribeResponse subResponse = upsResponse.readEntity(SubscribeResponse.class);
			String resultCode = subResponse.getResultCode();
			logger.info("UPS subscription response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
			
			if(resultCode.equals("0")){
				// success
				logger.info("ProfileExtension not exist and autoSubscribe is TRUE. Download re-queued and subscription triggered. Processing of request END.");
			}else{
				if(queueId > 0){
					logger.info("Failed to trigger autoSubscribe to UPS, flag DownloadQueue entry to CANCELED");
					int rowUpdated = this.profileDAO.getDownloadQueueMapper().updateDownloadQueueStatusById(queueId, 3); // 3 - Canceled
					logger.info("Success flag queueDownload to CANCELED: {}", (rowUpdated > 0));
				}
				
				return false;
			}
		}
		return true;
	}
	
	public boolean triggerSwitchUpsBundle(String referenceId, long msisdn, int mappedUpsChannelId, int servicePackageId, int queueId, int languageId) throws SQLException {
		
		int bundleId = getUpsBundleIdByServicePackageId(servicePackageId);
		if(bundleId == this.upsDefaultBundle) {
			logger.warn("Failed to map source UPS bundle ID for switchBundle, request failed. Content purchase not proceed.");
			return false;
		}
		
		SwitchBundleRequest switchRequest = new SwitchBundleRequest();
		switchRequest.setReferenceId(referenceId);
		switchRequest.setChannel(mappedUpsChannelId);           					  
		switchRequest.setMsisdn("" + msisdn );                    			
		switchRequest.setSourceBundleId(bundleId);
		switchRequest.setDestinationBundleId(bundleId);
		if(languageId > 0){
			switchRequest.setLanguageId(languageId);
		}
		
		Response upsResponse = switchBundle(switchRequest);
		
		if(upsResponse.hasEntity()){
			upsResponse.bufferEntity();
			SubscribeResponse subResponse = upsResponse.readEntity(SubscribeResponse.class);
			String resultCode = subResponse.getResultCode();
			logger.info("UPS subscription response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
			if(resultCode.equals("0")){
				// success
				logger.info("ProfileExtension does not match and autoSubscribe is TRUE. Download re-queued and switchBundle triggered. Processing of request END.");
			}
			else{
				if(queueId > 0){
					logger.info("Failed to trigger autoSubscribe to UPS, flag DownloadQueue entry to CANCELED");
					int rowUpdated = this.profileDAO.getDownloadQueueMapper().updateDownloadQueueStatusById(queueId, 3); // 3 - Canceled
					logger.info("Success flag queueDownload to CANCELED: {}", (rowUpdated > 0));
				}
				
				return false;
			}
		}
		
		return true;
	}
	
	public void triggerUpsTermination(String referenceId, long msisdn, int servicePackageId, int upsChannelId, int languageId) throws SQLException {
		
		int bundleId = getUpsBundleIdByServicePackageId(servicePackageId);
		
		TerminateRequest termRequest = new TerminateRequest();            	
		termRequest.setReferenceId(referenceId);
		termRequest.setChannel(upsChannelId);  
		termRequest.setBundleId(bundleId);
		termRequest.setMsisdn("" + msisdn);
		if(languageId > 0){
			termRequest.setLanguageId(languageId);
		}
		
		logger.info("Sending termination request to UPS: msisdn: {}, channelId: {}, bundleId: {}, languageId: {}", 
				msisdn, upsChannelId, bundleId, languageId);
		
		Response upsResponse = terminate(termRequest);
		
		if(upsResponse.hasEntity()){
			upsResponse.bufferEntity();
			TerminateResponse termResponse = upsResponse.readEntity(TerminateResponse.class);
			String resultCode = termResponse.getResultCode();
			logger.info("UPS termination response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
			
			if(resultCode.equals("0")){
				// success
				logger.info("Termination triggered to UPS and accepted.");
			}else{
				logger.warn("Failed to trigger Termination to UPS. resultCode = {}, resultDesc = {}", resultCode, termResponse.getResultDesc());    					
			}
		}
	}
	
	public void triggerUpsTerminationByGroup(String referenceId, long msisdn, int upsChannelId, int languageId) {
		TerminateRequestByGroupId termRequest = new TerminateRequestByGroupId(
				referenceId, "" + msisdn, this.upsDefaultBundleGroup, upsChannelId, null, languageId);;
		if(languageId > 0){
			termRequest.setLanguageId(languageId);
		}
		
		logger.info("Sending terminationByGroup request to UPS: msisdn: {}, channelId: {}, groupId: {}, languageId: {}", 
				msisdn, upsChannelId, this.upsDefaultBundleGroup, languageId);
		
		Response upsResponse = terminateByGroup(termRequest);
		
		if(upsResponse.hasEntity()){
			upsResponse.bufferEntity();
			TerminateResponse termResponse = upsResponse.readEntity(TerminateResponse.class);
			String resultCode = termResponse.getResultCode();
			logger.info("UPS terminationByGroup response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
			
			if(resultCode.equals("0")){
				// success
				logger.info("TerminationByGroup triggered to UPS and accepted.");
			}else{
				logger.warn("Failed to trigger TerminationByGroup to UPS. resultCode = {}, resultDesc = {}", resultCode, termResponse.getResultDesc());    					
			}
		}
	}

	private int getUpsBundleIdByServicePackageId(int servicePackageId) throws SQLException {
		int bundleId = this.upsDefaultBundle;
    	ServicePackageExtension upsBundleId = 
				this.profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
						servicePackageId, MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_UPS_BUNDLE_ID);
    	if(upsBundleId != null){
			bundleId = Integer.parseInt( upsBundleId.getValue1() );
		}
    	return bundleId;
	}

	class ApiKeyHeaderRequestFilter implements ClientRequestFilter {
		@Override
		public void filter(ClientRequestContext requestContext) throws IOException {
			requestContext.getHeaders().add("apiKey", upsApiKey);
		}
	}
	
}
