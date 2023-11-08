package com.unified.music.marketing.daemon.task.processTopup;

public class TopupEntry {
	private long msisdn;
	private long topupAmount;
	
	public long getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
	}
	public long getTopupAmount() {
		return topupAmount;
	}
	public void setTopupAmount(long topupAmount) {
		this.topupAmount = topupAmount;
	}
	
	@Override
	public String toString() {
		return "TopupEntry [msisdn=" + msisdn + ", topupAmount=" + topupAmount + "]";
	}
	
	

}
