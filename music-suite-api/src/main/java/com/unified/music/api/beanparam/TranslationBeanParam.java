package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataParam;

@ToString
public class TranslationBeanParam {

    @ApiParam(required = false)
    @FormDataParam("name")
    private String name;

    @ApiParam(required = false)
    @FormDataParam("languageId")
    private Long languageId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getLanguageId() {
        return languageId;
    }

    public void setLanguageId(Long languageId) {
        this.languageId = languageId;
    }
}
