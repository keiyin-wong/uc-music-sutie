package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class Prompt {

    private String promptFile;
    private String promptUrl = "";

    public void setPromptFile(String promptFile) {
        this.promptFile = promptFile;
    }

    public void setPromptUrl(String promptUrl) {
        this.promptUrl = promptUrl;
    }


    public String getPromptFile() {
        return promptFile;
    }

    public String getPromptUrl() {
        return promptUrl;
    }
}
