package com.unified.report.rbt;

import java.util.Date;

public class RbtCallSummaryEntry {
	private Date summaryDate;
	private Integer subType;
	private Integer resultCode;
	private Integer durationInSeconds;
	private Integer rbtDurationInSeconds;
	private Integer nonRbtDurationInSeconds;
	private Long transactionCount;
	private Integer hostId;

	private Date recordCreateDate;
	private Date recordLastUpdate;

	public Date getSummaryDate() {
		return summaryDate;
	}

	public void setSummaryDate(Date summaryDate) {
		this.summaryDate = summaryDate;
	}

	public Integer getSubType() {
		return subType;
	}

	public void setSubType(Integer subType) {
		this.subType = subType;
	}

	public Integer getResultCode() {
		return resultCode;
	}

	public void setResultCode(Integer resultCode) {
		this.resultCode = resultCode;
	}

	public Integer getDurationInSeconds() {
		return durationInSeconds;
	}

	public void setDurationInSeconds(Integer durationInSeconds) {
		this.durationInSeconds = durationInSeconds;
	}

	public Long getTransactionCount() {
		return transactionCount;
	}

	public void setTransactionCount(Long transactionCount) {
		this.transactionCount = transactionCount;
	}

	public Date getRecordCreateDate() {
		return recordCreateDate;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}

	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}

	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}

	public Integer getHostId() {
		return hostId;
	}

	public void setHostId(Integer hostId) {
		this.hostId = hostId;
	}

	public Integer getRbtDurationInSeconds() {
		return rbtDurationInSeconds;
	}

	public void setRbtDurationInSeconds(Integer rbtDurationInSeconds) {
		this.rbtDurationInSeconds = rbtDurationInSeconds;
	}

	public Integer getNonRbtDurationInSeconds() {
		return nonRbtDurationInSeconds;
	}

	public void setNonRbtDurationInSeconds(Integer nonRbtDurationInSeconds) {
		this.nonRbtDurationInSeconds = nonRbtDurationInSeconds;
	}

}
