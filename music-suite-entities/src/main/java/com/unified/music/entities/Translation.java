package com.unified.music.entities;

import java.util.Date;

import com.unified.music.entities.language.Language;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Translation implements Promptable {

    private Long id;
    private Language language;
    private String name;
    private Prompt prompt = new Prompt();
    private Long displayOrder;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setId(Long id) {
        this.id = id;
    }

    public void setLanguage(Language language) {
        this.language = language;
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

	public void setDisplayOrder(Long displayOrder) {
		this.displayOrder = displayOrder;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @ApiModelProperty(required = true)
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public Language getLanguage() {
        return language;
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
    
    @ApiModelProperty(required = false)
    public Long getDisplayOrder() {
		return displayOrder;
	}

    @Override
    public String getPromptUrl() {
        return prompt.getPromptUrl();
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
