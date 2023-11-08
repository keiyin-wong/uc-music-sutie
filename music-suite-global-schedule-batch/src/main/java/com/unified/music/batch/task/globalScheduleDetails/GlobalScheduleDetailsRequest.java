package com.unified.music.batch.task.globalScheduleDetails;

public class GlobalScheduleDetailsRequest {
	
	private int countryCode;
	private String date;
	private String startTime;
	private String endTime;
	private Integer toneId;
	
	
	public int getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(int countryCode) {
		this.countryCode = countryCode;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public Integer getToneId() {
		return toneId;
	}
	public void setToneId(Integer toneId) {
		this.toneId = toneId;
	}
	
	@Override
	public String toString() {
		return " {countryCode:" + countryCode + ", date:" + date + ", startTime:" + startTime + ", endTime:" + endTime
				+ ", toneId:" + toneId + "}";
	}
	
	

}
