package com.unified.music.daemon.services;

import javax.annotation.PostConstruct;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Response;

import org.apache.log4j.MDC;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.cms.common.endpoint.InvitationEndpoint;
import com.unified.cms.common.model.ResponseEntity;
import com.unified.music.api_client.DownloadedBundleServicesApi;
import com.unified.music.api_client.DownloadedContentServicesApi;
import com.unified.music.api_client.model.ApiResponseBoolean;

/**
 * Services for calling API operations
 * @author ym_low
 * 
 */
@Service
public class ApiServices {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${music-suite.api.url}")
	private String url;
	
	@Value("${api.global.channel.id}")
	private int channelId;
	
	@Value("${cms-invitation.api.url}")
	private String cmsInvitationUrl;
	
	@Value("${api.connect.timeout.milliseconds}")
	private int apiConnectTimeout;
	
	@Value("${api.read.timeout.milliseconds}")
	private int apiReadTimeout;
	
	@Value("${api.write.timeout.milliseconds}")
	private int apiWriteTimeout;
	
	private static final String serviceCode = "rbt"; 
	
	
	private DownloadedContentServicesApi downloadedContentServicesApi = null;
	private DownloadedBundleServicesApi downloadedBundleServicesApi = null;
	
	private InvitationEndpoint invitationEndpoint = null;
	@PostConstruct
	public void init() {
		ApiClient apiClient = new ApiClient();
		apiClient.setBasePath(url);
		apiClient.setConnectTimeout(apiConnectTimeout);
		apiClient.setReadTimeout(apiReadTimeout);
		apiClient.setWriteTimeout(apiWriteTimeout);

		downloadedContentServicesApi = new DownloadedContentServicesApi(apiClient);
		downloadedBundleServicesApi = new DownloadedBundleServicesApi(apiClient);
		
		Client client = ClientBuilder.newClient();
    	WebTarget target = client.target(this.cmsInvitationUrl);
    	
    	this.invitationEndpoint = WebResourceFactory.newResource(InvitationEndpoint.class, target);
	}
	
