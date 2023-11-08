package com.unified.music.batch.task.callHistory;

public class CallHistoryRequest{
	
	private String logDatetime;
	private int flowType;
	private long callerMsisdn;
	private long calleeMsisdn;
	private String referenceId;
	private String reservedOne;
	private String iamTimestamp;
	private String acmTimestamp;
	private String anmTimestamp;
	private String relTimestamp;
	private long callDuration;
	private int relCauseValue;
	private String callStatus;
	private String reservedTwo;
	private String apiQueryStatus;
	private String rbtPromptStartTime;
	private String rbtPromptEndTime;
	private int rbtPromptDuration;
	private String rbtPromptContentId;
	private int rbtApiCode;
	private String rbtApiStatus;
	private String rbtApiSongPath;
    private int hostId;
    private String originateFilePath;

	public String getLogDatetime() {
		return logDatetime;
	}



	public void setLogDatetime(String logDatetime) {
		this.logDatetime = logDatetime;
	}


	public int getFlowType() {
		return flowType;
	}


	public void setFlowType(int flowType) {
		this.flowType = flowType;
	}


	public long getCallerMsisdn() {
		return callerMsisdn;
	}


	public void setCallerMsisdn(long callerMsisdn) {
		this.callerMsisdn = callerMsisdn;
	}


	public long getCalleeMsisdn() {
		return calleeMsisdn;
	}


	public void setCalleeMsisdn(long calleeMsisdn) {
		this.calleeMsisdn = calleeMsisdn;
	}


	public String getReferenceId() {
		return referenceId;
	}


	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}


	public String getReservedOne() {
		return reservedOne;
	}


	public void setReservedOne(String reservedOne) {
		this.reservedOne = reservedOne;
	}


	public String getIamTimestamp() {
		return iamTimestamp;
	}


	public void setIamTimestamp(String iamTimestamp) {
		this.iamTimestamp = iamTimestamp;
	}


	public String getAcmTimestamp() {
		return acmTimestamp;
	}


	public void setAcmTimestamp(String acmTimestamp) {
		this.acmTimestamp = acmTimestamp;
	}


	public String getAnmTimestamp() {
		return anmTimestamp;
	}


	public void setAnmTimestamp(String anmTimestamp) {
		this.anmTimestamp = anmTimestamp;
	}


	public String getRelTimestamp() {
		return relTimestamp;
	}


	public void setRelTimestamp(String relTimestamp) {
		this.relTimestamp = relTimestamp;
	}


	public long getCallDuration() {
		return callDuration;
	}


	public void setCallDuration(long callDuration) {
		this.callDuration = callDuration;
	}


	public int getRelCauseValue() {
		return relCauseValue;
	}



	public void setRelCauseValue(int relCauseValue) {
		this.relCauseValue = relCauseValue;
	}


	public String getCallStatus() {
		return callStatus;
	}


	public void setCallStatus(String callStatus) {
		this.callStatus = callStatus;
	}


	public String getReservedTwo() {
		return reservedTwo;
	}


	public void setReservedTwo(String reservedTwo) {
		this.reservedTwo = reservedTwo;
	}


	public String getApiQueryStatus() {
		return apiQueryStatus;
	}


	public void setApiQueryStatus(String apiQueryStatus) {
		this.apiQueryStatus = apiQueryStatus;
	}


	public String getRbtPromptStartTime() {
		return rbtPromptStartTime;
	}


	public void setRbtPromptStartTime(String rbtPromptStartTime) {
		this.rbtPromptStartTime = rbtPromptStartTime;
	}


	public String getRbtPromptEndTime() {
		return rbtPromptEndTime;
	}


	public void setRbtPromptEndTime(String rbtPromptEndTime) {
		this.rbtPromptEndTime = rbtPromptEndTime;
	}


	public int getRbtPromptDuration() {
		return rbtPromptDuration;
	}


	public void setRbtPromptDuration(int rbtPromptDuration) {
		this.rbtPromptDuration = rbtPromptDuration;
	}


	public String getRbtPromptContentId() {
		return rbtPromptContentId;
	}


	public void setRbtPromptContentId(String rbtPromptContentId) {
		this.rbtPromptContentId = rbtPromptContentId;
	}


	public int getRbtApiCode() {
		return rbtApiCode;
	}


	public void setRbtApiCode(int rbtApiCode) {
		this.rbtApiCode = rbtApiCode;
	}


	public String getRbtApiStatus() {
		return rbtApiStatus;
	}


	public void setRbtApiStatus(String rbtApiStatus) {
		this.rbtApiStatus = rbtApiStatus;
	}


	public String getRbtApiSongPath() {
		return rbtApiSongPath;
	}


	public void setRbtApiSongPath(String rbtApiSongPath) {
		this.rbtApiSongPath = rbtApiSongPath;
	}


	public int getHostId() {
		return hostId;
	}



	public void setHostId(int hostId) {
		this.hostId = hostId;
	}



	public String getOriginateFilePath() {
		return originateFilePath;
	}



	public void setOriginateFilePath(String originateFilePath) {
		this.originateFilePath = originateFilePath;
	}



	@Override
	public String toString() {
		return "CallHistoryRequest [logDatetime=" + logDatetime + ", flowType=" + flowType + ", callerMsisdn="
				+ callerMsisdn + ", calleeMsisdn=" + calleeMsisdn + ", referenceId=" + referenceId + ", reservedOne="
				+ reservedOne + ", iamTimestamp=" + iamTimestamp + ", acmTimestamp=" + acmTimestamp + ", anmTimestamp="
				+ anmTimestamp + ", relTimestamp=" + relTimestamp + ", callDuration=" + callDuration
				+ ", relCauseValue=" + relCauseValue + ", callStatus=" + callStatus + ", reservedTwo=" + reservedTwo
				+ ", apiQueryStatus=" + apiQueryStatus + ", rbtPromptStartTime=" + rbtPromptStartTime
				+ ", rbtPromptEndTime=" + rbtPromptEndTime + ", rbtPromptDuration=" + rbtPromptDuration
				+ ", rbtPromptContentId=" + rbtPromptContentId + ", rbtApiCode=" + rbtApiCode + ", rbtApiStatus="
				+ rbtApiStatus + ", rbtApiSongPath=" + rbtApiSongPath + ", hostId=" + hostId + ", originateFilePath="
				+ originateFilePath + "]";
	}

}
