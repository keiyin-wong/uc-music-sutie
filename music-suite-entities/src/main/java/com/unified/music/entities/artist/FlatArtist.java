package com.unified.music.entities.artist;

import java.util.List;

public class FlatArtist {

	private long id;
	private List<FlatArtistTranslation> artistTranslation;
	private String name;
	private String artistImageUrl;

	public List<FlatArtistTranslation> getArtistTranslation() {
		return artistTranslation;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setArtistTranslation(List<FlatArtistTranslation> artistTranslation) {
		this.artistTranslation = artistTranslation;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getArtistImageUrl() {
		return artistImageUrl;
	}

	public void setArtistImageUrl(String artistImageUrl) {
		this.artistImageUrl = artistImageUrl;
	}

}