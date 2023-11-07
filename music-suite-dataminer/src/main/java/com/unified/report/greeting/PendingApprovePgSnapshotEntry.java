package com.unified.report.greeting;

import java.util.Date;

public class PendingApprovePgSnapshotEntry {
	private Date snapshotDate;
	private Integer subType;
	private Long pendingApprovePgCount;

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

	public Long getPendingApprovePgCount() {
		return pendingApprovePgCount;
	}

	public void setPendingApprovePgCount(Long pendingApprovePgCount) {
		this.pendingApprovePgCount = pendingApprovePgCount;
	}

}
