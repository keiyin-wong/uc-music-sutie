package com.unified.music.entities.usertransactionaudit;

import java.util.Date;

import com.unified.music.entities.ActionCode;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class UserTransactionAudit {
	
	public static final int BIT_FLAG_GLOBAL_SCHEDULE = 0b00000001;
	public static final int BIT_FLAG_SET_AS_DEFAULT = 0b00000010;
	public static final int BIT_FLAG_ORIGINAL_PRICE = 0b00000100;
	public static final int BIT_FLAG_COPY_CONTENT = 0b00001000;
		
	private long id;
	private long profileId;
	private long profileMsisdn;
	private int subType = -1;
	private String referenceId;
	private String transactionId;
	private int serviceId;
	private int servicePackageId;
	private int actionCode;
	private String actionCodeDescription; // not from DB, code level mapping
	private int actionServiceId;
	private String actionItemId;
	private String actionItemName;
	private String channel;
	private int cpId;
	private Integer musicLabelId;
	private int priceId;
	private int priceAmount;
	private int durationInDay;
	private int resultCode;
	private String resultDescription;
	private String remark1;
	private String remark2;
	private String remark3;
	private String remark4;
	private String remark5;
	private String remark6;
	private String remark7;
	private String remark8;
	private String remark9;
	private String remark10;
	private Date createDate;
	private Date lastUpdate;
	
	//
	// CAUTIOUS: fields below this are not real column in DB
	//
	private String artistName;
	private String campaignId;
	private String newArtistName;
	private String contentId;
	private String contentName;
	private String initialCampaignId;
	private String setAsDefault;
	private String username;
	private long gifteeMsisdn;
	private int featureId;
	private long collectionId;
	private long greetingId;
	private long globalScheduleId;
	private boolean isOriginalPrice;
	private long copySourceMsisdn;
	private long gifterMsisdn;
	
	@ApiModelProperty(required = true)
	public long getId() {
		return id;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	@ApiModelProperty(required = true)
	public long getProfileId() {
		return profileId;
	}

	public void setProfileId(long profileId) {
		this.profileId = profileId;
	}

	@ApiModelProperty(required = true)
	public long getProfileMsisdn() {
		return profileMsisdn;
	}
	
	public void setProfileMsisdn(long profileMsisdn) {
		this.profileMsisdn = profileMsisdn;
	}
	
	
	@ApiModelProperty(required = false)
	public int getSubType() {
		return subType;
	}

	public void setSubType(int subType) {
		this.subType = subType;
	}
	
	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	@ApiModelProperty(required = true)
	public int getServiceId() {
		return serviceId;
	}
	
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	
	@ApiModelProperty(required = true)
	public int getServicePackageId() {
		return servicePackageId;
	}
	
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	
	@ApiModelProperty(required = true)
	public int getActionCode() {
		return actionCode;
	}
	
	public void setActionCode(int actionCode) {
		this.actionCode = actionCode;
	}
	
	@ApiModelProperty(required = true)
	public String getActionCodeDescription() {
		return actionCodeDescription;
	}
	
	public void setActionCodeDescription(String actionCodeDescription) {
		this.actionCodeDescription = actionCodeDescription;
	}
	
	@ApiModelProperty(required = true)
	public int getActionServiceId() {
		return actionServiceId;
	}
	
	public void setActionServiceId(int actionServiceId) {
		this.actionServiceId = actionServiceId;
	}
	
	@ApiModelProperty(required = true)
	public String getActionItemId() {
		return actionItemId;
	}
	
	public void setActionItemId(String actionItemId) {
		this.actionItemId = actionItemId;
	}
	
	@ApiModelProperty(required = true)
	public String getActionItemName() {
		return actionItemName;
	}
	
	public void setActionItemName(String actionItemName) {
		this.actionItemName = actionItemName;
	}
	
	@ApiModelProperty(required = true)
	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public int getCpId() {
		return cpId;
	}

	public void setCpId(int cpId) {
		this.cpId = cpId;
	}

	public Integer getMusicLabelId() {
		return musicLabelId;
	}

	public void setMusicLabelId(Integer musicLabelId) {
		this.musicLabelId = musicLabelId;
	}

	@ApiModelProperty(required = true)
	public int getPriceId() {
		return priceId;
	}
	
	public void setPriceId(int priceId) {
		this.priceId = priceId;
	}
	
	@ApiModelProperty(required = true)
	public int getPriceAmount() {
		return priceAmount;
	}
	
	public void setPriceAmount(int priceAmount) {
		this.priceAmount = priceAmount;
	}
		
	@ApiModelProperty(required = true)
	public int getDurationInDay() {
		return durationInDay;
	}

	public void setDurationInDay(int durationInDay) {
		this.durationInDay = durationInDay;
	}

	@ApiModelProperty(required = true)
	public int getResultCode() {
		return resultCode;
	}
	
	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}
	
	@ApiModelProperty(required = true)
	public String getResultDescription() {
		return resultDescription;
	}
	
	
	public void setResultDescription(String resultDescription) {
		this.resultDescription = resultDescription;
	}
	
	@ApiModelProperty(required = true)
	public String getRemark1() {
		return remark1;
	}
	
	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}
	
	@ApiModelProperty(required = true)
	public String getRemark2() {
		return remark2;
	}
	
	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}
	
	@ApiModelProperty(required = true)
	public String getRemark3() {
		return remark3;
	}
	
	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}
	
	@ApiModelProperty(required = true)
	public String getRemark4() {
		return remark4;
	}
	
	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}
	
	@ApiModelProperty(required = true)
	public String getRemark5() {
		return remark5;
	}
	
	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}
		
	@ApiModelProperty(required = true)
	public String getRemark6() {
		return remark6;
	}

	public void setRemark6(String remark6) {
		this.remark6 = remark6;
	}

	@ApiModelProperty(required = true)
	public String getRemark7() {
		return remark7;
	}

	public void setRemark7(String remark7) {
		this.remark7 = remark7;
	}

	@ApiModelProperty(required = true)
	public String getRemark8() {
		return remark8;
	}

	public void setRemark8(String remark8) {
		this.remark8 = remark8;
	}

	@ApiModelProperty(required = true)
	public String getRemark9() {
		return remark9;
	}

	public void setRemark9(String remark9) {
		this.remark9 = remark9;
	}

	@ApiModelProperty(required = true)
	public String getRemark10() {
		return remark10;
	}

	public void setRemark10(String remark10) {
		this.remark10 = remark10;
	}

	@ApiModelProperty(required = true)
	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	
	@ApiModelProperty(required = true)
	public Date getLastUpdate() {
		return lastUpdate;
	}
	
	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public String getNewArtistName() {
		return newArtistName;
	}

	public String getArtistName() {
		return artistName;
	}

	public String getCampaignId() {
		return campaignId;
	}

	/**
	 * Stored at Remark_2.
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param artistName
	 */
	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}

	/**
	 * Stored at Remark_3.
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param campaignId
	 */
	public void setCampaignId(String campaignId) {
		this.campaignId = campaignId;
	}

	public void setNewArtistName(String newArtistName) {
		this.newArtistName = newArtistName;
	}

	public String getContentId() {
		return contentId;
	}

	public String getContentName() {
		return contentName;
	}

	/**
	 * Stored at Remark_4. 
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param contentId
	 */
	public void setContentId(String contentId) {
		this.contentId = contentId;
	}

	public void setContentName(String contentName) {
		this.contentName = contentName;
	}

	public String getInitialCampaignId() {
		return initialCampaignId;
	}

	/**
	 * Stored at Remark_5. 
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param initialCampaignId
	 */
	public void setInitialCampaignId(String initialCampaignId) {
		this.initialCampaignId = initialCampaignId;
	}

	public String getSetAsDefault() {
		return setAsDefault;
	}

	/**
	 * Remark_1 bit flag, bit value is 2.
	 * @param setAsDefault
	 */
	public void setSetAsDefault(String setAsDefault) {
		this.setAsDefault = setAsDefault;
	}

	public long getGifteeMsisdn() {
		return gifteeMsisdn;
	}

	public void setGifteeMsisdn(long gifteeMsisdn) {
		this.gifteeMsisdn = gifteeMsisdn;
	}

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public long getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(long collectionId) {
		this.collectionId = collectionId;
	}

	public long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(long greetingId) {
		this.greetingId = greetingId;
	}

	public long getGlobalScheduleId() {
		return globalScheduleId;
	}

	/**
	 * Remark_1 bit flag, bit value is 1.
	 * @param globalScheduleId
	 */
	public void setGlobalScheduleId(long globalScheduleId) {
		this.globalScheduleId = globalScheduleId;
	}

	public boolean isOriginalPrice() {
		return isOriginalPrice;
	}

	/**
	 * Remark_1 bit flag, bit value is 4.
	 * @param isOriginalPrice
	 */
	public void setOriginalPrice(boolean isOriginalPrice) {
		this.isOriginalPrice = isOriginalPrice;
	}
	
	public long getCopySourceMsisdn() {
		return copySourceMsisdn;
	}

	/**
	 * Stored at Remark_6. 
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param copySourceMsisdn
	 */
	public void setCopySourceMsisdn(long copySourceMsisdn) {
		this.copySourceMsisdn = copySourceMsisdn;
	}
	

	public long getGifterMsisdn() {
		return gifterMsisdn;
	}

	/**
	 * Stored at Remark_6.
	 * @see {@link ActionCode#unmarshallToRemarks(UserTransactionAudit)}
	 * @param copySourceMsisdn
	 */
	public void setGifterMsisdn(long gifterMsisdn) {
		this.gifterMsisdn = gifterMsisdn;
	}
	
	
	/**
	 * Sets bit-wise values to remark 1.
	 * @see UserTransactionAudit#BIT_FLAG_GLOBAL_SCHEDULE
	 * @see UserTransactionAudit#BIT_FLAG_SET_AS_DEFAULT
	 * @see UserTransactionAudit#BIT_FLAG_ORIGINAL_PRICE
	 * @see UserTransactionAudit#BIT_FLAG_COPY_CONTENT
	 * @return
	 */
	public int getRemark1BitFlags(){
		int bitFlags = 0b00000000;
		
		if(this.getGlobalScheduleId() > 0){
			bitFlags = bitFlags | BIT_FLAG_GLOBAL_SCHEDULE;
		}
		if(this.isOriginalPrice()){
			bitFlags = bitFlags | BIT_FLAG_ORIGINAL_PRICE;
		}
		if("true".equals(this.getSetAsDefault())){
			bitFlags = bitFlags | BIT_FLAG_SET_AS_DEFAULT;
		}
		if(this.getCopySourceMsisdn() > 0) {
			bitFlags = bitFlags | BIT_FLAG_COPY_CONTENT;
		}
		
		return bitFlags;
	}
	
	public String toDelimitedString(String delimiter){
		// base on sequence of database table music_suite_profile.user_transaction_audit
		return String.join(delimiter, 
				String.valueOf(this.getProfileId()), String.valueOf(this.getSubType()), 
				this.getReferenceId(), this.getTransactionId(), 
				String.valueOf(this.getServiceId()),  String.valueOf(this.getServicePackageId()),
				String.valueOf(this.getActionCode()), this.getActionItemId(), this.getActionItemName(),
				this.getChannel(),  String.valueOf(this.getCpId()),  String.valueOf(this.getMusicLabelId()),
				String.valueOf(this.getPriceId()),  String.valueOf(this.getPriceAmount()), String.valueOf(this.getDurationInDay()),
				String.valueOf(this.getResultCode()), this.getResultDescription(),
				this.getRemark1(),this.getRemark2(),this.getRemark3(),this.getRemark4(),this.getRemark5(),
				this.getRemark6(),this.getRemark7(),this.getRemark8(),this.getRemark9(),this.getRemark10()
				);
		
		
	}
}
