package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class CommentBeanParam {

    @ApiParam(required = false)
    @FormParam("reviewedBy")
    private String reviewedBy;

    @ApiParam(required = false)
    @FormParam("comment")
    private String comment;

    public String getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(String reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
