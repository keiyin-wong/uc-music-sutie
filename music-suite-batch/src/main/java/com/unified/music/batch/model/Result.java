package com.unified.music.batch.model;

public abstract class Result {
	
	private long resultCode;
	private String resultDesc;
	public long getResultCode() {
		return resultCode;
	}
	public void setResultCode(long resultCode) {
		this.resultCode = resultCode;
	}
	public String getResultDesc() {
		return resultDesc;
	}
	public void setResultDesc(String resultDesc) {
		this.resultDesc = resultDesc;
	}
}
