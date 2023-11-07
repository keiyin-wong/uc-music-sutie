package com.unified.music.entities.album;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.MultiplePromptable;
import com.unified.music.entities.Picturable;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Prompt;
import com.unified.music.entities.Translation;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.tag.Tag;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Album implements Picturable, MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private Integer yearReleased;
    private String description;
    private String upcCode;
    private boolean recommended = false;
    private Integer displayPosition;
    private boolean show = true;
    private Integer contentProviderId;
    private RecordLabel recordLabel;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<AlbumArtist> albumArtistList;
    private List<AlbumGenre> albumGenreList;
    private List<AlbumTag> albumTagList;
    private List<Translation> translationList;
    private List<Picture> pictureList;
    private String createdBy;
    private String lastModifiedBy;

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

    public void setYearReleased(Integer yearReleased) {
        this.yearReleased = yearReleased;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUpcCode(String upcCode) {
		this.upcCode = upcCode;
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

    public Integer getContentProviderId() {
		return contentProviderId;
	}

	public void setContentProviderId(Integer contentProviderId) {
		this.contentProviderId = contentProviderId;
	}

	public void setRecordLabel(RecordLabel recordLabel) {
        this.recordLabel = recordLabel;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setAlbumArtistList(List<AlbumArtist> albumArtistList) {
        this.albumArtistList = albumArtistList;
    }

    public void setAlbumGenreList(List<AlbumGenre> albumGenreList) {
        this.albumGenreList = albumGenreList;
    }

    public void setAlbumTagList(List<AlbumTag> albumTagList) {
        this.albumTagList = albumTagList;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

    @Override
    public void setPictureList(List<Picture> pictureList) {
        this.pictureList = pictureList;
    }

    public void setArtistList(List<Artist> artistList){

        if(artistList == null || artistList.isEmpty()){
            this.albumArtistList = null;
        }
        else {

            this.albumArtistList = artistList.stream().map((Artist a) -> {

                AlbumArtist albumArtist = new AlbumArtist();
                albumArtist.setArtist(a);

                return albumArtist;

            }).collect(Collectors.toList());

        }

    }

    public void setGenreList(List<Genre> genreList){

        if(genreList == null || genreList.isEmpty()){
            this.albumGenreList = null;
        }
        else {

            this.albumGenreList = genreList.stream().map((Genre g) -> {

                AlbumGenre albumGenre = new AlbumGenre();
                albumGenre.setGenre(g);

                return albumGenre;

            }).collect(Collectors.toList());

        }

    }

    public void setTagList(List<Tag> tagList){

        if(tagList == null || tagList.isEmpty()){
            this.albumTagList = null;
        }
        else {

            this.albumTagList = tagList.stream().map((Tag t) -> {

                AlbumTag albumTag = new AlbumTag();
                albumTag.setTag(t);

                return albumTag;

            }).collect(Collectors.toList());

        }

    }
    
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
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

    @ApiModelProperty(required = false)
    public Integer getYearReleased() {
        return yearReleased;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = false, value = "String type because might have 0 padding in front")
    public String getUpcCode() {
		return upcCode;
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

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<AlbumArtist> getAlbumArtistList() {
        return albumArtistList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<AlbumGenre> getAlbumGenreList() {
        return albumGenreList;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<AlbumTag> getAlbumTagList() {
        return albumTagList;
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
    public List<Artist> getArtistList(){

        if(this.albumArtistList == null){
            return Collections.emptyList();
        }
        else {
            return albumArtistList.stream().map(AlbumArtist::getArtist).filter(Objects::nonNull).collect(Collectors.toList());
        }

    }

    @ApiModelProperty(required = true)
    public List<Genre> getGenreList(){

        if(this.albumGenreList == null){
            return Collections.emptyList();
        }
        else {
            return albumGenreList.stream().map(AlbumGenre::getGenre).filter(Objects::nonNull).collect(Collectors.toList());
        }

    }

    @ApiModelProperty(required = true)
    public List<Tag> getTagList(){

        if(this.albumTagList == null){
            return Collections.emptyList();
        }
        else {
            return albumTagList.stream().map(AlbumTag::getTag).filter(Objects::nonNull).collect(Collectors.toList());
        }

    }

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}
	
	public String getCreatedBy() {
		return createdBy;
	}
	
}
