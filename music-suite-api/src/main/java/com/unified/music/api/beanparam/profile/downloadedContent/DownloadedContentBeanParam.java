package com.unified.music.api.beanparam.profile.downloadedContent;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

@ToString
public class DownloadedContentBeanParam {
	
	@ApiParam(required = false)
    @FormParam("gifterMsisdn") 
	private Long gifterMsisdn;
	
    @ApiParam(required = true)
    @FormParam("contentId")
    private Long contentId;
    
    @ApiParam(required = true)
    @FormParam("channelId") 
    private Integer channelId;
    
    @ApiParam(required = true)
    @FormParam("charged") @DefaultValue(value="true")
    private Boolean charged;
    
    @ApiParam(required = true, value="Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.")
    @FormParam("servicePackageId") @DefaultValue(value="0")
    private Integer servicePackageId;
    
    @ApiParam(required = false, value="true if this download shall trigger an auto subscription request for non-subscriber")
    @FormParam("autoSubscribe") @DefaultValue(value="false")
    private Boolean autoSubscribe; 
    
    @ApiParam(required = false, value="if given; only check against this promotion campaign for eligibility")
    @FormParam("campaignId") @DefaultValue(value="-1")
    private Long campaignId; 
    
    @ApiParam(required = false, value="if given, set the downloadedContent as default content of the user")
    @FormParam("setAsDefault") @DefaultValue(value="false")
    private Boolean setAsDefault; 
    
    @ApiParam(hidden = true, required = false, value="if given; it indicate this request is re-trigger after autoSub just completed; so promotion checking shall assume is new user.")
    @FormParam("_isRetriggerAfterAutoSub") @DefaultValue(value="false")
    private Boolean isRetriggerAfterAutoSub;
    
    @ApiParam(required = false, value="if given; copy content from this msisdn if valid")
    @FormParam("copySourceMsisdn")
    private Long copySourceMsisdn;

	public Long getGifterMsisdn() {
		return gifterMsisdn;
	}

	public void setGifterMsisdn(Long gifterMsisdn) {
		this.gifterMsisdn = gifterMsisdn;
	}

	public Long getContentId() {
		return contentId;
	}

	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}

	public Integer getChannelId() {
		return channelId;
	}

	public void setChannelId(Integer channelId) {
		this.channelId = channelId;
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

	public Boolean getSetAsDefault() {
		return setAsDefault;
	}

	public void setSetAsDefault(Boolean setAsDefault) {
		this.setAsDefault = setAsDefault;
	}

	public Long getCopySourceMsisdn() {
		return copySourceMsisdn;
	}

	public void setCopySourceMsisdn(Long copySourceMsisdn) {
		this.copySourceMsisdn = copySourceMsisdn;
	}
    
}
