package com.unified.music.api.beanparam.callerblacklist;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class CallerBlacklistBeanParam {

    @ApiParam(required = false)
    @FormParam("callerName")
    private String callerName;

    @ApiParam(required = false)
    @FormParam("callerMsisdn")
    private Long callerMsisdn;

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public Long getCallerMsisdn() {
        return callerMsisdn;
    }

    public void setCallerMsisdn(Long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }
}
