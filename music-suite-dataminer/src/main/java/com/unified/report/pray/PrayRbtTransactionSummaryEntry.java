package com.unified.report.pray;

import java.util.Date;

public class PrayRbtTransactionSummaryEntry {
	private Date summaryDate;
	private Integer serviceId;
	private Integer servicePackageId;
	private Long globalScheduleId;
	private String globalScheduleName;
	private Integer subType;
	private String channel;
	private Long contentId;
	private String contentName;
	private String artistId;
	private String artistName;
	private Integer cpId;
	private String cpName;
	private Integer musicLabelId;
	private String musicLabelName;
	private Integer priceId;
	private Long priceAmount;
	private Integer actionCode;
	private Integer resultCode;
	private Integer langId;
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

	public Long getContentId() {
		return contentId;
	}

	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}

	public String getContentName() {
		return contentName;
	}

	public void setContentName(String contentName) {
		this.contentName = contentName;
	}

	public Long getGlobalScheduleId() {
		return globalScheduleId;
	}

	public void setGlobalScheduleId(Long globalScheduleId) {
		this.globalScheduleId = globalScheduleId;
	}

	public String getGlobalScheduleName() {
		return globalScheduleName;
	}

	public void setGlobalScheduleName(String globalScheduleName) {
		this.globalScheduleName = globalScheduleName;
	}

	public String getArtistId() {
		return artistId;
	}

	public void setArtistId(String artistId) {
		this.artistId = artistId;
	}

	public String getArtistName() {
		return artistName;
	}

	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}

	public Integer getCpId() {
		return cpId;
	}

	public void setCpId(Integer cpId) {
		this.cpId = cpId;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public Integer getMusicLabelId() {
		return musicLabelId;
	}

	public void setMusicLabelId(Integer musicLabelId) {
		this.musicLabelId = musicLabelId;
	}

	public String getMusicLabelName() {
		return musicLabelName;
	}

	public void setMusicLabelName(String musicLabelName) {
		this.musicLabelName = musicLabelName;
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

	public Integer getLangId() {
		return langId;
	}

	public void setLangId(Integer langId) {
		this.langId = langId;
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
