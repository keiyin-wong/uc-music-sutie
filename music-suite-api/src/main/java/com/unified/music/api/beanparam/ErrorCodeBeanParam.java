package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class ErrorCodeBeanParam {

    @ApiParam(required = false)
    @FormParam("errorCode")
    private Integer errorCode;

    @ApiParam(required = false)
    @FormParam("errorDescription")
    private String errorDescription;

    public Integer getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorDescription() {
        return errorDescription;
    }

    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }
}
