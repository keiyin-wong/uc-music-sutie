package com.unified.music.api.beanparam.tag;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class TagBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("translationNames")
    private String translationNames;

    @ApiParam(required = false)
    @FormParam("promptTempFileIds")
    private String promptTempFileIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTranslationNames() {
        return translationNames;
    }

    public void setTranslationNames(String translationNames) {
        this.translationNames = translationNames;
    }

    public String getPromptTempFileIds() {
        return promptTempFileIds;
    }

    public void setPromptTempFileIds(String promptTempFileIds) {
        this.promptTempFileIds = promptTempFileIds;
    }
}
