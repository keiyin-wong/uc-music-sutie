package com.unified.music.daemon.task.adhoc_renewal;

import java.util.List;

public class AdhocContentRenewalRequest {
	private String msisdn;
	
	private List<Long> contentIdList;
	private List<Long> bundleIdList;
	private List<Long> greetingIdList;
	
	public String getMsisdn() {
		return msisdn;
	}
	public List<Long> getContentIdList() {
		return contentIdList;
	}
	public List<Long> getBundleIdList() {
		return bundleIdList;
	}
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}
	public void setContentIdList(List<Long> contentIdList) {
		this.contentIdList = contentIdList;
	}
	public void setBundleIdList(List<Long> bundleIdList) {
		this.bundleIdList = bundleIdList;
	}
	public List<Long> getGreetingIdList() {
		return greetingIdList;
	}
	public void setGreetingIdList(List<Long> greetingIdList) {
		this.greetingIdList = greetingIdList;
	}
	

}
