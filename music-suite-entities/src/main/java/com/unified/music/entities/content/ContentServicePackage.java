package com.unified.music.entities.content;

import com.unified.music.entities.price.Price;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;


@ApiModel
@ToString

public class ContentServicePackage {
	
	private Long id;
	private String servicePackageName;
	private Price downloadPrice;
	private Price renewalPrice;
	private Long downloadDuration;
	private Long renewalDuration;
	private String downloadDayLifeCycleUnit;
	private String renewalDayLifeCycleUnit;
	
	public void setId(Long id) {
		this.id = id;
	}

	public void setServicePackageName(String servicePackageName) {
		this.servicePackageName = servicePackageName;
	}

	public void setDownloadPrice(Price downloadPrice) {
		this.downloadPrice = downloadPrice;
	}
	
	public void setRenewalPrice(Price renewalPrice) {
		this.renewalPrice = renewalPrice;
	}
	
	public void setDownloadDuration(Long downloadDuration) {
		this.downloadDuration = downloadDuration;
	}
	
	public void setRenewalDuration(Long renewalDuration) {
		this.renewalDuration = renewalDuration;
	}

	public void setDownloadDayLifeCycleUnit(String downloadDayLifeCycleUnit) {
		this.downloadDayLifeCycleUnit = downloadDayLifeCycleUnit;
	}

	public void setRenewalDayLifeCycleUnit(String renewalDayLifeCycleUnit) {
		this.renewalDayLifeCycleUnit = renewalDayLifeCycleUnit;
	}
	
	public Long getId() {
		return id;
	}
	
	public String getServicePackageName() {
		return servicePackageName;
	}
	
	@ApiModelProperty(required = true)
	public Price getDownloadPrice() {
		return downloadPrice;
	}
	
	@ApiModelProperty(required = true)
	public Price getRenewalPrice() {
		return renewalPrice;
	}
	
	@ApiModelProperty(required = true)
	public Long getDownloadDuration() {
		return downloadDuration;
	}
	
	@ApiModelProperty(required = true)
	public Long getRenewalDuration() {
		return renewalDuration;
	}
	
	@ApiModelProperty(required = true)
	public String getDownloadDayLifeCycleUnit() {
		return downloadDayLifeCycleUnit;
	}
	
	@ApiModelProperty(required = true)
	public String getRenewalDayLifeCycleUnit() {
		return renewalDayLifeCycleUnit;
	}

}
