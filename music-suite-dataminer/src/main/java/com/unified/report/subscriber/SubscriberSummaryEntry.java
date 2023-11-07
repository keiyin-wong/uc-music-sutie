package com.unified.report.subscriber;

import java.util.Date;

public class SubscriberSummaryEntry {
	private Date summaryDate;
	private Integer serviceId;
	private Integer serviceBundleId;
	private Integer subType;
	private Integer status;
	private Long subscriberCount;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	public Date getSummaryDate() {
		return summaryDate;
	}
	public void setSummaryDate(Date summaryDate) {
		this.summaryDate = summaryDate;
	}
	public Integer getServiceId() {
		return serviceId;
	}
	public void setServiceId(Integer serviceId) {
		this.serviceId = serviceId;
	}
	public Integer getServiceBundleId() {
		return serviceBundleId;
	}
	public void setServiceBundleId(Integer serviceBundleId) {
		this.serviceBundleId = serviceBundleId;
	}
	public Integer getSubType() {
		return subType;
	}
	public void setSubType(Integer subType) {
		this.subType = subType;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public Long getSubscriberCount() {
		return subscriberCount;
	}
	public void setSubscriberCount(Long subscriberCount) {
		this.subscriberCount = subscriberCount;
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
