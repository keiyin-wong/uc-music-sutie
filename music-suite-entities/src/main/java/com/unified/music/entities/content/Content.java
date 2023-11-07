package com.unified.music.entities.content;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.*;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.tag.Tag;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@ApiModel
@ToString
public class Content implements Reviewable, Approvable, MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private int version;
    private int approvalStatusValue = -1;
    private ApprovalStatus approvalStatus = ApprovalStatus.INCOMPLETE;
    private String submittedBy;
    private Date approvedDate;
    private Date rejectedDate;
    private String reviewedBy;
    private String comment;
    private Date releaseDate;
    private Date deactivationDate;
    private Integer displayPosition;
    private boolean show = true;
    private String isrcCode;
    private ContentProvider contentProvider;
    private String description;
    private boolean recommended = false;
    private RecordLabel recordLabel;
    private Integer downloadCounter;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private Language language;
    private String rejectedReason;
    private List<ContentAlbum> contentAlbumList;
    private List<ContentPlayback> contentPlaybackList;
    private List<ContentStream> contentStreamList;
    private List<ContentPreview> contentPreviewList;
    private List<ContentArtist> contentArtistList;
    private List<ContentGenre> contentGenreList;
    private List<ContentTag> contentTagList;
    private List<ContentService> contentServiceList;
    private List<Translation> translationList;
    private String approvedBy;
    private String lastModifiedBy;
    private String createdBy;
    private ContentBatchWeb contentBatchWeb;
    private Integer contentProviderId;
    private Integer recordLabelId;
    private Long contentIdMin;
    private Long contentIdMax;
    
    @ToString.Exclude
    private String editedContent;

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
    
    public void setVersion(int version) {
		this.version = version;
	}

	@Override
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        this.approvalStatusValue = approvalStatus.getValue();
    }

    @Override
    public void setSubmittedBy(String submittedBy) {
        this.submittedBy = submittedBy;
    }

    @Override
    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    @Override
    public void setRejectedDate(Date rejectedDate) {
        this.rejectedDate = rejectedDate;
    }

    @Override
    public void setReviewedBy(String reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    @Override
    public void setComment(String comment) {
        this.comment = comment;
    }
    
    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
    
    public void setDeactivationDate(Date deactivationDate) {
        this.deactivationDate = deactivationDate;
    }

    public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public void setShow(boolean show) {
        this.show = show;
    }

    public void setIsrcCode(String isrcCode) {
        this.isrcCode = isrcCode;
    }

    public void setContentProvider(ContentProvider contentProvider) {
        this.contentProvider = contentProvider;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }
    
    public void setRecordLabel(RecordLabel recordLabel) {
        this.recordLabel = recordLabel;
    }    

	public void setDownloadCounter(Integer downloadCounter) {
		this.downloadCounter = downloadCounter;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setLanguage(Language language) {
		this.language = language;
	}

	public void setContentPlaybackList(List<ContentPlayback> contentPlaybackList) {
        this.contentPlaybackList = contentPlaybackList;
    }

    public void setContentStreamList(List<ContentStream> contentStreamList) {
        this.contentStreamList = contentStreamList;
    }

    public void setContentPreviewList(List<ContentPreview> contentPreviewList) {
        this.contentPreviewList = contentPreviewList;
    }

    public void setContentArtistList(List<ContentArtist> contentArtistList) {
        this.contentArtistList = contentArtistList;
    }
    
    public void setContentAlbumList(List<ContentAlbum> contentAlbumList) {
    	this.contentAlbumList = contentAlbumList;
    }

    public void setContentGenreList(List<ContentGenre> contentGenreList) {
        this.contentGenreList = contentGenreList;
    }

    public void setContentTagList(List<ContentTag> contentTagList) {
        this.contentTagList = contentTagList;
    }

    public void setContentServiceList(List<ContentService> contentServiceList) {
        this.contentServiceList = contentServiceList;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

    public void setArtistList(List<Artist> artistList){
        if(artistList == null){
            this.contentArtistList = null;
        }
        else {
            this.contentArtistList = artistList.stream().map((Artist a) -> {
                ContentArtist contentArtist = new ContentArtist();
                contentArtist.setArtist(a);
                return contentArtist;
            }).collect(Collectors.toList());
        }
    }
    
    public void setAlbumList(List<Album> albumList) {
    	if(albumList == null) {
    		this.contentAlbumList = null;
    	}
    	else {
    		this.contentAlbumList = albumList.stream().map((Album a) -> {
    			ContentAlbum contentAlbum = new ContentAlbum();
    			contentAlbum.setAlbum(a);
    			return contentAlbum;
    		}).collect(Collectors.toList());
    	}
    }

    public void setGenreList(List<Genre> genreList){
        if(genreList == null){
            this.contentGenreList = null;
        }
        else {
            this.contentGenreList = genreList.stream().map((Genre g) -> {
                ContentGenre contentGenre = new ContentGenre();
                contentGenre.setGenre(g);
                return contentGenre;
            }).collect(Collectors.toList());
        }
    }

    public void setTagList(List<Tag> tagList){
        if(tagList == null){
            this.contentTagList = null;
        }
        else {
            this.contentTagList = tagList.stream().map((Tag t) -> {
                ContentTag contentTag = new ContentTag();
                contentTag.setTag(t);
                return contentTag;
            }).collect(Collectors.toList());
        }
    }
    
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
	
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	public void setEditedContent(String editedContent) {
		this.editedContent = editedContent;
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
    
    public int getVersion() {
		return version;
	}

    @Override
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }

    @Override
    public String getApprovalStatusDescription(){
        return approvalStatus.getDescription();
    }

    @Override
    public String getSubmittedBy() {
        return submittedBy;
    }

    @Override
    public Date getApprovedDate() {
        return approvedDate;
    }

    @Override
    public Date getRejectedDate() {
        return rejectedDate;
    }

    @Override
    public String getReviewedBy() {
        return reviewedBy;
    }

    @Override
    public String getComment() {
        return comment;
    }
    
    public Integer getDownloadCounter() {
		return downloadCounter;
	}

    @ApiModelProperty(required = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getReleaseDate() {
        return releaseDate;
    }

    @ApiModelProperty(required = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getDeactivationDate() {
        return deactivationDate;
    }

    @ApiModelProperty(required = true)
    public Integer getDisplayPosition() {
        return displayPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
    }

    @ApiModelProperty(required = false)
    public String getIsrcCode() {
        return isrcCode;
    }

    @ApiModelProperty(required = true)
    public ContentProvider getContentProvider() {
        return contentProvider;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = true)
    public boolean isRecommended() {
        return recommended;
    }
    
    @ApiModelProperty(required = false)
    public RecordLabel getRecordLabel() {
        return recordLabel;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(required = true)
    public Language getLanguage() {
		return language;
	}

	@ApiModelProperty(required = true)
    public List<ContentPlayback> getContentPlaybackList() {
        return contentPlaybackList;
    }

    @ApiModelProperty(required = true)
    public List<ContentStream> getContentStreamList() {
        return contentStreamList;
    }

    @ApiModelProperty(required = true)
    public List<ContentPreview> getContentPreviewList() {
        return contentPreviewList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ContentArtist> getContentArtistList() {
        return contentArtistList;
    }
    
    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ContentAlbum> getContentAlbumList(){
    	return contentAlbumList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ContentGenre> getContentGenreList() {
        return contentGenreList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ContentTag> getContentTagList() {
        return contentTagList;
    }

    @ApiModelProperty(required = true)
    public List<ContentService> getContentServiceList() {
        return contentServiceList;
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

    @ApiModelProperty(required = true)
    public List<Artist> getArtistList(){
        if(this.contentArtistList == null){
            return Collections.emptyList();
        }
        else {
            return contentArtistList.stream().map(ContentArtist::getArtist).filter(Objects::nonNull).collect(Collectors.toList());
        }
    }
    
    @ApiModelProperty(required = true)
    public List<Album> getAlbumList(){
    	if(this.contentAlbumList == null) {
    		return Collections.emptyList();
    	}
    	else {
    		return contentAlbumList.stream().map(ContentAlbum::getAlbum).filter(Objects::nonNull).collect(Collectors.toList());
    	}
    }

    @ApiModelProperty(required = true)
    public List<Genre> getGenreList(){
        if(this.contentGenreList == null){
            return Collections.emptyList();
        }
        else {
            return contentGenreList.stream().map(ContentGenre::getGenre).filter(Objects::nonNull).collect(Collectors.toList());
        }
    }

    @ApiModelProperty(required = true)
    public List<Tag> getTagList(){
        if(this.contentTagList == null){
            return Collections.emptyList();
        }
        else {
            return contentTagList.stream().map(ContentTag::getTag).filter(Objects::nonNull).collect(Collectors.toList());
        }
    }
    
    public String getApprovedBy() {
		return approvedBy;
	}
    
    public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public int getApprovalStatusValue() {
		return approvalStatusValue;
	}

	public void setApprovalStatusValue(int approvalStatusValue) {
		this.approvalStatusValue = approvalStatusValue;
		
		this.approvalStatus = ApprovalStatus.getEnumByValue(approvalStatusValue);
	}
	
    public void setPromptFile(String promptFile) {
        this.prompt.setPromptFile(promptFile);
    }
    
    public void setPromptUrl(String promptUrl) {
        this.prompt.setPromptUrl(promptUrl);
    }
	
	@ApiModelProperty(hidden = true) @JsonIgnore
	public String getEditedContent() {
		return editedContent;
	}

	public ContentBatchWeb getContentBatchWeb() {
		return contentBatchWeb;
	}

	public void setContentBatchWeb(ContentBatchWeb contentBatchWeb) {
		this.contentBatchWeb = contentBatchWeb;
	}

	public String getRejectedReason() {
		return rejectedReason;
	}

	public void setRejectedReason(String rejectedReason) {
		this.rejectedReason = rejectedReason;
	}

	public Integer getContentProviderId() {
		return contentProviderId;
	}

	public void setContentProviderId(Integer contentProviderId) {
		this.contentProviderId = contentProviderId;
	}

	public Integer getRecordLabelId() {
		return recordLabelId;
	}

	public void setRecordLabelId(Integer recordLabelId) {
		this.recordLabelId = recordLabelId;
	}

	public Long getContentIdMin() {
		return contentIdMin;
	}

	public void setContentIdMin(Long contentIdMin) {
		this.contentIdMin = contentIdMin;
	}

	public Long getContentIdMax() {
		return contentIdMax;
	}

	public void setContentIdMax(Long contentIdMax) {
		this.contentIdMax = contentIdMax;
	}

}