package com.unified.music.batch.task.uploadcontent;

import java.util.ArrayList;
import java.util.List;

import com.unified.music.batch.constants.ResponseCodes;

/**
 * Saved values to determine whether each is inserted or not. Also used to determine delete if hit error
 * @author ym_low
 *
 */
public class InsertedContent {
	private Long genreId = -1L;
	private Long recordLabelId = -1L;
	private List<Long> contentArtistIdList = new ArrayList<>();
	private Long albumMainArtistId = -1L;
	private Long albumId = -1L;
	private Long contentId = -1L;
	private ResponseCodes responseCode = ResponseCodes.INITIALIZE;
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
	public ResponseCodes getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(ResponseCodes responseCode) {
		this.responseCode = responseCode;
	}
	@Override
	public String toString() {
		return "InsertedUploadContent [genreId=" + genreId + ", recordLabelId=" + recordLabelId
				+ ", contentArtistIdList=" + contentArtistIdList + ", albumMainArtistId=" + albumMainArtistId
				+ ", albumId=" + albumId + ", contentId=" + contentId + ", responseCode=" + responseCode + "]";
	}
	
}
