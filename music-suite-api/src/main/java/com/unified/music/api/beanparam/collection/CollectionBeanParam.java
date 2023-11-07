package com.unified.music.api.beanparam.collection;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class CollectionBeanParam {

    @ApiParam(required = false)
    @FormParam("copyAllowed")
    private Boolean copyAllowed;

    public Boolean getCopyAllowed() {
        return copyAllowed;
    }

    public void setCopyAllowed(Boolean copyAllowed) {
        this.copyAllowed = copyAllowed;
    }
}
