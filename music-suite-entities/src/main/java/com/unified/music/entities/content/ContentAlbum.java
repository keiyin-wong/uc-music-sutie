package com.unified.music.entities.content;

import com.unified.music.entities.album.Album;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class ContentAlbum {
	private long contentId;
	private long albumId;
	private long displayPosition;
	private long displayPositionForContent;
	private Album album;
	private Content content;

	@ApiModelProperty(required = true)
	public long getDisplayPosition() {
		return displayPosition;
	}

	public void setDisplayPosition(long displayPosition) {
		this.displayPosition = displayPosition;
	}

	@ApiModelProperty(required = true)
	public long getContentId() {
		return contentId;
	}

	public void setContentId(long contentId) {
		this.contentId = contentId;
	}

	@ApiModelProperty(required = true)
	public long getAlbumId() {
		return albumId;
	}

	public void setAlbumId(long albumId) {
		this.albumId = albumId;
	}

	@ApiModelProperty(required = true)
	public Album getAlbum() {
		return album;
	}

	public void setAlbum(Album album) {
		this.album = album;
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
		return "ContentAlbum [contentId=" + contentId + ", albumId=" + albumId + ", displayPosition=" + displayPosition + ", displayPositionForContent=" + displayPositionForContent + ", album=" + album + ", content=" + content + "]";
	}
}
