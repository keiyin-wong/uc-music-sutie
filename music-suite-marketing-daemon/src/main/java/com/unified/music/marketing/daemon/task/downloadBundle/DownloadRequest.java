package com.unified.music.marketing.daemon.task.downloadBundle;


public class DownloadRequest {
	
	private long msisdn;
	private long bundleId;
	private String expiry;
	private int channelId;
	private int servicePackageId;
	
	public long getMsisdn() {
		return msisdn;
	}
	public long getBundleId() {
		return bundleId;
	}
	public String getExpiry() {
		return expiry;
	}
	public int getChannelId() {
		return channelId;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
	}
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}
	public void setExpiry(String expiry) {
		this.expiry = expiry;
	}
	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	
	@Override
	public String toString() {
		return "DownloadRequest [msisdn=" + msisdn + ", bundleId=" + bundleId + ", expiry=" + expiry + ", channelId="
				+ channelId + ", servicePackageId=" + servicePackageId + "]";
	}
	
}
