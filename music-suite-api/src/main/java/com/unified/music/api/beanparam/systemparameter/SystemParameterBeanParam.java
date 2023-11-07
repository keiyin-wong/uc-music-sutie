package com.unified.music.api.beanparam.systemparameter;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class SystemParameterBeanParam {

    @ApiParam(required = false)
    @FormParam("value")
    private String value;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
