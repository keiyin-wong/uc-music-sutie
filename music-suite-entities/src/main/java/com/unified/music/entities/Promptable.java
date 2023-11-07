package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

public interface Promptable {

    public void setPrompt(Prompt prompt);

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Prompt getPrompt();

    @ApiModelProperty(required = true)
    public String getPromptFile();

    @ApiModelProperty(required = true)
    public String getPromptUrl();

}