	/**
	 * Renews selected downloaded content through API
	 * @param msisdn
	 * @param downloadedContentId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalContentWrite(String referenceId, Long msisdn, Long downloadedContentId){
		int responseCode = -1;
		try {
			MDC.put("refId", referenceId);
			ApiResponseBoolean resp = downloadedContentServicesApi.insertRenewalByService(referenceId, serviceCode, 
					msisdn, downloadedContentId, channelId, null, null);
			responseCode = resp.getCode();
			logger.info("downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("ERROR", e);
			logger.error("Erroneous msisdn: {}, downloadedContentId: {}.", msisdn, downloadedContentId);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}
	}
	
	/**
	 * Renews selected downloaded bundle through API
	 * @param msisdn
	 * @param downloadedBundleId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalBundleWrite(String referenceId, Long msisdn, Long downloadedBundleId) {
		int responseCode = -1;
		try {
			MDC.put("refId", referenceId);
			ApiResponseBoolean resp = downloadedBundleServicesApi.insertRenewal(referenceId, msisdn,
					downloadedBundleId, channelId, null, null);
			responseCode = resp.getCode();
			logger.info("downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("Erroneous msisdn: {}, downloadedBundleId: {}.", msisdn, downloadedBundleId, e);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}
	}
	
	/**
	 * Sends SMS reminder request event trigger for selected content through API
	 * @param msisdn
	 * @param downloadedContentId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalReminderContentWrite(String referenceId, Long msisdn, Long downloadedContentId){
		int responseCode = -1;
		try {
			MDC.put("refId", referenceId);
			ApiResponseBoolean resp = downloadedContentServicesApi.triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId, (long)channelId);
			responseCode = resp.getCode();
			logger.info("downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("Erroneous msisdn: {}, downloadedContentId: {}.", msisdn, downloadedContentId, e);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}

	}
	
	/**
	 * Sends SMS reminder request event trigger for selected bundle through API
	 * @param msisdn
	 * @param downloadedBundleId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalReminderBundleWrite(String referenceId, Long msisdn, Long downloadedBundleId){
		int responseCode = -1;
		try {
			MDC.put("refId", referenceId);
			ApiResponseBoolean resp = downloadedBundleServicesApi.triggerUpsReminder(referenceId, msisdn, downloadedBundleId, (long)channelId);
			responseCode = resp.getCode();
			logger.info("downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("Erroneous msisdn: {}, downloadedBundleId: {}.", msisdn, downloadedBundleId, e);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}
	}
	
	/**
	 * 
	 * @param referenceId
	 * @param msisdn
	 * @param contentId
	 * @param channelId
	 * @param servicePackageId
	 * @param expiryDate
	 * @return
	 * @throws ApiException
	 */
	public int downloadRbtContentWrite(String referenceId, Long msisdn, Long contentId, int channelId, int servicePackageId, 
			String expiryDate) {
		
		int responseCode = -1;
		
		// insertByService(
		//	String referenceId, String serviceCode, Long msisdn, Long contentId, Integer channelId, 
		//  Boolean charged, Integer servicePackageId, Boolean renewable, Long gifterMsisdn, 
		//  Boolean autoSubscribe, Long campaignId, Integer dayLifecycle, String expiryDate, 
		// Integer errorCode, String errorDescription)
		
		try{
			MDC.put("refId", referenceId);
			ApiResponseBoolean resp = downloadedContentServicesApi.insertByService(
				referenceId, serviceCode, msisdn, contentId, channelId, 
				true, servicePackageId, true, null, 
				true, null, null, expiryDate,
				null, null);
			responseCode = resp.getCode();
			logger.debug("contentId: {}, msisdn: {}, returned response code: {}", contentId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("Erroneous msisdn: {}, contentId: {}.", msisdn, contentId, e);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}

	}
	
	public String sendDownloadInvitation(String referenceId, String transactionId, Long msisdn, String message){
		
		String responseCode = null;
		
		Response response = this.invitationEndpoint.invite(referenceId, transactionId, 20, "RBT_DOWNLOAD", msisdn.toString(), message);
				
		if(response.hasEntity()){
			response.bufferEntity();
			
			ResponseEntity entity = response.readEntity(ResponseEntity.class);
			
			responseCode = entity.getHeader().getResultCode();
			String responseDesc = entity.getHeader().getResultDesc();
			
			logger.info("Invitation response: code = {}, desc = {} ", responseCode, responseDesc);
		}else{
			logger.warn("Invitation has no Entity. HTTP response code: {}", response.getStatus());
		}
		
		return responseCode;
			
	}
	
	
	
	
	public int downloadRbtBundleWrite(String referenceId, Long msisdn, Long bundleId, int channelId, int servicePackageId, 
			String expiryDate) {
		
		int responseCode = -1;
		
		
		
		try{
			MDC.put("refId", referenceId);
//			insert(referenceId, msisdn, bundleId, channelId, 
//					charged, servicePackageId, renewable, gifterMsisdn, 
//					bundleItemIds, autoSubscribe, campaignId, dayLifecycle, expiryDate, 
//					errorCode, errorDescription)			
			ApiResponseBoolean resp = downloadedBundleServicesApi.insert(
					referenceId, msisdn, bundleId, channelId, 
					true, servicePackageId, true, null, 
					null, true, null, null, expiryDate, // TODO: why campaign ID is NULL ?
					null, null);
			
			responseCode = resp.getCode();
			logger.debug("bundleId: {}, msisdn: {}, returned response code: {}", bundleId, msisdn, responseCode);
			return responseCode;
		}
		catch(ApiException e) {
			logger.error("Erroneous msisdn: {}, bundleId: {}.", msisdn, bundleId, e);
			logger.warn("Continuing progress...");
			return responseCode;
		}
		finally {
			MDC.remove("refId");
		}

	}
	
}


