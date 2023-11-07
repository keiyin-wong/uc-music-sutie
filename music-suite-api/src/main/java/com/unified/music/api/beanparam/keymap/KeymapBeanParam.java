package com.unified.music.api.beanparam.keymap;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class KeymapBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
