package com.unified.music.api.beanparam.content;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class ContentStreamBeanParam {

    @ApiParam(required = false)
    @FormParam("url")
    private String url;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
