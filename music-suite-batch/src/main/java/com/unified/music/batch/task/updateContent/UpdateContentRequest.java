package com.unified.music.batch.task.updateContent;

import java.util.ArrayList;
import java.util.List;

import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.task.uploadcontent.UploadContentRequest;
import com.unified.music.entities.content.Content;

public class UpdateContentRequest extends UploadContentRequest{
	private Long genreId = -1L;
	private Long recordLabelId = -1L;
	private List<Long> contentArtistIdList = new ArrayList<>();
	private Long albumMainArtistId = -1L;
	private Long albumId = -1L;
	private Long contentId = -1L;
	private ResponseCodes responseCode = ResponseCodes.INITIALIZE;
	private Content content;
	
	private String tempPromptPlaybackId;
	private String tempPromptPreviewId;
	private String previewChannelIds;
	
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
	public Content getContent() {
		return content;
	}
	public void setContent(Content content) {
		this.content = content;
	}
	public String getTempPromptPlaybackId() {
		return tempPromptPlaybackId;
	}
	public void setTempPromptPlaybackId(String tempPromptPlaybackId) {
		this.tempPromptPlaybackId = tempPromptPlaybackId;
	}
	public String getTempPromptPreviewId() {
		return tempPromptPreviewId;
	}
	public void setTempPromptPreviewId(String tempPromptPreviewId) {
		this.tempPromptPreviewId = tempPromptPreviewId;
	}
	public String getPreviewChannelIds() {
		return previewChannelIds;
	}
	public void setPreviewChannelIds(String previewChannelIds) {
		this.previewChannelIds = previewChannelIds;
	}
	@Override
	public String toString() {
		return "UpdateContentRequest [genreId=" + genreId + ", recordLabelId=" + recordLabelId
				+ ", contentArtistIdList=" + contentArtistIdList + ", albumMainArtistId=" + albumMainArtistId
				+ ", albumId=" + albumId + ", contentId=" + contentId + ", responseCode=" + responseCode + ", content="
				+ content + ", tempPromptPlaybackId=" + tempPromptPlaybackId + ", tempPromptPreviewId="
				+ tempPromptPreviewId + ", previewChannelIds=" + previewChannelIds + ", toString()=" + super.toString() + "]";
	}
}
