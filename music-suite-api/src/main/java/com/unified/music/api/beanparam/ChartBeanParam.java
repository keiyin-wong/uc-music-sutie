package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataParam;

@ToString
public class ChartBeanParam {

    @ApiParam(required = false)
    @FormDataParam("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
