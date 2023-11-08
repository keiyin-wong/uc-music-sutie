package com.unified.music.batch.test.dummy;

import java.util.UUID;

import com.unified.music.batch.task.uploadcontent.UploadContentRequest;

/**
 * Complex dummy object creations for insert / upload
 * @author ym_low
 *
 */
public class InitBaseDummy {

	//UPDATE
	// Same album artist with 2nd content artist
	
	// Change based on target folder and file that contains /IMG, /MP3, /WAV files
	
	public static final String EXISTING_ITEMID = UUID.randomUUID().toString();
	public static final String EXISTING_MUSICSUITEID = "";
	public static final String EXISTING_RECORDLABELNAME = "Solaris Music Entertainment";
	public static final String EXISTING_CONTENTNAME = "Wo Ai Shang Le Yi Ge Lai Zi Bei Jing De Nv Hai";
	public static final String EXISTING_CONTENTNAMEOTHERS = "我爱上了一个来自北京的女孩";
	public static final String EXISTING_CONTENTARTISTNAME = "Carlos Cai Jia Le";
	public static final String EXISTING_CONTENTARTISTNAMEOTHERS = "蔡加乐";
	public static final String EXISTING_ISRCCODE = "MYXR11900009";
	public static final String EXISTING_ALBUMNAME = "ChiangMai Diary";
	public static final String EXISTING_ALBUMNAMEOTHERS = "ChiangMai Diary";
	public static final String EXISTING_UPCCODE = "009555103004574";
	public static final String EXISTING_ALBUMMAINARTISTNAME = "Carlos Cai Jia Le";
	public static final String EXISTING_ALBUMMAINARTISTNAMEOTHERS = "蔡加乐";
	public static final String EXISTING_LANGUAGENAME = "Chinese";
	public static final String EXISTING_GENRENAME = "Mandarin";
	public static final String EXISTING_CONTENTSERVICEPACKAGEID = "1";
	public static final String EXISTING_RELEASEDATE = "17/01/2020";
	public static final String EXISTING_ALBUMIMAGENAME = "ChiangMai Diary_240x240.jpg";
	public static final String EXISTING_ARTISTIMAGENAME = "ChiangMai Diary_240x240.jpg";
	public static final String EXISTING_CONTENTFILENAME = "SOM00046_ALAW.wav";
	public static final String EXISTING_PREVIEWFILENAME = "SOM00046.mp3";
	public static final String EXISTING_ORIGINATEFILEPATHPARENT = "D:\\var\\unified\\music-suite-batch\\uploadcontent\\input\\20200114_001\\";
	public static final String EXISTING_ORIGINATEFILENAME = "20200114_miniTest_update.txt";
	
	private static UploadContentRequest essentialReqUpload;
	
	public static UploadContentRequest uploadBaseContent() {
		essentialReqUpload= new UploadContentRequest();
		essentialReqUpload.setActionCode("I");
		essentialReqUpload.setItemId(EXISTING_ITEMID);
		essentialReqUpload.setMusicSuiteId(EXISTING_MUSICSUITEID);
		essentialReqUpload.setRecordLabelName(EXISTING_RECORDLABELNAME);
		essentialReqUpload.setContentName(EXISTING_CONTENTNAME);
		essentialReqUpload.setContentNameOthers(EXISTING_CONTENTNAMEOTHERS);
		essentialReqUpload.setContentArtistName(EXISTING_CONTENTARTISTNAME);
		essentialReqUpload.setContentArtistNameOthers(EXISTING_CONTENTARTISTNAMEOTHERS);
		essentialReqUpload.setIsrcCode(EXISTING_ISRCCODE);
		essentialReqUpload.setAlbumName(EXISTING_ALBUMNAME);
		essentialReqUpload.setAlbumNameOthers(EXISTING_ALBUMNAMEOTHERS);
		essentialReqUpload.setUpcCode(EXISTING_UPCCODE);
		essentialReqUpload.setAlbumMainArtistName(EXISTING_ALBUMMAINARTISTNAME);
		essentialReqUpload.setAlbumMainArtistNameOthers(EXISTING_ALBUMMAINARTISTNAMEOTHERS);
		essentialReqUpload.setLanguageName(EXISTING_LANGUAGENAME);
		essentialReqUpload.setGenreName(EXISTING_GENRENAME);
		essentialReqUpload.setContentServicePackageId(EXISTING_CONTENTSERVICEPACKAGEID);
		essentialReqUpload.setReleaseDate(EXISTING_RELEASEDATE);
		essentialReqUpload.setAlbumImageName(EXISTING_ALBUMIMAGENAME);
		essentialReqUpload.setArtistImageName(EXISTING_ARTISTIMAGENAME);
		essentialReqUpload.setContentFileName(EXISTING_CONTENTFILENAME);
		essentialReqUpload.setPreviewFileName(EXISTING_PREVIEWFILENAME);
		essentialReqUpload.setOriginateFilePath(EXISTING_ORIGINATEFILEPATHPARENT + EXISTING_ORIGINATEFILENAME);
		return essentialReqUpload;
	}
	
	
	


}
