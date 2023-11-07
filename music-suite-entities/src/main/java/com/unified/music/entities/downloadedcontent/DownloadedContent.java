package com.unified.music.entities.downloadedcontent;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Activatable;
import com.unified.music.entities.Errorable;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.price.Price;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@ApiModel
@ToString
public class DownloadedContent implements Identifiable, Errorable, Activatable {


    private Long id;
    private long profileMsisdn;
    private Long gifterMsisdn;
    private String transactionId = UUID.randomUUID().toString();
    private long contentId;
    private Content content = new Content();
    private Bundle bundle = new Bundle();
    private long globalScheduleId;
    private int serviceId;
    private int servicePackageId;
    private ActivationStatus activationStatus = ActivationStatus.INACTIVE;
    private Date downloadDate;
    private String downloadChannel;
    private Price downloadPrice = new Price();
    private String downloadPriceDescription;
    private int downloadPriceValue;
    private ErrorCode errorCode;
    private String errorDescription;
    private boolean renewable;
    private Price renewalPrice = new Price();
    private Integer dayLifecycle;
    private Date reminderDate;
    private Date expiryDate;
    private Integer campaignId;
    private String remark1;
    private String remark2;
    private String remark3;
    private String remark4;
    private String remark5;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Renewal> renewalList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setGifterMsisdn(Long gifterMsisdn) {
        this.gifterMsisdn = gifterMsisdn;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public void setActivationStatus(ActivationStatus activationStatus) {
        this.activationStatus = activationStatus;
    }

    public void setDownloadDate(Date downloadDate) {
        this.downloadDate = downloadDate;
    }

    public void setDownloadChannel(String downloadChannel) {
        this.downloadChannel = downloadChannel;
    }

    public void setDownloadPrice(Price downloadPrice) {
        this.downloadPrice = downloadPrice;
    }

    public void setDownloadPriceDescription(String downloadPriceDescription) {
        this.downloadPriceDescription = downloadPriceDescription;
    }

    public void setDownloadPriceValue(int downloadPriceValue) {
        this.downloadPriceValue = downloadPriceValue;
    }

    @Override
    public void setErrorCode(Integer errorCode) {
    	
        this.errorCode = ErrorCode.getErrorCodeFromInt(errorCode);
    }

    @Override
    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    public void setRenewable(boolean renewable) {
        this.renewable = renewable;
    }

    public void setRenewalPrice(Price renewalPrice) {
        this.renewalPrice = renewalPrice;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }
    
    public void setReminderDate(Date reminderDate) {
        this.reminderDate = reminderDate;
    }
    
    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setRenewalList(List<Renewal> renewalList) {
        this.renewalList = renewalList;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(required = false)
    public Long getGifterMsisdn() {
        return gifterMsisdn;
    }

    @ApiModelProperty(required = true)
    public String getTransactionId() {
        return transactionId;
    }

    @ApiModelProperty(required = true)
    public Content getContent() {
        return content;
    }

    @ApiModelProperty(required = false)
    public Bundle getBundle() {
        return bundle;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }
    
    @ApiModelProperty(required = false, value="If not available, it means this content was not linked to any subscription profile (i.e. ala-carte download")
    public int getServicePackageId() {
		return servicePackageId;
	}

	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}

    @Override
    public ActivationStatus getActivationStatus() {
        return activationStatus;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getDownloadDate() {
        return downloadDate;
    }

    @ApiModelProperty(required = true)
    public String getDownloadChannel() {
        return downloadChannel;
    }

    @ApiModelProperty(required = true)
    public Price getDownloadPrice() {
        return downloadPrice;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public String getDownloadPriceDescription() {
        return downloadPriceDescription;
    }

    @ApiModelProperty(required = true)
    public int getDownloadPriceValue() {
        return downloadPriceValue;
    }

    @Override
    public Integer getErrorCode() {
        return errorCode == null ? null : errorCode.getValue();
    }

    @Override
    public String getErrorDescription() {
        return errorDescription;
    }

    @ApiModelProperty(required = true)
    public boolean isRenewable() {
        return renewable;
    }

    @ApiModelProperty(required = true)
    public Price getRenewalPrice() {
        return renewalPrice;
    }

    @ApiModelProperty(required = false)
    public Integer getDayLifecycle() {
        return dayLifecycle;
    }

    @ApiModelProperty(required = false)
    public Date getReminderDate() {
        return reminderDate;
    }
    
    @ApiModelProperty(required = true)
    public Date getExpiryDate() {
        return expiryDate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(required = true)
    public List<Renewal> getRenewalList() {
        return renewalList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
	public long getContentId() {
		return contentId;
	}

	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
    
	public Integer getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(Integer campaignId) {
		this.campaignId = campaignId;
	}

	@ApiModelProperty(required = false)
	public String getRemark1() {
		return remark1;
	}

	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}

	@ApiModelProperty(required = false)
	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	@ApiModelProperty(required = false)
	public String getRemark3() {
		return remark3;
	}

	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}

	@ApiModelProperty(required = false)
	public String getRemark4() {
		return remark4;
	}

	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}

	@ApiModelProperty(required = false)
	public String getRemark5() {
		return remark5;
	}

	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}

	public long getGlobalScheduleId() {
		return globalScheduleId;
	}

	public void setGlobalScheduleId(long globalScheduleId) {
		this.globalScheduleId = globalScheduleId;
	}
	
	


}
