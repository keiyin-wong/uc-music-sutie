package com.unified.music.api.beanparam.content;

import javax.ws.rs.FormParam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

@ToString
public class ContentServicePackageBeanParam {
	
	@ApiParam(required = false)
    @FormParam("servicePackageName")
    private Long servicePackageName;
	
	@ApiParam(required = false)
    @FormParam("downloadPriceId")
    private Long downloadPriceId;

    @ApiParam(required = false)
    @FormParam("renewalPriceId")
    private Long renewalPriceId;
    
    @ApiParam(required = false)
    @FormParam("downloadDuration")
    private Long downloadDuration;
    
    @ApiParam(required = false)
    @FormParam("renewalDuration")
    private Long renewalDuration;
    
    @ApiParam(required = false)
    @FormParam("download_day_lifecycle_unit")
    private String downloadDayLifecycleUnit;
    
    @ApiParam(required = false)
    @FormParam("renewal_day_lifecycle_unit")
    private String renewalDayLifecycleUnit;
    
	public Long getServicePackageName() {
		return servicePackageName;
	}
	
	public void setServicePackageName(Long servicePackageName) {
		this.servicePackageName = servicePackageName;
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

	public Long getDownloadDuration() {
		return downloadDuration;
	}

	public void setDownloadDuration(Long downloadDuration) {
		this.downloadDuration = downloadDuration;
	}

	public Long getRenewalDuration() {
		return renewalDuration;
	}

	public void setRenewalDuration(Long renewalDuration) {
		this.renewalDuration = renewalDuration;
	}

	public String getDownloadDayLifecycleUnit() {
		return downloadDayLifecycleUnit;
	}

	public void setDownloadDayLifecycleUnit(String downloadDayLifecycleUnit) {
		this.downloadDayLifecycleUnit = downloadDayLifecycleUnit;
	}

	public String getRenewalDayLifecycleUnit() {
		return renewalDayLifecycleUnit;
	}

	public void setRenewalDayLifecycleUnit(String renewalDayLifecycleUnit) {
		this.renewalDayLifecycleUnit = renewalDayLifecycleUnit;
	} 

}
