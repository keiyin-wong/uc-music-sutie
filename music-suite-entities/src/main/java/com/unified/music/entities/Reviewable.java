package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

public interface Reviewable {

    public void setSubmittedBy(String submittedBy);

    public void setApprovedDate(Date approvedDate);

    public void setRejectedDate(Date rejectedDate);

    public void setReviewedBy(String reviewedBy);

    public void setComment(String comment);

    @ApiModelProperty(required = false)
    public String getSubmittedBy();

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getApprovedDate();

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getRejectedDate();

    @ApiModelProperty(required = false)
    public String getReviewedBy();

    @ApiModelProperty(required = false)
    public String getComment();

}
