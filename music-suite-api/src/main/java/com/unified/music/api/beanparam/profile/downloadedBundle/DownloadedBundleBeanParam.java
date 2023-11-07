package com.unified.music.api.beanparam.profile.downloadedBundle;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;


@ToString
public class DownloadedBundleBeanParam{
    
    @ApiParam(required = false)
    @FormParam("gifterMsisdn")
	private Long gifterMsisdn;
    
    @ApiParam(required = true)
    @FormParam("bundleId")
	private Long bundleId;
    
    @ApiParam(required = true)
    @FormParam("channelId")
	private Integer channelId;
    
    @ApiParam(required = false)
    @FormParam("bundleItemIds")
	private String bundleItemIds;
    
    @ApiParam(required = true)
    @FormParam("charged")
	private Boolean charged;
    
    @ApiParam(required = true, value="When the service package is terminated. all linked content will get removed.")
    @FormParam("servicePackageId")
	private Integer servicePackageId;
    
    @ApiParam(required = false, value="true if this download shall trigger an auto subscription request for non-subscriber")
    @FormParam("autoSubscribe") @DefaultValue(value="false")
	private Boolean autoSubscribe;
    
    @ApiParam(required = false, value="if given, only check against this promotion campaign for eligibility")
    @FormParam("campaignId") @DefaultValue(value="-1")
	private Long campaignId;
    
    @ApiParam(hidden = true, required = false, value="if given, it indicate this request is re-trigger after autoSub just completed, so promotion checking shall assume is new user.")
    @FormParam("_isRetriggerAfterAutoSub") @DefaultValue(value="false")
    private Boolean isRetriggerAfterAutoSub;
	
	public Long getGifterMsisdn() {
		return gifterMsisdn;
	}
	public void setGifterMsisdn(Long gifterMsisdn) {
		this.gifterMsisdn = gifterMsisdn;
	}
	public Long getBundleId() {
		return bundleId;
	}
	public void setBundleId(Long bundleId) {
		this.bundleId = bundleId;
	}
	public Integer getChannelId() {
		return channelId;
	}
	public void setChannelId(Integer channelId) {
		this.channelId = channelId;
	}
	public String getBundleItemIds() {
		return bundleItemIds;
	}
	public void setBundleItemIds(String bundleItemIds) {
		this.bundleItemIds = bundleItemIds;
	}
	public Boolean getCharged() {
		return charged;
	}
	public void setCharged(Boolean charged) {
		this.charged = charged;
	}
	public Integer getServicePackageId() {
		return servicePackageId;
	}
	public void setServicePackageId(Integer servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public Boolean getAutoSubscribe() {
		return autoSubscribe;
	}
	public void setAutoSubscribe(Boolean autoSubscribe) {
		this.autoSubscribe = autoSubscribe;
	}
	public Long getCampaignId() {
		return campaignId;
	}
	public void setCampaignId(Long campaignId) {
		this.campaignId = campaignId;
	}
	public Boolean getIsRetriggerAfterAutoSub() {
		return isRetriggerAfterAutoSub;
	}
	public void setIsRetriggerAfterAutoSub(Boolean isRetriggerAfterAutoSub) {
		this.isRetriggerAfterAutoSub = isRetriggerAfterAutoSub;
	}
	
}
