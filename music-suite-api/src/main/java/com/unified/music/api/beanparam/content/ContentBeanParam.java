package com.unified.music.api.beanparam.content;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

import com.fasterxml.jackson.annotation.JsonFormat;

@ToString
public class ContentBeanParam {

	@ApiParam(required = false)
    @FormParam("id")
    private Long id;
	
    @ApiParam(required = false)
    @FormParam("name")
    private String name;
    
    @ApiParam(required = false)
    @FormParam("comment")
    private String comment;

    @ApiParam(required = false)
    @FormParam("description")
    private String description;
    
    @ApiParam(required = false, value="(Optional) Language ID to indicate the language of the content")
    @FormParam("languageId")
    private Long languageId;

    @ApiParam(required = false)
    @FormParam("recommended")
    private Boolean recommended;

    @ApiParam(required = false)
    @FormParam("contentProviderId")
    private Long contentProviderId;

    @ApiParam(required = false, value = "format: yyyy-MM-dd HH:mm:ss")
    @FormParam("releaseDate")
    private String releaseDate;

    @ApiParam(required = false, value = "format: yyyy-MM-dd HH:mm:ss")
    @FormParam("deactivationDate")
    private String deactivationDate;

    @ApiParam(required = false)
    @FormParam("albumIds")
    private String albumIds;

    @ApiParam(required = false)
    @FormParam("isrcCode")
    private String isrcCode;

    @ApiParam(required = false)
    @FormParam("genreIds")
    private String genreIds;

    @ApiParam(required = false)
    @FormParam("tagNames")
    private String tagNames;

    @ApiParam(required = false)
    @FormParam("artistIds")
    private String artistIds;

    @ApiParam(required = false, value="format is {languageId}:{translatedName},{languageId}:{translatedName},etc")
    @FormParam("translationNames")
    private String translationNames;
    
    @ApiParam(required = false, value="format is {channeId},{channelId}")
    @FormParam("channelIds")
    private String channelIds;

    @ApiParam(required = false)
    @FormParam("promptTempFileIds")
    private String promptTempFileIds;
    
    @ApiParam(required = false)
    @FormParam("promptPlaybackFileIds")
    private String promptPlaybackFileIds;
    
    @ApiParam(required = false)
    @FormParam("promptPreviewFileIds")
    private String promptPreviewFileIds;
    
    @ApiParam(required = false)
    @FormParam("recordLabelId")
    private Long recordLabelId;
    
    @ApiParam(required = false)
    @FormParam("approvedBy")
    private String approvedBy;
    
    @ApiParam(required = false)
    @FormParam("lastModifiedBy")
    private String lastModifiedBy;
    
    @ApiParam(required = false)
    @FormParam("createdBy")
    private String createdBy;
    
    @ApiParam(required = false)
    @FormParam("version")
    private Integer version;
    
    @ApiParam(required = false)
    @FormParam("editedContent")
    private String editedContent;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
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

    public Long getLanguageId() {
		return languageId;
	}

	public void setLanguageId(Long languageId) {
		this.languageId = languageId;
	}

	public Boolean getRecommended() {
        return recommended;
    }

    public void setRecommended(Boolean recommended) {
        this.recommended = recommended;
    }

    public Long getContentProviderId() {
        return contentProviderId;
    }

    public void setContentProviderId(Long contentProviderId) {
        this.contentProviderId = contentProviderId;
    }

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public String getDeactivationDate() {
        return deactivationDate;
    }

    public void setDeactivationDate(String deactivationDate) {
        this.deactivationDate = deactivationDate;
    }
    
    public String getAlbumIds() {
		return albumIds;
	}

	public void setAlbumIds(String albumIds) {
		this.albumIds = albumIds;
	}

	public String getIsrcCode() {
        return isrcCode;
    }

    public void setIsrcCode(String isrcCode) {
        this.isrcCode = isrcCode;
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

	public String getChannelIds() {
		return channelIds;
	}

	public void setChannelIds(String channelIds) {
		this.channelIds = channelIds;
	}

	public String getPromptTempFileIds() {
        return promptTempFileIds;
    }

    public void setPromptTempFileIds(String promptTempFileIds) {
        this.promptTempFileIds = promptTempFileIds;
    }
    
    public String getPromptPlaybackFileIds() {
		return promptPlaybackFileIds;
	}

	public void setPromptPlaybackFileIds(String promptPlaybackFileIds) {
		this.promptPlaybackFileIds = promptPlaybackFileIds;
	}

	public String getPromptPreviewFileIds() {
		return promptPreviewFileIds;
	}

	public void setPromptPreviewFileIds(String promptPreviewFileIds) {
		this.promptPreviewFileIds = promptPreviewFileIds;
	}

	public Long getRecordLabelId() {
        return recordLabelId;
    }

    public void setRecordLabelId(Long recordLabelId) {
        this.recordLabelId = recordLabelId;
    }
    
    public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public String getEditedContent() {
		return editedContent;
	}

	public void setEditedContent(String editedContent) {
		this.editedContent = editedContent;
	}
	
	
}
