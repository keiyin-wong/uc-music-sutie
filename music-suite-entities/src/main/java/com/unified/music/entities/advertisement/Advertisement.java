package com.unified.music.entities.advertisement;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.Reviewable;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.service.Service;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Advertisement implements Identifiable, Reviewable, Approvable {

    private Long id;
    private String name;
    private String file;
    private String url = "";
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
    private String submittedBy;
    private Date approvedDate;
    private Date rejectedDate;
    private String reviewedBy;
    private String comment;
    private ContentProvider contentProvider;
    private boolean enabled = true;
    private Bundle linkedBundle;
    private Content linkedContent;
    private Language targetLanguage;
    private Date startSchedule;
    private Date endSchedule;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<AdvertisementService> advertisementServiceList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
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
    }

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

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setLinkedBundle(Bundle linkedBundle) {
        this.linkedBundle = linkedBundle;
    }

    public void setLinkedContent(Content linkedContent) {
        this.linkedContent = linkedContent;
    }

    public void setTargetLanguage(Language targetLanguage) {
        this.targetLanguage = targetLanguage;
    }

    public void setStartSchedule(Date startSchedule) {
        this.startSchedule = startSchedule;
    }

    public void setEndSchedule(Date endSchedule) {
        this.endSchedule = endSchedule;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setAdvertisementServiceList(List<AdvertisementService> advertisementServiceList) {
        this.advertisementServiceList = advertisementServiceList;
    }

    public void setServiceList(List<Service> serviceList){

        if(serviceList == null || serviceList.isEmpty()){
            this.advertisementServiceList = null;
        }
        else {

            this.advertisementServiceList = serviceList.stream().map((Service s) -> {

                AdvertisementService advertisementService = new AdvertisementService();
                advertisementService.setService(s);

                return advertisementService;

            }).collect(Collectors.toList());

        }

    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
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
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(required = false)
    public Bundle getLinkedBundle() {
        return linkedBundle;
    }

    @ApiModelProperty(required = false)
    public Content getLinkedContent() {
        return linkedContent;
    }

    @ApiModelProperty(required = false)
    public Language getTargetLanguage() {
        return targetLanguage;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getStartSchedule() {
        return startSchedule;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getEndSchedule() {
        return endSchedule;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<AdvertisementService> getAdvertisementServiceList() {
        return advertisementServiceList;
    }

    @ApiModelProperty(required = true)
    public List<Service> getServiceList(){

        if(this.advertisementServiceList == null){
            return Collections.emptyList();
        }
        else {
            return advertisementServiceList.stream().map(AdvertisementService::getService).collect(Collectors.toList());
        }

    }

}
