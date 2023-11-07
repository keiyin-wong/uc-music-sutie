package com.unified.music.entities.language;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.Prompt;
import com.unified.music.entities.Promptable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class Language implements Identifiable, Promptable {

    private Long id;
    private String languageCode;
    private String countryCode;
    private String name;
    private Prompt prompt = new Prompt();
    private Integer displayPosition;
    private boolean defaultLanguage = false;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }
    
    public void setPromptFile(String promptFile) {
        this.prompt.setPromptFile(promptFile);
    }
    
    public void setPromptUrl(String promptUrl) {
        this.prompt.setPromptUrl(promptUrl);
    }

    public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public void setDefaultLanguage(boolean defaultLanguage) {
        this.defaultLanguage = defaultLanguage;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getLanguageCode() {
        return languageCode;
    }

    @ApiModelProperty(required = true)
    public String getCountryCode() {
        return countryCode;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @Override
    public Prompt getPrompt() {
        return prompt;
    }

    @Override
    public String getPromptFile() {
        return prompt.getPromptFile();
    }

    @Override
    public String getPromptUrl() {
        return prompt.getPromptUrl();
    }

    @ApiModelProperty(required = true)
    public Integer getDisplayPosition() {
        return displayPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isDefaultLanguage() {
        return defaultLanguage;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
