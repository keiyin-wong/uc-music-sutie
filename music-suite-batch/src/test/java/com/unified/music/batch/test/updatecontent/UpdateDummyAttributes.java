package com.unified.music.batch.test.updatecontent;

import com.unified.music.batch.task.uploadcontent.UploadContentRequest;

public class UpdateDummyAttributes {
	
	private static UploadContentRequest essentialReqUpdate;
	
	public static final String ITEM_ID = "updatedITEMID";
	public static final String CONTENT_NAME = "updatedContentName";
	public static final String CONTENT_NAME_OTHERS = "updatedContentNameOthers";
	public static final String CONTENT_ARTIST_NAME_OTHERS = "updatedContentArtistNameOthers";
	public static final String ISRC_CODE = "updatedIsrc";
	public static final String ALBUM_NAME_OTHERS = "updatedAlbumNameOthers";
	public static final String UPC_CODE = "202019200";
	public static final String ALBUM_MAIN_ARTIST_OTHERS = "updatedAlbumMainArtistOthers";
	public static final String YEAR_RELEASED = "2020";
	public static final String RELEASE_DATE = "20/1/2020";
	
	public static final String musicSuiteId = "50010";
	private static final String originateFilePathParent = "D:\\var\\unified\\music-suite-batch\\uploadcontent\\input\\20200114_001\\";
	private static final String originateFileName = "20200114_miniTest_update.txt";
	
	public static UploadContentRequest initBaseContent(long musicSuiteId) {
		essentialReqUpdate = new UploadContentRequest();
		essentialReqUpdate.setActionCode("U");
		essentialReqUpdate.setMusicSuiteId(Long.toString(musicSuiteId));
		essentialReqUpdate.setOriginateFilePath(originateFilePathParent + originateFileName);
		return essentialReqUpdate;
	}
}
