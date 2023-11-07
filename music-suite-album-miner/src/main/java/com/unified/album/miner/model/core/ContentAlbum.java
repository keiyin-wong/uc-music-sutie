package com.unified.album.miner.model.core;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name = "content_albums")
@IdClass(ContentAlbumId.class)
public class ContentAlbum implements java.io.Serializable {

	@Id
	@Column(name = "content_id")
	private Integer contentId; 
	
	@Id
	@Column(name = "album_id")
	private Integer albumId;

	@Column(name = "display_position")
	private Integer displayPosition;
	
	@Column(name = "display_position_for_content")
	private Integer displayPositionForContent;

	public ContentAlbum() {
	}
	

	public ContentAlbum(Integer contentId, Integer albumId, Integer displayPosition) {
		this.contentId = contentId;
		this.albumId = albumId;
		this.displayPosition = displayPosition;
	}


	public Integer getContentId() {
		return contentId;
	}


	public void setContentId(Integer contentId) {
		this.contentId = contentId;
	}


	public Integer getAlbumId() {
		return albumId;
	}


	public void setAlbumId(Integer albumId) {
		this.albumId = albumId;
	}


	
	public Integer getDisplayPosition() {
		return displayPosition;
	}


	public void setDisplayPosition(Integer displayPosition) {
		this.displayPosition = displayPosition;
	}


	public Integer getDisplayPositionForContent() {
		return displayPositionForContent;
	}


	public void setDisplayPositionForContent(Integer displayPositionForContent) {
		this.displayPositionForContent = displayPositionForContent;
	}


}
