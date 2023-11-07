package com.unified.report.greeting;

import java.util.Date;

public class GreetingUserSnapshotEntry {
	private Date snapshotDate;
	private Integer subType;
	private Integer activationStatus;
	private Long totalUser;
	private Integer isMonthly;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	public Date getSnapshotDate() {
		return snapshotDate;
	}
	public void setSnapshotDate(Date snapshotDate) {
		this.snapshotDate = snapshotDate;
	}
	public Integer getSubType() {
		return subType;
	}
	public void setSubType(Integer subType) {
		this.subType = subType;
	}
	public Integer getActivationStatus() {
		return activationStatus;
	}
	public void setActivationStatus(Integer activationStatus) {
		this.activationStatus = activationStatus;
	}
	public Long getTotalUser() {
		return totalUser;
	}
	public void setTotalUser(Long totalUser) {
		this.totalUser = totalUser;
	}
	public Integer getIsMonthly() {
		return isMonthly;
	}
	public void setIsMonthly(Integer isMonthly) {
		this.isMonthly = isMonthly;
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


}
