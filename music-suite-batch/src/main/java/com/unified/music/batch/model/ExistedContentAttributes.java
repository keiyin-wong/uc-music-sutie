package com.unified.music.batch.model;

import java.util.ArrayList;
import java.util.List;

import com.unified.music.batch.task.uploadcontent.UploadContentRequest;

/**
 * Temporary saved values for existing values in DB
 * @author ym_low
 *
 */
public class ExistedContentAttributes extends UploadContentRequest{

	private Long genreId = -1L;
	private Long recordLabelId = -1L;
	private List<Long> contentArtistIdList = new ArrayList<>();
	private List<String> contentArtistNotFound = new ArrayList<>();
	private List<String> contentArtistNotFoundOthers = new ArrayList<>();
	private Long albumMainArtistId = -1L;
	private Long albumId = -1L;
	private Long contentId = -1L;
	public Long getGenreId() {
		return genreId;
	}
	public void setGenreId(Long genreId) {
		this.genreId = genreId;
	}
	public Long getRecordLabelId() {
		return recordLabelId;
	}
	public void setRecordLabelId(Long recordLabelId) {
		this.recordLabelId = recordLabelId;
	}
	public List<Long> getContentArtistIdList() {
		return contentArtistIdList;
	}
	public void setContentArtistIdList(List<Long> contentArtistIdList) {
		this.contentArtistIdList = contentArtistIdList;
	}
	public List<String> getContentArtistNotFound() {
		return contentArtistNotFound;
	}
	public void setContentArtistNotFound(List<String> contentArtistNotFound) {
		this.contentArtistNotFound = contentArtistNotFound;
	}
	public Long getAlbumMainArtistId() {
		return albumMainArtistId;
	}
	public void setAlbumMainArtistId(Long albumMainArtistId) {
		this.albumMainArtistId = albumMainArtistId;
	}
	public Long getAlbumId() {
		return albumId;
	}
	public void setAlbumId(Long albumId) {
		this.albumId = albumId;
	}
	public Long getContentId() {
		return contentId;
	}
	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}
	public List<String> getContentArtistNotFoundOthers() {
		return contentArtistNotFoundOthers;
	}
	public void setContentArtistNotFoundOthers(List<String> contentArtistNotFoundOthers) {
		this.contentArtistNotFoundOthers = contentArtistNotFoundOthers;
	}
	@Override
	public String toString() {
		return "ExistedContentAttributes [genreId=" + genreId + ", recordLabelId=" + recordLabelId
				+ ", contentArtistIdList=" + contentArtistIdList + ", contentArtistNotFound=" + contentArtistNotFound
				+ ", contentArtistNotFoundOthers=" + contentArtistNotFoundOthers + ", albumMainArtistId="
				+ albumMainArtistId + ", albumId=" + albumId + ", contentId=" + contentId + "]";
	}
	
}
