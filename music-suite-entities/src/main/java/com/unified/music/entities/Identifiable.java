package com.unified.music.entities;

import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public interface Identifiable {

    public void setId(Long id);

    @ApiModelProperty(required = true)
    public Long getId();


}
