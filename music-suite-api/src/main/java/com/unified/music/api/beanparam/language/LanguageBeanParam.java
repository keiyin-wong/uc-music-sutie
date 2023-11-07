package com.unified.music.api.beanparam.language;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataParam;

@ToString
public class LanguageBeanParam {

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
