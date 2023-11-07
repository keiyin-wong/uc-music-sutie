package com.unified.music.entities.recordedcontent;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@ApiModel
@ToString
public class RecordedContent implements Identifiable, Approvable {

    private Long id;
    private long profileMsisdn;
    private String name;
    private String file;
    private String url = "";
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
    private Date approvedDate;
    private Date rejectedDate;
    private List<RecordedContentService> recordedContentServiceList;
    private List<Service> serviceList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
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

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    public void setRejectedDate(Date rejectedDate) {
        this.rejectedDate = rejectedDate;
    }

    public void setRecordedContentServiceList(List<RecordedContentService> recordedContentServiceList) {
        this.recordedContentServiceList = recordedContentServiceList;
    }

    public void setServiceIdList(List<Integer> serviceIdList){

        if(serviceIdList == null || serviceIdList.isEmpty()){
            this.recordedContentServiceList = null;
        }
        else {

            this.recordedContentServiceList = serviceIdList.stream().map((Integer sId) -> {

                RecordedContentService recordedContentService = new RecordedContentService();
                recordedContentService.setServiceId(sId);

                return recordedContentService;

            }).collect(Collectors.toList());

        }

    }

    public void setServiceList(List<Service> serviceList) {
        this.serviceList = serviceList;
        this.recordedContentServiceList = serviceList.stream().map((Service s) -> {

            RecordedContentService recordedContentService = new RecordedContentService();
            recordedContentService.setServiceId(s.getId());

            return recordedContentService;

        }).collect(Collectors.toList());
    }

    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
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
    public String getApprovalStatusDescription() {
        return approvalStatus.getDescription();
    }

    @ApiModelProperty(required = true)
    public Date getApprovedDate() {
        return approvedDate;
    }

    @ApiModelProperty(required = true)
    public Date getRejectedDate() {
        return rejectedDate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<RecordedContentService> getRecordedContentServiceList() {
        return recordedContentServiceList;
    }

    @ApiModelProperty(required = true)
    public List<Service> getServiceList() {
        return serviceList;
    }
}
