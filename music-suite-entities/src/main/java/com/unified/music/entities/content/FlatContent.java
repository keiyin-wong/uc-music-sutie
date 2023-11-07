package com.unified.music.entities.content;

import java.util.List;

import com.unified.music.entities.album.FlatAlbum;
import com.unified.music.entities.artist.FlatArtist;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class FlatContent {

	private Long id;
	private String name;
	private List<FlatContentTranslation> contentTranslation;
	private List<FlatArtist> artist;
	private List<FlatAlbum> album;
	private Integer displayPosition;
	private String description;
	private Integer downloadCounter;
	private Integer downloadPrice;
	private boolean charged;
	private boolean renewable;
	private Integer dayLifecycle;
	private List<ContentPlayback> contentPlaybackList;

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

	public List<FlatContentTranslation> getContentTranslation() {
		return contentTranslation;
	}

	public void setContentTranslation(List<FlatContentTranslation> contentTranslation) {
		this.contentTranslation = contentTranslation;
	}

	public List<FlatArtist> getArtist() {
		return artist;
	}

	public void setArtist(List<FlatArtist> artist) {
		this.artist = artist;
	}

	public List<FlatAlbum> getAlbum() {
		return album;
	}

	public void setAlbum(List<FlatAlbum> album) {
		this.album = album;
	}

	public Integer getDisplayPosition() {
		return displayPosition;
	}

	public void setDisplayPosition(Integer displayPosition) {
		this.displayPosition = displayPosition;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getDownloadCounter() {
		return downloadCounter;
	}

	public void setDownloadCounter(Integer downloadCounter) {
		this.downloadCounter = downloadCounter;
	}

	public Integer getDownloadPrice() {
		return downloadPrice;
	}

	public void setDownloadPrice(Integer downloadPrice) {
		this.downloadPrice = downloadPrice;
	}

	public List<ContentPlayback> getContentPlaybackList() {
		return contentPlaybackList;
	}

	public void setContentPlaybackList(List<ContentPlayback> contentPlaybackList) {
		this.contentPlaybackList = contentPlaybackList;
	}

	public boolean isCharged() {
		return charged;
	}

	public void setCharged(boolean charged) {
		this.charged = charged;
	}

	public boolean isRenewable() {
		return renewable;
	}

	public void setRenewable(boolean renewable) {
		this.renewable = renewable;
	}

	public Integer getDayLifecycle() {
		return dayLifecycle;
	}

	public void setDayLifecycle(Integer dayLifecycle) {
		this.dayLifecycle = dayLifecycle;
	}

}