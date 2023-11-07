package com.unified.music.entities.content;

import com.unified.music.entities.artist.Artist;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class ContentArtist {

	private long contentId;
	private long artistId;
	private long displayPosition;
	private long displayPositionForContent;
    private Artist artist;
    private Content content;
    
    @ApiModelProperty(required = true)
    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @ApiModelProperty(required = true)
	public long getContentId() {
		return contentId;
	}

	public void setContentId(long contentId) {
		this.contentId = contentId;
	}

	@ApiModelProperty(required = true)
	public long getArtistId() {
		return artistId;
	}

	public void setArtistId(long artistId) {
		this.artistId = artistId;
	}

	@ApiModelProperty(required = true)
	public long getDisplayPosition() {
		return displayPosition;
	}

	public void setDisplayPosition(long displayPosition) {
		this.displayPosition = displayPosition;
	}

	@ApiModelProperty(required = true)
	public Content getContent() {
		return content;
	}
	
	public void setContent(Content content) {
		this.content = content;
	}

	@ApiModelProperty(required = true)
	public long getDisplayPositionForContent() {
		return displayPositionForContent;
	}

	public void setDisplayPositionForContent(long displayPositionForContent) {
		this.displayPositionForContent = displayPositionForContent;
	}

	@Override
	public String toString() {
		return "ContentArtist [contentId=" + contentId + ", artistId=" + artistId + ", displayPosition=" + displayPosition + ", displayPositionForContent=" + displayPositionForContent + ", artist=" + artist + ", content=" + content + "]";
	}
}
