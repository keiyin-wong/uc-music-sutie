package com.unified.music.api.utils;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import javax.annotation.PostConstruct;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.unified.cms.common.endpoint.QueryEndpoint;
import com.unified.cms.common.endpoint.UpdateEndpoint;
import com.unified.cms.common.model.Campaign;
import com.unified.cms.common.model.CampaignExtension;
import com.unified.cms.common.model.CriteriaParam;
import com.unified.cms.common.model.ResponseEntity;
import com.unified.cms.common.util.JsonUtils;
import com.unified.ups.rest.spec.resources.SubscriptionEndpoint;

@Component
public class CmsAdapter {
	
	private final Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${cms.query.endpoint.url}")
	private String cmsQueryEndpointUrl;
	
	@Value("${cms.update.endpoint.url}")
	private String cmsUpdateEndpointUrl;	
	
	private QueryEndpoint cmsQueryEndpoint;
	private UpdateEndpoint cmsUpdateEndpoint;
	
	private AtomicLong requestIdCounter;
	
	@PostConstruct
    public void init(){
		Client client = ClientBuilder.newClient();
		
		// TODO more config
    	WebTarget queryTarget = client.target(this.cmsQueryEndpointUrl);    	
		this.cmsQueryEndpoint = WebResourceFactory.newResource(QueryEndpoint.class, queryTarget);
		
		WebTarget updateTarget = client.target(this.cmsQueryEndpointUrl);    	
		this.cmsUpdateEndpoint = WebResourceFactory.newResource(UpdateEndpoint.class, updateTarget);
		
		requestIdCounter = new AtomicLong(System.currentTimeMillis());
	}
	
	/**
	 * 
	 * @param referenceId
	 * @param msisdn
	 * @param serviceId
	 * @param action
	 * @param String joinType
	 * @return albumId to campaignId mapping
	 */
	public Multimap<Long, Long> getEligibleCampaignAlbumId(String referenceId, String msisdn, int serviceId, String action, String joinType){
		
		return getEligibleCampaignAttributeValue(referenceId, msisdn, serviceId, action, joinType, "ALBUM_ID");		
	}
	
	/**
	 * 
	 * @param referenceId
	 * @param msisdn
	 * @param serviceId
	 * @param action
	 * @param String joinType
	 * @return albumId to campaignId mapping
	 */
	public Multimap<Long, Long> getEligibleCampaignBundleId(String referenceId, String msisdn, int serviceId, String action, String joinType){
		
		return getEligibleCampaignAttributeValue(referenceId, msisdn, serviceId, action, joinType, "BUNDLE_ID");		
	}
	
	public Multimap<Long, Long> getEligibleCampaignBundleListId(String referenceId, String msisdn, int serviceId, String action, String joinType){
		
		return getEligibleCampaignAttributeValue(referenceId, msisdn, serviceId, action, joinType, "BUNDLE_LIST_ID");

	}
	
	
	private Multimap<Long, Long> getEligibleCampaignAttributeValue(String referenceId, String msisdn, int serviceId, String action, String joinType, String attributeName){
		
		Multimap<Long, Long> eligibleCampaign = ArrayListMultimap.create();
		
		String reqId = "req-" + requestIdCounter.incrementAndGet();
		
		CriteriaParam criterias = new CriteriaParam();
		criterias.setMsid(msisdn);
		if(joinType != null){
			criterias.setJoinType(joinType);
		}
		
		Response response = this.cmsQueryEndpoint.getCampaigns(referenceId, reqId, serviceId, action, criterias);
		
		if (response.getStatus() != Response.Status.OK.getStatusCode()){
			logger.warn("Failed to query cmsQueryEndpoint. Proceed as no campaign matched.");
		}else{
			ResponseEntity responseEntity = response.readEntity(ResponseEntity.class);
			
			logger.debug("ResponseEntity: {}", responseEntity);
			
			if(responseEntity != null && responseEntity.getBody() != null && 
					responseEntity.getBody().getCampaigns() != null && !responseEntity.getBody().getCampaigns().isEmpty()){
				
				List<Campaign> campaignList = responseEntity.getBody().getCampaigns();
				
				for (Campaign campaign : campaignList) {
					List<CampaignExtension> extensionSettingList = campaign.getExtensions();
					if(extensionSettingList != null && !extensionSettingList.isEmpty()){
						for (CampaignExtension campaignExtension : extensionSettingList) {
							if(campaignExtension.getCampaignInfoType().equals(attributeName)){
								
								String attrValue = campaignExtension.getCampaignExtValue1();								
								eligibleCampaign.put(Long.valueOf( attrValue ) , Long.valueOf( campaign.getId() ));
								
								logger.info("Eligible for {} = {} , CampaignId = {}", attributeName, attrValue, campaign.getId());
							}						
						}
					}
				}
			}else{
				logger.info("No matched campaign.");
			}
		}
		
		logger.info("Eligible campaigns: {}", eligibleCampaign);
		
		return eligibleCampaign;
	}
	
	
	
	
	
	public class CampaignDetails{
		private long campaignId;
		private long albumId;
		
		public long getCampaignId() {
			return campaignId;
		}
		public long getAlbumId() {
			return albumId;
		}
		public void setCampaignId(long campaignId) {
			this.campaignId = campaignId;
		}
		public void setAlbumId(long albumId) {
			this.albumId = albumId;
		}	
	}
}
