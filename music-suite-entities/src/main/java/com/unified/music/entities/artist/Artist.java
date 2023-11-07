package com.unified.music.entities.artist;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Approvable;
import com.unified.music.entities.MultiplePromptable;
import com.unified.music.entities.Picturable;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Prompt;
import com.unified.music.entities.Reviewable;
import com.unified.music.entities.Translation;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.tag.Tag;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Artist implements Reviewable, Picturable, Approvable, MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private int approvalStatusValue = 0;
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;
    private String submittedBy;
    private Date approvedDate;
    private Date rejectedDate;
    private String reviewedBy;
    private String comment;
    private ContentProvider contentProvider;
    private String description;
    private boolean recommended = false;
    private Integer displayPosition;
    private boolean show = true;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<ArtistGenre> artistGenreList;
    private List<ArtistTag> artistTagList;
    private List<Translation> translationList;
    private List<Picture> pictureList;
    private String approvedBy;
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

    @Override
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        this.approvalStatusValue = approvalStatus.getValue();
    }
    
	public int getApprovalStatusValue() {
		return approvalStatusValue;
	}
	
	public void setApprovalStatusValue(int approvalStatusValue) {
		this.approvalStatusValue = approvalStatusValue;	
		this.approvalStatus = ApprovalStatus.getEnumByValue(approvalStatusValue);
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

    public void setContentProvider(ContentProvider contentProvider) {
        this.contentProvider = contentProvider;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }

    public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public void setShow(boolean show) {
        this.show = show;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setArtistGenreList(List<ArtistGenre> artistGenreList) {
        this.artistGenreList = artistGenreList;
    }

    public void setArtistTagList(List<ArtistTag> artistTagList) {
        this.artistTagList = artistTagList;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

    @Override
    public void setPictureList(List<Picture> pictureList) {
        this.pictureList = pictureList;
    }

    public void setGenreList(List<Genre> genreList){

        if(genreList == null || genreList.isEmpty()){
            this.artistGenreList = null;
        }
        else {

            this.artistGenreList = genreList.stream().map((Genre g) -> {

                ArtistGenre artistGenre = new ArtistGenre();
                artistGenre.setGenre(g);

                return artistGenre;

            }).collect(Collectors.toList());

        }

    }

    public void setTagList(List<Tag> tagList){

        if(tagList == null || tagList.isEmpty()){
            this.artistTagList = null;
        }
        else {

            this.artistTagList = tagList.stream().map((Tag t) -> {

                ArtistTag artistTag = new ArtistTag();
                artistTag.setTag(t);

                return artistTag;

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
    public Integer getDisplayPosition() {
        return displayPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ArtistGenre> getArtistGenreList() {
        return artistGenreList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<ArtistTag> getArtistTagList() {
        return artistTagList;
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

    @Override
    public List<Picture> getPictureList() {
        return pictureList;
    }

    @ApiModelProperty(required = true)
    public List<Genre> getGenreList(){

        if(this.artistGenreList == null){
            return Collections.emptyList();
        }
        else {
            return artistGenreList.stream().map(ArtistGenre::getGenre).filter(Objects::nonNull).collect(Collectors.toList());
        }

    }

    @ApiModelProperty(required = true)
    public List<Tag> getTagList(){

        if(this.artistTagList == null){
            return Collections.emptyList();
        }
        else {
            return artistTagList.stream().map(ArtistTag::getTag).filter(Objects::nonNull).collect(Collectors.toList());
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
}
