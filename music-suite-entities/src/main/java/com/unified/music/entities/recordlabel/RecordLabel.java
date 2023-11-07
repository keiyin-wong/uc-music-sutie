package com.unified.music.entities.recordlabel;

import com.unified.music.entities.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class RecordLabel implements MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private Integer contentProviderId;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Translation> translationList;
    private String lastModifiedBy;
    private String createdBy;

    @Override
    public void setId(Long id) {
        this.id = id;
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
    
    public Integer getContentProviderId() {
		return contentProviderId;
	}

	public void setContentProviderId(Integer contentProviderId) {
		this.contentProviderId = contentProviderId;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
    
    public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

    @Override
    public Long getId() {
        return id;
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
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}
}
