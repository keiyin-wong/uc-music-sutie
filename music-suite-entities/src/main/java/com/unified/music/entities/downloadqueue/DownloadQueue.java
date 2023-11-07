package com.unified.music.entities.downloadqueue;

import java.util.Date;

import lombok.ToString;

@ToString
public class DownloadQueue {
	
	public final static int DOWNLOAD_TYPE_CONTENT = 0;
	public final static int DOWNLOAD_TYPE_BUNDLE = 1;

	
	private int id;
	private String referenceId;
	private String serviceCode;
	private long msisdn;
	private long gifterMsisdn;
	private int downloadType;
	private long contentId;
	private long bundleId;
	private int channelId;
	private int chargable;
	private int servicePackageId;
	private int renewable;
	private int renewalDayLifecycle;
	private Date expiryDate;
	private int errorCode;
	private String errorDesc;
    private long campaignId;
    private String reserved1;
    private String reserved2;
    private String reserved3;
    private String reserved4;
    private String reserved5;
	
	private int recordStatus;
	private Date createdDate;
	private Date lastUpdate;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getReferenceId() {
		return referenceId;
	}
	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public long getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
	}
	public long getGifterMsisdn() {
		return gifterMsisdn;
	}
	public void setGifterMsisdn(long gifterMsisdn) {
		this.gifterMsisdn = gifterMsisdn;
	}
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public int getChannelId() {
		return channelId;
	}
	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}
	public int getChargable() {
		return chargable;
	}
	public void setChargable(int chargable) {
		this.chargable = chargable;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public int getRenewable() {
		return renewable;
	}
	public void setRenewable(int renewable) {
		this.renewable = renewable;
	}
	public int getRenewalDayLifecycle() {
		return renewalDayLifecycle;
	}
	public void setRenewalDayLifecycle(int renewalDayLifecycle) {
		this.renewalDayLifecycle = renewalDayLifecycle;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDesc() {
		return errorDesc;
	}
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	public int getRecordStatus() {
		return recordStatus;
	}
	public void setRecordStatus(int recordStatus) {
		this.recordStatus = recordStatus;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public Date getLastUpdate() {
		return lastUpdate;
	}
	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}
	public long getCampaignId() {
		return campaignId;
	}
	public String getReserved1() {
		return reserved1;
	}
	public String getReserved2() {
		return reserved2;
	}
	public String getReserved3() {
		return reserved3;
	}
	public String getReserved4() {
		return reserved4;
	}
	public String getReserved5() {
		return reserved5;
	}
	public void setCampaignId(long campaignId) {
		this.campaignId = campaignId;
	}
	public void setReserved1(String reserved1) {
		this.reserved1 = reserved1;
	}
	public void setReserved2(String reserved2) {
		this.reserved2 = reserved2;
	}
	public void setReserved3(String reserved3) {
		this.reserved3 = reserved3;
	}
	public void setReserved4(String reserved4) {
		this.reserved4 = reserved4;
	}
	public void setReserved5(String reserved5) {
		this.reserved5 = reserved5;
	}
	public int getDownloadType() {
		return downloadType;
	}
	public long getBundleId() {
		return bundleId;
	}
	public void setDownloadType(int downloadType) {
		this.downloadType = downloadType;
	}
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}
	
	
	
	

}
