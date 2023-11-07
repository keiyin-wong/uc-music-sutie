package com.unified.music.api.beanparam.content;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class ContentServiceBeanParam {

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("giftAllowed")
    private Boolean giftAllowed;

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("charged")
    private Boolean charged;

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("renewable")
    private Boolean renewable;

    @ApiParam(required = false)
    @FormParam("redemptionPoint")
    private Integer redemptionPoint;

    @ApiParam(required = false)
    @FormParam("downloadPriceId")
    private Long downloadPriceId;

    @ApiParam(required = false)
    @FormParam("renewalPriceId")
    private Long renewalPriceId;

    @ApiParam(required = false)
    @FormParam("dayLifecycle")
    private Integer dayLifecycle;
    
    @ApiParam(required = false)
    @FormParam("renewalDayLifecycle")
    private Integer renewalDayLifecycle;
    
    @ApiParam(required = false)
    @FormParam("dayLifecycleUnit")
    private String dayLifecycleUnit;
    
    @ApiParam(required = false)
    @FormParam("renewalDayLifecycleUnit")
    private String renewalDayLifecycleUnit;

    public Boolean getGiftAllowed() {
        return giftAllowed;
    }

    public void setGiftAllowed(Boolean giftAllowed) {
        this.giftAllowed = giftAllowed;
    }

    public Boolean getCharged() {
        return charged;
    }

    public void setCharged(Boolean charged) {
        this.charged = charged;
    }

    public Boolean getRenewable() {
        return renewable;
    }

    public void setRenewable(Boolean renewable) {
        this.renewable = renewable;
    }

    public Integer getRedemptionPoint() {
        return redemptionPoint;
    }

    public void setRedemptionPoint(Integer redemptionPoint) {
        this.redemptionPoint = redemptionPoint;
    }

    public Long getDownloadPriceId() {
        return downloadPriceId;
    }

    public void setDownloadPriceId(Long downloadPriceId) {
        this.downloadPriceId = downloadPriceId;
    }

    public Long getRenewalPriceId() {
        return renewalPriceId;
    }

    public void setRenewalPriceId(Long renewalPriceId) {
        this.renewalPriceId = renewalPriceId;
    }

    public Integer getDayLifecycle() {
        return dayLifecycle;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

	public Integer getRenewalDayLifecycle() {
		return renewalDayLifecycle;
	}

	public void setRenewalDayLifecycle(Integer renewalDayLifecycle) {
		this.renewalDayLifecycle = renewalDayLifecycle;
	}

	public String getDayLifecycleUnit() {
		return dayLifecycleUnit;
	}

	public void setDayLifecycleUnit(String dayLifecycleUnit) {
		this.dayLifecycleUnit = dayLifecycleUnit;
	}

	public String getRenewalDayLifecycleUnit() {
		return renewalDayLifecycleUnit;
	}

	public void setRenewalDayLifecycleUnit(String renewalDayLifecycleUnit) {
		this.renewalDayLifecycleUnit = renewalDayLifecycleUnit;
	}  
    
}
