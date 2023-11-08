package com.unified.music.batch.config;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.batch.services.DummyApiService;
import com.unified.music.entities.systemparameter.SystemParameter;

@Component
public class SystemParaConfig {
	
	@Autowired
	private DummyApiService apiService;
	
	private static String rootFilePath;
	private static String contentPreviewFilePath;
	private static String contentPlaybackFilePath;
	private static String artistPictureFilePath;
	private static String albumPictureFilePath;
	
	public String getSystemParaValueByName(String systemParaName) throws SQLException {
		SystemParameter systemParameter = apiService.systemParameterMapper.getByName(systemParaName);
		if(systemParameter != null) {
			return systemParameter.getValue();
		}
		throw new IllegalArgumentException("Invalid system para name");
	}
	
	public String getRootFilePath() throws SQLException {
		if(rootFilePath == null) {
			rootFilePath = getSystemParaValueByName("ROOT_FILE_UPLOAD_PATH");
		}
		return rootFilePath;
	}
	
	public String getContentPreviewFilePath() throws SQLException {
		if(contentPreviewFilePath != null) {
			contentPreviewFilePath = getRootFilePath() + getSystemParaValueByName("CONTENT_PREVIEW_FILE_PATH");
		}
		return contentPreviewFilePath;
	}
	
	public String getContentPlaybackFilePath() throws SQLException {
		if(contentPlaybackFilePath != null) {
			contentPlaybackFilePath = getRootFilePath() + getSystemParaValueByName("CONTENT_PLAYBACK_FILE_PATH"); 
		}
		return contentPlaybackFilePath;
	}
	
	public String getArtistPictureFilePath() throws SQLException {
		if(artistPictureFilePath != null) {
			artistPictureFilePath = getRootFilePath() + getSystemParaValueByName("ARTIST_PICTURE_PATH"); 
		}
		return artistPictureFilePath;
	}
	
	public String getAlbumPictureFilePath() throws SQLException {
		if(albumPictureFilePath != null) {
			albumPictureFilePath = getRootFilePath() + getSystemParaValueByName("ALBUM_PICTURE_PATH"); 
		}
		return albumPictureFilePath;
	}
	
}
