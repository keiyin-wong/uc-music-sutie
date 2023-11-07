package com.unified.report.provisioning;

import java.util.Date;

public class ProvisioningTransactionSummaryEntry {
	private Date summaryDate;
	private Integer serviceId;
	private Integer serviceBundleId;
	private Integer subType;
	private String channel;
	private Integer priceId;
	private Long priceAmount;
	private Integer actionCode;
	private Integer resultCode;
	private String remark1;
	private String remark2;
	private String remark3;
	private String remark4;
	private String remark5;
	private Long transactionCount;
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
	public String getChannel() {
		return channel;
	}
	public Integer getPriceId() {
		return priceId;
	}
	public void setPriceId(Integer priceId) {
		this.priceId = priceId;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public Long getPriceAmount() {
		return priceAmount;
	}
	public void setPriceAmount(Long priceAmount) {
		this.priceAmount = priceAmount;
	}
	public Integer getActionCode() {
		return actionCode;
	}
	public void setActionCode(Integer actionCode) {
		this.actionCode = actionCode;
	}
	public Integer getResultCode() {
		return resultCode;
	}
	public void setResultCode(Integer resultCode) {
		this.resultCode = resultCode;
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
	public String getRemark1() {
		return remark1;
	}
	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}
	public String getRemark2() {
		return remark2;
	}
	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}
	public String getRemark3() {
		return remark3;
	}
	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}
	public String getRemark4() {
		return remark4;
	}
	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}
	public String getRemark5() {
		return remark5;
	}
	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}
}
