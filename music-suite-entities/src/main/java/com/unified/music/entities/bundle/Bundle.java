package com.unified.music.entities.bundle;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.MultiplePromptable;
import com.unified.music.entities.Picturable;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Prompt;
import com.unified.music.entities.Reviewable;
import com.unified.music.entities.Translation;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.price.Price;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Bundle implements Picturable, Reviewable, Approvable, MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private int approvalStatusValue = -1;
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
//    private Service service;
    private String submittedBy;
    private Date approvedDate;
    private Date rejectedDate;
    private String reviewedBy;
    private String comment;
    private ContentProvider contentProvider;
    private String description;
    private boolean recommended = false;
    private Date releaseDate;
    private Date deactivationDate;
    private boolean giftAllowed = true;
    private boolean swapAllowed = true;
    private boolean charged = true;
    private boolean renewable = true;
    private Integer redemptionPoint;
    private Price downloadPrice;
    private Price renewalPrice;
    private Integer dayLifecycle;
    private Integer renewalDayLifecycle;
    private String dayLifecycleUnit;
    private String renewalDayLifecycleUnit;
    private Integer displayPosition;
    private boolean show = true;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private String approvedBy;
    private String lastModifiedBy;
    private String createdBy;
    private List<BundleItem> bundleItemList;
    private List<Translation> translationList;
    private List<Picture> pictureList;
    private Integer recordLabelId;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }

    @Override
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

//	public void setService(Service service) {
//		this.service = service;
//	}

	@Override
    public void setSubmittedBy(String submittedBy) {
        this.submittedBy = submittedBy;
    }

    @Override
    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    @Override
    public void setRejectedDate(Date rejectedDate) {
        this.rejectedDate = rejectedDate;
    }

    @Override
    public void setReviewedBy(String reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    @Override
    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setContentProvider(ContentProvider contentProvider) {
        this.contentProvider = contentProvider;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setDeactivationDate(Date deactivationDate) {
        this.deactivationDate = deactivationDate;
    }

    public void setGiftAllowed(boolean giftAllowed) {
        this.giftAllowed = giftAllowed;
    }

    public void setSwapAllowed(boolean swapAllowed) {
        this.swapAllowed = swapAllowed;
    }

    public void setCharged(boolean charged) {
        this.charged = charged;
    }

    public void setRenewable(boolean renewable) {
        this.renewable = renewable;
    }

    public void setRedemptionPoint(Integer redemptionPoint) {
        this.redemptionPoint = redemptionPoint;
    }

    public void setDownloadPrice(Price downloadPrice) {
        this.downloadPrice = downloadPrice;
    }

    public void setRenewalPrice(Price renewalPrice) {
        this.renewalPrice = renewalPrice;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

	public void setRenewalDayLifecycle(Integer renewalDayLifecycle) {
		this.renewalDayLifecycle = renewalDayLifecycle;
	}

	public void setDayLifecycleUnit(String dayLifecycleUnit) {
		this.dayLifecycleUnit = dayLifecycleUnit;
	}

	public void setRenewalDayLifecycleUnit(String renewalDayLifecycleUnit) {
		this.renewalDayLifecycleUnit = renewalDayLifecycleUnit;
	}

	public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public void setShow(boolean show) {
        this.show = show;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }
    

    public void setBundleItemList(List<BundleItem> bundleItemList) {
        this.bundleItemList = bundleItemList;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

	@Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @Override
    public Prompt getPrompt() {
        return prompt;
    }

    @Override
    public String getPromptFile() {
        return prompt.getPromptFile();
    }

    @Override
    public String getPromptUrl() {
        return prompt.getPromptUrl();
    }

    @Override
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }
    
//    @ApiModelProperty(required = true)
//    public Service getService() {
//		return service;
//	}
    
    @Override
    public String getApprovalStatusDescription(){
        return approvalStatus.getDescription();
    }

    @Override
    public String getSubmittedBy() {
        return submittedBy;
    }

    @Override
    public Date getApprovedDate() {
        return approvedDate;
    }

    @Override
    public Date getRejectedDate() {
        return rejectedDate;
    }

    @Override
    public String getReviewedBy() {
        return reviewedBy;
    }

    @Override
    public String getComment() {
        return comment;
    }

    @ApiModelProperty(required = true)
    public ContentProvider getContentProvider() {
        return contentProvider;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = true)
    public boolean isRecommended() {
        return recommended;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getReleaseDate() {
        return releaseDate;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getDeactivationDate() {
        return deactivationDate;
    }

    @ApiModelProperty(required = true)
    public boolean isGiftAllowed() {
        return giftAllowed;
    }

    @ApiModelProperty(required = true)
    public boolean isSwapAllowed() {
        return swapAllowed;
    }

    @ApiModelProperty(required = true)
    public boolean isCharged() {
        return charged;
    }

    @ApiModelProperty(required = true)
    public boolean isRenewable() {
        return renewable;
    }

    @ApiModelProperty(hidden = true)
    public Integer getRedemptionPoint() {
        return redemptionPoint;
    }

    @ApiModelProperty(required = true)
    public Price getDownloadPrice() {
        return downloadPrice;
    }

    @ApiModelProperty(required = true)
    public Price getRenewalPrice() {
        return renewalPrice;
    }

    @ApiModelProperty(required = true)
    public Integer getDayLifecycle() {
        return dayLifecycle;
    }
    
    public Integer getRenewalDayLifecycle() {
		return renewalDayLifecycle;
	}
    
    public String getDayLifecycleUnit() {
		return dayLifecycleUnit;
	}
    
    public String getRenewalDayLifecycleUnit() {
		return renewalDayLifecycleUnit;
	}

    @ApiModelProperty(required = true)
    public Integer getDisplayPosition() {
        return displayPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }
    
    @ApiModelProperty(required = true)
	public String getApprovedBy() {
		return approvedBy;
	}

    @ApiModelProperty(required = true)
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

    @ApiModelProperty(required = true)
	public String getCreatedBy() {
		return createdBy;
	}

    @ApiModelProperty(required = true)
    public List<BundleItem> getBundleItemList() {
        return bundleItemList;
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

    @ApiModelProperty(required = true)
    public List<BundleItem> getDefaultBundleItemList(){

        if(this.bundleItemList == null){
            return Collections.emptyList();
        }
        else {
            return this.bundleItemList.stream().filter(BundleItem::isDefaultItem).collect(Collectors.toList());
        }
    }

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	@Override
	public List<Picture> getPictureList() {
		return pictureList;
	}

	@Override
	public void setPictureList(List<Picture> pictureList) {
		this.pictureList = pictureList;
	}

	public int getApprovalStatusValue() {
		return approvalStatusValue;
	}

	public void setApprovalStatusValue(int approvalStatusValue) {
		this.approvalStatusValue = approvalStatusValue;
		
		this.approvalStatus = ApprovalStatus.getEnumByValue(approvalStatusValue);
	}
	
	@ApiModelProperty(hidden = true) @JsonIgnore
	public Integer getRecordLabelId() {
		return recordLabelId;
	}

	public void setRecordLabelId(Integer recordLabelId) {
		this.recordLabelId = recordLabelId;
	}
}
