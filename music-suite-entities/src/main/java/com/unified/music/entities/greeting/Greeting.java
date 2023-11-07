package com.unified.music.entities.greeting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.Errorable;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.Activatable;
import com.unified.music.entities.Activatable.ActivationStatus;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.price.Price;

import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@ToString
public class Greeting implements Approvable, Errorable, Activatable, Identifiable {

	private Long id;
    private long profileMsisdn;
    private String transactionId = UUID.randomUUID().toString();
    private int serviceId;
    private String file;
    private String url = "";
    private int approvalStatusValue = 0;
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
    private String reviewedBy;
    private Date approvedDate;
    private Date rejectedDate;
    private String rejectedReason;
    private int downloadChannelId;
    private Price downloadPrice = new Price();
    private ErrorCode errorCode;
    private String errorDescription;
    private boolean defaultUponApproval;
    private boolean enabled = true;
    private ActivationStatus activationStatus = ActivationStatus.INACTIVE;
    private boolean renewable;
    private Price renewalPrice = new Price();
    private Integer dayLifecycle;
    private Date reminderDate;
    private Date expiryDate;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Renewal> renewalList;

    @Override
	public Long getId() {
		return id;
	}

    @Override
	public void setId(Long id) {
		this.id = id;
	}
	
    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }
    
	public String getTransactionId() {
		return transactionId;
	}
	
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public void setUrl(String url) {
        this.url = url;
    }
    
	@Override
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        this.approvalStatusValue = approvalStatus.getValue();
    }
	
	public void setApprovalStatusValue(int approvalStatusValue) {
		this.approvalStatusValue = approvalStatusValue;
		this.approvalStatus = ApprovalStatus.getEnumByValue(approvalStatusValue);
	}
	
	public int getApprovalStatusValue() {
		return approvalStatusValue;
	}

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    public void setRejectedDate(Date rejectedDate) {
        this.rejectedDate = rejectedDate;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }


    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(required = true)
    public String getFile() {
        return file;
    }

    @ApiModelProperty(required = true)
    public String getUrl() {
        return url;
    }

    @Override
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }

    @Override
    public String getApprovalStatusDescription() {
        return approvalStatus.getDescription();
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getApprovedDate() {
        return approvedDate;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getRejectedDate() {
        return rejectedDate;
    }

	public String getRejectedReason() {
		return rejectedReason;
	}

	public void setRejectedReason(String rejectedReason) {
		this.rejectedReason = rejectedReason;
	}

	public int getDownloadChannelId() {
		return downloadChannelId;
	}

	public void setDownloadChannelId(int downloadChannelId) {
		this.downloadChannelId = downloadChannelId;
	}

	public Price getDownloadPrice() {
		return downloadPrice;
	}

	public void setDownloadPrice(Price downloadPrice) {
		this.downloadPrice = downloadPrice;
	}

	public String getErrorDescription() {
		return errorDescription;
	}

	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}

	public boolean isDefaultUponApproval() {
		return defaultUponApproval;
	}

	public void setDefaultUponApproval(boolean defaultUponApproval) {
		this.defaultUponApproval = defaultUponApproval;
	}

	@ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @Override
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

    @Override
	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

    @ApiModelProperty(required = true)
	public boolean isRenewable() {
		return renewable;
	}

	public void setRenewable(boolean renewable) {
		this.renewable = renewable;
	}

	@ApiModelProperty(required = true)
	public Price getRenewalPrice() {
		return renewalPrice;
	}

	public void setRenewalPrice(Price renewalPrice) {
		this.renewalPrice = renewalPrice;
	}

	@ApiModelProperty(required = true)
	public Integer getDayLifecycle() {
		return dayLifecycle;
	}

	public void setDayLifecycle(Integer dayLifecycle) {
		this.dayLifecycle = dayLifecycle;
	}

	@ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public Date getReminderDate() {
		return reminderDate;
	}

	public void setReminderDate(Date reminderDate) {
		this.reminderDate = reminderDate;
	}

	@ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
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

	@Override
	public void setErrorCode(Integer errorCode) {
		this.errorCode = ErrorCode.getErrorCodeFromInt(errorCode);
	}

	@Override
	public Integer getErrorCode() {
		return errorCode == null ? null : errorCode.getValue();
	}
	
    public void setRenewalList(List<Renewal> renewalList) {
        this.renewalList = renewalList;
    }
    
    @ApiModelProperty(required = true)
    public List<Renewal> getRenewalList() {
        return renewalList;
    }

	public String getReviewedBy() {
		return reviewedBy;
	}

	public void setReviewedBy(String reviewedBy) {
		this.reviewedBy = reviewedBy;
	}
}
