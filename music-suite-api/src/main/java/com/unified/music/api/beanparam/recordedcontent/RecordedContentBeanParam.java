package com.unified.music.api.beanparam.recordedcontent;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class RecordedContentBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("file")
    private String file;

    @ApiParam(required = false)
    @FormParam("serviceCodes")
    private String serviceCodes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getServiceCodes() {
        return serviceCodes;
    }

    public void setServiceCodes(String serviceCodes) {
        this.serviceCodes = serviceCodes;
    }
}
