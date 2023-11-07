package com.unified.report.blacklist;

import java.util.Date;

public class BlacklistFeatureSnapshotEntry {
	private Date snapshotDate;
	private Integer featureId;
	private Integer userCount;
	private Date recordCreateDate;
	private Date recordLastUpdate;

	public Date getSnapshotDate() {
		return snapshotDate;
	}

	public void setSnapshotDate(Date snapshotDate) {
		this.snapshotDate = snapshotDate;
	}

	public Integer getFeatureId() {
		return featureId;
	}

	public void setFeatureId(Integer featureId) {
		this.featureId = featureId;
	}

	public Integer getUserCount() {
		return userCount;
	}

	public void setUserCount(Integer userCount) {
		this.userCount = userCount;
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
