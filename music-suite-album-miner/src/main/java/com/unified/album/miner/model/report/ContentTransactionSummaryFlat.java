package com.unified.album.miner.model.report;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "content_transaction_summary_flat")
public class ContentTransactionSummaryFlat implements java.io.Serializable {

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "id", unique = true, nullable = false)
	private Long id;

	@Temporal(TemporalType.TIMESTAMP)
    @Column(name="summary_date")
	private Date	summaryDate;
	
	@Column(name="service_id")
	private Integer serviceId;
	
	@Column(name="service_package_id")
	private Integer servicePackageId;
	
	@Column(name="sub_type")
	private Integer	subType;
	
	@Column(name="channel")
	private String	channel;
	
	@Column(name="content_id")
	private Long	contentId;
	
	@Column(name="content_name")
	private String	contentName;
	
	@Column(name="content_type")
	private Integer	contentType;
	
	@Column(name="artist_id")
	private String	artistId;
	
	@Column(name="artist_name")
	private String	artistName;
	
	@Column(name="cp_id")
	private Integer	cpId;
	
	@Column(name="cp_name")
	private String	cpName;
	
	@Column(name="music_label_id")
	private Integer	musicLabelId;
	
	@Column(name="music_label_name")
	private String	musicLabelName;
	
	@Column(name="price_id")
	private Integer	priceId;
	
	@Column(name="price_amount")
	private Long	priceAmount;
	
	@Column(name="action_code")
	private Integer	actionCode;
	
	@Column(name="result_code")
	private Integer	resultCode;
	
	@Column(name="lang_id")
	private Integer	langId;
	
	@Column(name="transaction_count")
	private Long	transactionCount;
	
	@Temporal(TemporalType.TIMESTAMP)
    @Column(name="record_create_date")
	private Date 	recordCreateDate;
	
	@Temporal(TemporalType.TIMESTAMP)
    @Column(name="record_update_date")
	private Date	recordUpdateDate;

	public ContentTransactionSummaryFlat() {
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public Integer getContentType() {
		return contentType;
	}

	public void setContentType(Integer contentType) {
		this.contentType = contentType;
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

	public Integer getPriceId() {
		return priceId;
	}

	public void setPriceId(Integer priceId) {
		this.priceId = priceId;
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

	public Integer getLangId() {
		return langId;
	}

	public void setLangId(Integer langId) {
		this.langId = langId;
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

	public Date getRecordUpdateDate() {
		return recordUpdateDate;
	}

	public void setRecordUpdateDate(Date recordUpdateDate) {
		this.recordUpdateDate = recordUpdateDate;
	}

}
