package com.unified.music.entities.wishedcontent;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.content.Content;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ToString
public class WishedContent {

    private long callerMsisdn;
    private long contentId;
    private Content content;
    private int serviceId;
    private long ownerProfileMsisdn;
    private Date recordCreateDate;

    public void setCallerMsisdn(long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public void setContentId(long contentId) {
        this.contentId = contentId;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setOwnerProfileMsisdn(long ownerProfileMsisdn) {
        this.ownerProfileMsisdn = ownerProfileMsisdn;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }


    @ApiModelProperty(required = true)
    public long getCallerMsisdn() {
        return callerMsisdn;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getContentId() {
        return contentId;
    }

    @ApiModelProperty(required = true)
    public Content getContent() {
        return content;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(required = false)
    public long getOwnerProfileMsisdn() {
        return ownerProfileMsisdn;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

}
