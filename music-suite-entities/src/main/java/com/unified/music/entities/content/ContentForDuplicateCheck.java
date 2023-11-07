package com.unified.music.entities.content;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class ContentForDuplicateCheck {
	
	
	private long contentId;
	private String contentName;
	private String albumName;
	private String artistName;
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public String getContentName() {
		return contentName;
	}
	public void setContentName(String contentName) {
		this.contentName = contentName;
	}
	public String getAlbumName() {
		return albumName;
	}
	public void setAlbumName(String albumName) {
		this.albumName = albumName;
	}
	public String getArtistName() {
		return artistName;
	}
	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}
	
	
	
	

}
