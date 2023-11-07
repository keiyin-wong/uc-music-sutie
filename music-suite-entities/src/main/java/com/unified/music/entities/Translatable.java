package com.unified.music.entities;

import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public interface Translatable {

    public void setTranslationList(List<Translation> translationList);

    @ApiModelProperty(required = true)
    public List<Translation> getTranslationList();

}
