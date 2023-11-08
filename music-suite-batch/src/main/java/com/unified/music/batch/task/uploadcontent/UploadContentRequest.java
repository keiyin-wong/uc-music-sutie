package com.unified.music.batch.task.uploadcontent;

import java.util.ArrayList;
import java.util.List;

import com.unified.music.batch.constants.ActionCode;
import com.unified.music.batch.model.Request;

public class UploadContentRequest extends Request{
	
	private String actionCode;		//Always upper case. Achieved at getter.
	private ActionCode actionCodeEnum;
	private String itemId;
	private String musicSuiteId;
	private String recordLabelName;
	private String recordLabelNameOthers;
	private String contentName;
	private String contentNameOthers;
	private String contentArtistName;
	private String contentArtistNameOthers;
	private String isrcCode;
	private String albumName;
	private String albumNameOthers;
	private String upcCode;
	private String albumMainArtistName;
	private String albumMainArtistNameOthers;
	private String languageName;
	private String genreName;
	private String contentServicePackageId;
	private String releaseDate;
	private String albumImageName;
	private String artistImageName;
	private String contentFileName;
	private String previewFileName;
	private String ivrFileName;
	
	private List<String> contentArtistNameList = new ArrayList<>();
	private List<String> contentArtistNameOthersList = new ArrayList<>();
	private long languageId = -1;
	private String cpName;
	private long cpId = -1;
	
	private String originateFilePath;
	
	public ActionCode getActionCodeEnum() {
		return actionCodeEnum;
	}

	public void setActionCodeEnum(ActionCode actionCodeEnum) {
		this.actionCodeEnum = actionCodeEnum;
	}

	public String getItemId() {
		return itemId;
	}

	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	public String getRecordLabelName() {
		return recordLabelName;
	}

	public void setRecordLabelName(String recordLabelName) {
		this.recordLabelName = recordLabelName;
	}

	public String getRecordLabelNameOthers() {
		return recordLabelNameOthers;
	}

	public void setRecordLabelNameOthers(String recordLabelNameOthers) {
		this.recordLabelNameOthers = recordLabelNameOthers;
	}

	public String getContentName() {
		return contentName;
	}


	public void setContentName(String contentName) {
		this.contentName = contentName;
	}


	public String getContentNameOthers() {
		return contentNameOthers;
	}


	public void setContentNameOthers(String contentNameOthers) {
		this.contentNameOthers = contentNameOthers;
	}


	public String getContentArtistName() {
		return contentArtistName;
	}


	public void setContentArtistName(String contentArtistName) {
		this.contentArtistName = contentArtistName;
	}


	public String getContentArtistNameOthers() {
		return contentArtistNameOthers;
	}


	public void setContentArtistNameOthers(String contentArtistNameOthers) {
		this.contentArtistNameOthers = contentArtistNameOthers;
	}


	public String getIsrcCode() {
		return isrcCode;
	}


	public void setIsrcCode(String isrcCode) {
		this.isrcCode = isrcCode;
	}


	public String getAlbumName() {
		return albumName;
	}


	public void setAlbumName(String albumName) {
		this.albumName = albumName;
	}


	public String getAlbumNameOthers() {
		return albumNameOthers;
	}


	public void setAlbumNameOthers(String albumNameOthers) {
		this.albumNameOthers = albumNameOthers;
	}


	public String getUpcCode() {
		return upcCode;
	}


	public void setUpcCode(String upcCode) {
		this.upcCode = upcCode;
	}


	public String getLanguageName() {
		return languageName;
	}


	public void setLanguageName(String languageName) {
		this.languageName = languageName;
	}


	public String getGenreName() {
		return genreName;
	}


	public void setGenreName(String genreName) {
		this.genreName = genreName;
	}


	public String getContentServicePackageId() {
		return contentServicePackageId;
	}


	public void setContentServicePackageId(String contentServicePackageId) {
		this.contentServicePackageId = contentServicePackageId;
	}


