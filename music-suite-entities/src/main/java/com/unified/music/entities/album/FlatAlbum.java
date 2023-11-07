package com.unified.music.entities.album;

import java.util.List;

public class FlatAlbum {

	private long id;
	private List<FlatAlbumTranslation> albumTranslation;
	private String name;
	private String albumImageUrl;
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public List<FlatAlbumTranslation> getAlbumTranslation() {
		return albumTranslation;
	}

	public void setAlbumTranslation(List<FlatAlbumTranslation> albumTranslation) {
		this.albumTranslation = albumTranslation;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAlbumImageUrl() {
		return albumImageUrl;
	}

	public void setAlbumImageUrl(String albumImageUrl) {
		this.albumImageUrl = albumImageUrl;
	}

}