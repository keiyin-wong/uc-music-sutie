package com.unified.music.api.beanparam.album;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class AlbumBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("description")
    private String description;
    
    @ApiParam(required = false)
    @FormParam("upc code")
    private String upcCode;

    @ApiParam(required = false)
    @FormParam("recommended")
    private Boolean recommended;

    @ApiParam(required = false)
    @FormParam("yearReleased")
    private Integer yearReleased;

    @ApiParam(required = false)
    @FormParam("recordLabelId")
    private Long recordLabelId;

    @ApiParam(required = false)
    @FormParam("genreIds")
    private String genreIds;

    @ApiParam(required = false)
    @FormParam("tagNames")
    private String tagNames;

    @ApiParam(required = false)
    @FormParam("artistIds")
    private String artistIds;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }   

	public String getUpcCode() {
		return upcCode;
	}
	
    public void setUpcCode(String upcCode) {
		this.upcCode = upcCode;
	}

	public Boolean getRecommended() {
        return recommended;
    }

    public void setRecommended(Boolean recommended) {
        this.recommended = recommended;
    }

    public Integer getYearReleased() {
        return yearReleased;
    }

    public void setYearReleased(Integer yearReleased) {
        this.yearReleased = yearReleased;
    }

    public Long getRecordLabelId() {
        return recordLabelId;
    }

    public void setRecordLabelId(Long recordLabelId) {
        this.recordLabelId = recordLabelId;
    }

    public String getGenreIds() {
        return genreIds;
    }

    public void setGenreIds(String genreIds) {
        this.genreIds = genreIds;
    }

    public String getTagNames() {
        return tagNames;
    }

    public void setTagNames(String tagNames) {
        this.tagNames = tagNames;
    }

    public String getArtistIds() {
        return artistIds;
    }

    public void setArtistIds(String artistIds) {
        this.artistIds = artistIds;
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