	public String getReleaseDate() {
		return releaseDate;
	}


	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}


	public String getAlbumImageName() {
		return albumImageName;
	}


	public void setAlbumImageName(String albumImageName) {
		this.albumImageName = albumImageName;
	}


	public String getArtistImageName() {
		return artistImageName;
	}


	public void setArtistImageName(String artistImageName) {
		this.artistImageName = artistImageName;
	}


	public String getContentFileName() {
		return contentFileName;
	}


	public void setContentFileName(String contentFileName) {
		this.contentFileName = contentFileName;
	}


	public String getPreviewFileName() {
		return previewFileName;
	}


	public void setPreviewFileName(String previewFileName) {
		this.previewFileName = previewFileName;
	}

	public String getOriginateFilePath() {
		return originateFilePath;
	}


	public void setOriginateFilePath(String originateFilePath) {
		this.originateFilePath = originateFilePath;
	}

	public List<String> getContentArtistNameList() {
		return contentArtistNameList;
	}


	public void setContentArtistNameList(List<String> contentArtistNameList) {
		this.contentArtistNameList = contentArtistNameList;
	}


	public List<String> getContentArtistNameOthersList() {
		return contentArtistNameOthersList;
	}


	public void setContentArtistNameOthersList(List<String> contentArtistNameOthersList) {
		this.contentArtistNameOthersList = contentArtistNameOthersList;
	}
	
	public String getActionCode() {
		if(actionCode != null && !actionCode.isEmpty()) {
			return actionCode.toUpperCase();
		}
		return actionCode;
	}

	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	public String getMusicSuiteId() {
		return musicSuiteId;
	}

	public void setMusicSuiteId(String musicSuiteId) {
		this.musicSuiteId = musicSuiteId;
	}

	public String getAlbumMainArtistName() {
		return albumMainArtistName;
	}

	public void setAlbumMainArtistName(String albumMainArtistName) {
		this.albumMainArtistName = albumMainArtistName;
	}

	public String getAlbumMainArtistNameOthers() {
		return albumMainArtistNameOthers;
	}

	public void setAlbumMainArtistNameOthers(String albumMainArtistNameOthers) {
		this.albumMainArtistNameOthers = albumMainArtistNameOthers;
	}
	
	public long getLanguageId() {
		return languageId;
	}

	public void setLanguageId(long languageId) {
		this.languageId = languageId;
	}
	
	public long getCpId() {
		return cpId;
	}

	public void setCpId(long cpId) {
		this.cpId = cpId;
	}

	public String getCpName() {
		return cpName;
	}

	public void setCpName(String cpName) {
		this.cpName = cpName;
	}

	public String getIvrFileName() {
		return ivrFileName;
	}

	public void setIvrFileName(String ivrFileName) {
		this.ivrFileName = ivrFileName;
	}

	@Override
	public String toString() {
		return "UploadContentRequest [actionCode=" + actionCode + ", actionCodeEnum=" + actionCodeEnum + ", itemId="
				+ itemId + ", musicSuiteId=" + musicSuiteId + ", recordLabelName=" + recordLabelName
				+ ", recordLabelNameOthers=" + recordLabelNameOthers + ", contentName=" + contentName
				+ ", contentNameOthers=" + contentNameOthers + ", contentArtistName=" + contentArtistName
				+ ", contentArtistNameOthers=" + contentArtistNameOthers + ", isrcCode=" + isrcCode + ", albumName="
				+ albumName + ", albumNameOthers=" + albumNameOthers + ", upcCode=" + upcCode + ", albumMainArtistName="
				+ albumMainArtistName + ", albumMainArtistNameOthers=" + albumMainArtistNameOthers + ", languageName="
				+ languageName + ", genreName=" + genreName + ", contentServicePackageId=" + contentServicePackageId
				+ ", releaseDate=" + releaseDate + ", albumImageName=" + albumImageName + ", artistImageName="
				+ artistImageName + ", contentFileName=" + contentFileName + ", previewFileName=" + previewFileName
				+ ", ivrFileName=" + ivrFileName + ", contentArtistNameList=" + contentArtistNameList
				+ ", contentArtistNameOthersList=" + contentArtistNameOthersList + ", languageId=" + languageId
				+ ", cpName=" + cpName + ", cpId=" + cpId + ", originateFilePath=" + originateFilePath
				+ ", getReferenceId()=" + getReferenceId() + "]";
	}
	
}
