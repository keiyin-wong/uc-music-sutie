package com.unified.music.api.beanparam.recordlabel;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class RecordLabelBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("translationNames")
    private String translationNames;

    @ApiParam(required = false)
    @FormParam("promptTempFileIds")
    private String promptTempFileIds;
    
    @ApiParam(required = false)
    @FormParam("lastModifiedBy")
    private String lastModifiedBy;
    
    @ApiParam(required = false)
    @FormParam("createdBy")
    private String createdBy;
    
    @ApiParam(required = false)
    @FormParam("contentProviderId")
    private Integer contentProviderId;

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

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getContentProviderId() {
		return contentProviderId;
	}

	public void setContentProviderId(Integer contentProviderId) {
		this.contentProviderId = contentProviderId;
	}
}
