package com.unified.report.greeting;

import java.util.Date;

public class GreetingTransactionSummaryEntry {
	private Date summaryDate;
	private Integer serviceId;
	private Integer servicePackageId;
	private Integer subType;
	private String channel;
	private Integer priceId;
	private Long priceAmount;
	private Integer actionCode;
	private Integer resultCode;
	private Integer isOriginalPrice;
	private Integer duration;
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

	public Integer getServicePackageId() {
		return servicePackageId;
	}

	public void setServicePackageId(Integer servicePackageId) {
		this.servicePackageId = servicePackageId;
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

	public Integer getIsOriginalPrice() {
		return isOriginalPrice;
	}

	public void setIsOriginalPrice(Integer isOriginalPrice) {
		this.isOriginalPrice = isOriginalPrice;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

}
