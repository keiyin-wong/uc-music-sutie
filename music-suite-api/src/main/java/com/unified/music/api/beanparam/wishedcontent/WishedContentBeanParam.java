package com.unified.music.api.beanparam.wishedcontent;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class WishedContentBeanParam {

    @ApiParam(required = false)
    @FormParam("callerMsisdn")
    private Long callerMsisdn;

    @ApiParam(required = false)
    @FormParam("contentId")
    private Long contentId;

    public Long getCallerMsisdn() {
        return callerMsisdn;
    }

    public void setCallerMsisdn(Long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public Long getContentId() {
        return contentId;
    }

    public void setContentId(Long contentId) {
        this.contentId = contentId;
    }
}
