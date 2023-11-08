package com.unified.music.marketing.daemon.task.processProfile;

import java.util.Date;

import lombok.ToString;

@ToString
public class ExtractedRequest {
	
	private long msisdn;
	private long contentId;
	private long bundleId;
	private Date expiry;
	private int channelId;
	private int servicePackageId;
	private String remark1;
	private String remark2;
	private String remark3;
	private String remark4;
	private String remark5;
	
	public long getMsisdn() {
		return msisdn;
	}
	public long getContentId() {
		return contentId;
	}
	public long getBundleId() {
		return bundleId;
	}
	public Date getExpiry() {
		return expiry;
	}
	public int getChannelId() {
		return channelId;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public String getRemark1() {
		return remark1;
	}
	public String getRemark2() {
		return remark2;
	}
	public String getRemark3() {
		return remark3;
	}
	public String getRemark4() {
		return remark4;
	}
	public String getRemark5() {
		return remark5;
	}
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}
	public void setExpiry(Date expiry) {
		this.expiry = expiry;
	}
	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}
	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}
	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}
	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}
	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}
	@Override
	public String toString() {
		return "ExtractedRequest [msisdn=" + msisdn + ", contentId=" + contentId + ", bundleId=" + bundleId
				+ ", expiry=" + expiry + ", channelId=" + channelId + ", servicePackageId=" + servicePackageId
				+ ", remark1=" + remark1 + ", remark2=" + remark2 + ", remark3=" + remark3 + ", remark4=" + remark4
				+ ", remark5=" + remark5 + "]";
	}
}
