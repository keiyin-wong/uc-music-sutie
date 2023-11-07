package com.unified.music.entities.bundle;

import com.unified.music.entities.price.Price;

public class BundlePackage {
	
	private Long id;
	private String bundlePackageName;
	private Price downloadPrice;
	private Price renewalPrice;
	private Long downloadDuration;
	private Long renewalDuration;
	private String downloadDayLifeCycleUnit;
	private String renewalDayLifeCycleUnit;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getBundlePackageName() {
		return bundlePackageName;
	}
	public void setBundlePackageName(String bundlePackageName) {
		this.bundlePackageName = bundlePackageName;
	}
	public Price getDownloadPrice() {
		return downloadPrice;
	}
	public void setDownloadPrice(Price downloadPrice) {
		this.downloadPrice = downloadPrice;
	}
	public Price getRenewalPrice() {
		return renewalPrice;
	}
	public void setRenewalPrice(Price renewalPrice) {
		this.renewalPrice = renewalPrice;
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
	public String getDownloadDayLifeCycleUnit() {
		return downloadDayLifeCycleUnit;
	}
	public void setDownloadDayLifeCycleUnit(String downloadDayLifeCycleUnit) {
		this.downloadDayLifeCycleUnit = downloadDayLifeCycleUnit;
	}
	public String getRenewalDayLifeCycleUnit() {
		return renewalDayLifeCycleUnit;
	}
	public void setRenewalDayLifeCycleUnit(String renewalDayLifeCycleUnit) {
		this.renewalDayLifeCycleUnit = renewalDayLifeCycleUnit;
	}

}
