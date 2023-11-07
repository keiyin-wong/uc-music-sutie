package com.unified.music.api.beanparam.bundle;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class BundleItemBeanParam {

    @ApiParam(required = false)
    @FormParam("contentId")
    private Long contentId;

    @ApiParam(required = false)
    @FormParam("serviceCode")
    private String serviceCode;

    public Long getContentId() {
        return contentId;
    }

    public void setContentId(Long contentId) {
        this.contentId = contentId;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }
}
