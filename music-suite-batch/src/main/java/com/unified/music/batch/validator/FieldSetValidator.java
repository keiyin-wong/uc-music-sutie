package com.unified.music.batch.validator;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.unified.music.batch.constants.ActionCode;
import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.constants.SystemParameterConstants;
import com.unified.music.batch.interfaces.Validable;
import com.unified.music.batch.model.Request;
import com.unified.music.batch.services.DummyApiService;
import com.unified.music.batch.task.uploadcontent.UploadContentRequest;
import com.unified.music.batch.task.uploadcontent.UploadFile;
import com.unified.music.batch.utils.FileOperationUtils;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.contentprovider.ContentProviderAdditionalIdRange;
import com.unified.music.entities.systemparameter.SystemParameter;

@Component
public class FieldSetValidator implements Validable<Request>{
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private DummyApiService apiService;

	@Value("${uploadcontent.input.file.cp-diff.block-same-name-artist:false}")
	private boolean blockSameNameUploadArtist;
	
	@Value("${uploadcontent.input.file.cp-diff.block-same-name-album:false}")
	private boolean blockSameNameUploadAlbum;
	
	@Value("${uploadcontent.input.file.cp-diff.block-same-name-content:false}")
	private boolean blockSameNameUploadContent;
	
	private static final String LOGGING_ERROR_CONST = "{}({}): {}";
	
	@Override
	public ResponseCodes validate(Request request) throws SQLException {
		if(request instanceof UploadContentRequest) {
			return validate((UploadContentRequest)request);
		}
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}
	
	private ResponseCodes validate(UploadContentRequest req) throws SQLException {
		// Action code
//		if(req.getActionCode().isEmpty()) { // validated at process
//			log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ACTION_CODE, ResponseCodes.EMPTY_ACTION_CODE.getCode(), req.getActionCode());
//			return ResponseCodes.EMPTY_ACTION_CODE;
//		}
		if(!req.getActionCode().contentEquals("I") && req.getMusicSuiteId().isEmpty()) {
			log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_MUSIC_SUITE_ID, ResponseCodes.EMPTY_MUSIC_SUITE_ID.getCode(), req.getMusicSuiteId());
			return ResponseCodes.EMPTY_MUSIC_SUITE_ID;
		}
		try{
			req.setActionCodeEnum(ActionCode.valueOf(req.getActionCode()));
		}
		catch(Exception e){
			log.error("req.getActionCode(): {}", req.getActionCode());
			return ResponseCodes.INVALID_ACTION_CODE;
		}
		
		// Content provider name
		if(req.getCpName().isEmpty()) {
			log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CP_NAME, ResponseCodes.EMPTY_CP_NAME.getCode(), req.getCpName());
			return ResponseCodes.EMPTY_CP_NAME;
		}
		ContentProvider contentProvider = apiService.contentProviderMapper.getById(req.getCpId());
		if(contentProvider == null || req.getCpName().length() > 100 || req.getCpId() == -1) {
			log.error("contentProvider: {}", contentProvider);
			log.error("req.getCpName().length(): {}", req.getCpName().length());
			log.error("req.getCpId(): {}", req.getCpId());
			return ResponseCodes.INVALID_CP_NAME;
		}
		if(!req.getMusicSuiteId().isEmpty()) {
			Content content = apiService.contentMapper.getById(Long.parseLong(req.getMusicSuiteId()));
			if(content != null && !contentProvider.getId().equals(content.getContentProvider().getId())) {
				log.error("CP not authorized to perform operations on contents of other CP");
				return ResponseCodes.INVALID_MUSIC_SUITE_ID;
			}
			if(req.getActionCode().contentEquals("I") && 
					contentProvider.getContentIdMin() != null && contentProvider.getContentIdMax() != null) {
				boolean idIsValid = false;
				List<String> idRangeList = new ArrayList<>();
				
				Optional<ContentProvider> cpOpt = Optional.of(contentProvider).filter(cp -> 
				Long.parseLong(req.getMusicSuiteId()) >= cp.getContentIdMin() && 
				Long.parseLong(req.getMusicSuiteId()) <= cp.getContentIdMax());
				idRangeList.add(contentProvider.getContentIdMin() + "-" + contentProvider.getContentIdMax());
				if(cpOpt.isPresent()) {
					idIsValid = true;
				}
				else {
					List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList = apiService.contentProviderAdditionalIdRangeMapper.getByContentProviderId(req.getCpId());
					for(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange : contentProviderAdditionalIdRangeList) {
						Optional<ContentProviderAdditionalIdRange> cpAdditionalOpt = Optional.of(contentProviderAdditionalIdRange).filter(cp -> 
						Long.parseLong(req.getMusicSuiteId()) >= cp.getContentIdMin() && 
						Long.parseLong(req.getMusicSuiteId()) <= cp.getContentIdMax());
						idRangeList.add(contentProviderAdditionalIdRange.getContentIdMin() + "-" + contentProviderAdditionalIdRange.getContentIdMax());
						if(cpAdditionalOpt.isPresent()) {
							idIsValid = true;
							break;
						}
					}
				}
				
				if(!idIsValid) {
					log.error("req.getMusicSuiteId(): {} does not match available range ID: {}", 
							req.getCpId(), String.join(",", idRangeList));
					return ResponseCodes.INVALID_MUSIC_SUITE_ID;
				}
			}
		}
		return ResponseCodes.GENERIC_SUCCESS;
	}
	
	public ResponseCodes validateItemLengthAndType(Request request) {
		boolean isValidFlag = false;
		
//		private String itemId;						NOT NULL
//		private String recordLabelName;				DB LIMIT (100)
//		private String contentName;					DB LIMIT (100)
//		private String contentNameOthers;			DB LIMIT (10000 chars)
//		private String artistName;					DB LIMIT (100)
//		private String artistNameOthers;			DB LIMIT (10000 chars)
//		private String isrcCode;					Optional, 12 alphanumeric chars
//		private String albumName;					Optional, DB LIMIT (100)
//		private String albumNameOthers;				Optional, DB LIMIT (10000 chars)
//		private String upcCode;						Optional, 20 numbers
//		private String languageName;				30 alphanumeric chars
//		private String genreName;					DB LIMIT (30)
//		private String contentServicePackageId;		20 numbers
//		private String releaseDate;					Optional, get first 4 numbers
//		private String albumImageName;				Optional, file extension (parse from system para: PICTURE_FILE_TYPES)
//		private String artistImageName;				Optional, file extension (parse from system para: PICTURE_FILE_TYPES)
//		private String contentFileName;				file extension (parse from system para: CONTENT_PLAYBACK_FILE_TYPES)
//		private String previewFileName;				file extension (parse from system para: CONTENT_PREVIEW_FILE_TYPES)

		if(request instanceof UploadContentRequest) {
			UploadContentRequest req = (UploadContentRequest) request;
			if(!req.getMusicSuiteId().isEmpty() && req.getMusicSuiteId().length() > 20){
				log.error("req.getMusicSuiteId().length(): {}", req.getMusicSuiteId().length());
				return ResponseCodes.INVALID_MUSIC_SUITE_ID;
			}
			if(!req.getMusicSuiteId().isEmpty() && !StringUtils.isNumeric(req.getMusicSuiteId())){
				log.error("req.getMusicSuiteId() is not numeric: {}", req.getMusicSuiteId());
				return ResponseCodes.INVALID_MUSIC_SUITE_ID;
			}
			if (!req.getRecordLabelName().isEmpty() && req.getRecordLabelName().length() > 100) {
				log.error("req.getRecordLabelName().length(): {}", req.getRecordLabelName().length());
				return ResponseCodes.INVALID_RECORD_LABEL_NAME;
			}
			if (!req.getRecordLabelNameOthers().isEmpty() && req.getRecordLabelNameOthers().length() > 2500) {
				log.error("req.getRecordLabelNameOthers().length(): {}", req.getRecordLabelNameOthers().length());
				return ResponseCodes.INVALID_RECORD_LABEL_NAME_OTHERS;
			}
			if(!req.getContentName().isEmpty() && req.getContentName().length() > 300) {
				log.error("req.getRecordLabelName().length(): {}", req.getRecordLabelName().length());
				return ResponseCodes.INVALID_CONTENT_NAME;
			}
			if(!req.getContentNameOthers().isEmpty() && req.getContentNameOthers().length() > 2500) {
				log.error("req.getContentNameOthers().length(): {}", req.getContentNameOthers().length());
				return ResponseCodes.INVALID_CONTENT_NAME_OTHERS;
			}
			if(!req.getContentArtistName().isEmpty() && req.getContentArtistName().length() > 300) {
				log.error("req.getArtistName().length(): {}", req.getContentArtistName().length());
				return ResponseCodes.INVALID_ARTIST_NAME;
			}
			if(!req.getContentArtistNameOthers().isEmpty() && req.getContentArtistNameOthers().length() > 2500) {
				log.error("req.getArtistNameOthers().length(): {}", req.getContentArtistNameOthers().length());
				return ResponseCodes.INVALID_ARTIST_NAME_OTHERS;
			}
			if(!req.getAlbumMainArtistName().isEmpty() && req.getAlbumMainArtistName().length() > 300) {
				log.error("req.getAlbumMainArtistName().length(): {}", req.getAlbumMainArtistName().length());
				return ResponseCodes.INVALID_ALBUM_MAIN_ARTIST;
			}
			if(!req.getAlbumMainArtistNameOthers().isEmpty() && req.getAlbumMainArtistNameOthers().length() > 2500) {
				log.error("req.getAlbumMainArtistNameOthers().length(): {}", req.getAlbumMainArtistNameOthers().length());
				return ResponseCodes.INVALID_ALBUM_MAIN_ARTIST_OTHERS;
			}
			if(!req.getIsrcCode().isEmpty() && req.getIsrcCode().length() > 20) {
				log.error("req.getIsrcCode().length(): {}", req.getIsrcCode().length());
				return ResponseCodes.INVALID_ISRC_CODE;
			}
			if(!req.getAlbumName().isEmpty() && req.getAlbumName().length() > 300) {
				log.error("req.getAlbumName().length(): {}", req.getAlbumName().length());
				return ResponseCodes.INVALID_ALBUM_NAME;
			}
			if(!req.getAlbumNameOthers().isEmpty() && req.getAlbumNameOthers().length() > 2500) {
				log.error("req.getAlbumNameOthers().length(): {}", req.getAlbumNameOthers().length());
				return ResponseCodes.INVALID_ALBUM_NAME_OTHERS;
			}
			if(!req.getUpcCode().isEmpty() && req.getUpcCode().length() > 20 ) {
				log.error("req.getUpcCode().length(): {}. UPC logged may already removed 1 character", req.getUpcCode().length());
				return ResponseCodes.INVALID_UPC_CODE;
			}
			if(!req.getUpcCode().isEmpty() && !StringUtils.isNumeric(req.getUpcCode())) {
				log.error("req.getUpcCode() is not numeric: {}. UPC logged may already removed 1 character", req.getUpcCode());
				return ResponseCodes.INVALID_UPC_CODE;
			}
			if(!req.getLanguageName().isEmpty() && req.getLanguageName().length() > 30) {
				log.error("req.getLanguageName().length(): {}", req.getLanguageName().length());
				return ResponseCodes.INVALID_LANGUAGE_NAME;
			}
			if(!req.getGenreName().isEmpty() && req.getGenreName().length() > 30) {
				log.error("req.getGenreName().length(): {}", req.getGenreName().length());
				return ResponseCodes.INVALID_GENRE_NAME;
			}
			if(!req.getContentServicePackageId().isEmpty() && req.getContentServicePackageId().length() > 20){
				log.error("req.getContentServicePackageId().length(): {}", req.getContentServicePackageId().length());
				return ResponseCodes.INVALID_CONTENT_SERVICE_PACKAGE_ID;
			}
			try {
				if(!req.getContentServicePackageId().isEmpty() && !apiService.getContentServicesPackageById(req).isPresent()) {
					log.error("req.getContentServicePackageId(): {} not found in db", req.getContentServicePackageId());
					return ResponseCodes.INVALID_CONTENT_SERVICE_PACKAGE_ID;	
				}
			} catch (SQLException e) {
				log.error("Not able to query DB", e);
			}
			if(!req.getContentServicePackageId().isEmpty() && !StringUtils.isNumeric(req.getContentServicePackageId())) {
				log.error("req.getContentServicePackageId() is not number: {}", req.getContentServicePackageId());
			}
			if(!req.getReleaseDate().isEmpty()) {
				String releaseYear = req.getReleaseDate().substring(req.getReleaseDate().length() - 4);
				if (!StringUtils.isNumeric(releaseYear)) {
					log.error("req.getReleaseDate() last 4 chars is not number: {}", releaseYear);
					return ResponseCodes.INVALID_RELEASE_YEAR;	
				}
			}
			
			if(!req.getAlbumImageName().isEmpty() && !req.getArtistImageName().isEmpty()) {
				for(int i = 0 ; apiService.pictureFileTypes.length > i ; i++) {
					if(req.getAlbumImageName().toUpperCase().endsWith(apiService.pictureFileTypes[i].toUpperCase()) || 
							req.getArtistImageName().toUpperCase().endsWith(apiService.pictureFileTypes[i].toUpperCase())) {
						isValidFlag = true;
					}
				}
			}
			if(req.getAlbumImageName().isEmpty()) {
				log.warn("No album image provided");
				isValidFlag = true;
			}
			if(req.getArtistImageName().isEmpty()) {
				log.warn("No artist image provided");
				isValidFlag = true;
			}
			
			// Flag back for later use
			if(isValidFlag) {
				isValidFlag = false;
			}
			else {
				log.error("Album image extension: {} or Artist image extension: {} is not valid", req.getAlbumImageName(), req.getArtistImageName());
				log.info("Valid file extension for image: {}", (Object[])apiService.pictureFileTypes);
				return ResponseCodes.INVALID_ALBUM_ARTIST_IMAGE_EXTENSION;
			}
			
			if(!req.getContentFileName().isEmpty()) {
				for(int i = 0 ; apiService.contentPlayBackFileTypes.length > i ; i++) {
					if(req.getContentFileName().toUpperCase().endsWith(apiService.contentPlayBackFileTypes[i].toUpperCase())) {
						isValidFlag = true;
					}
				}
			}
			if(req.getContentFileName().isEmpty() && req.getActionCodeEnum() == ActionCode.U) {
				isValidFlag = true;
			}
			if(isValidFlag) {
				isValidFlag = false;
			}
			else {
				log.error("Content playback file extension: {} is not valid", req.getContentFileName());
				log.info("Valid file extension for content playback: {}", (Object[])apiService.contentPlayBackFileTypes);
				return ResponseCodes.INVALID_CONTENT_FILE_NAME_EXTENSION;
			}
			
			if(apiService.isRequiredPreviewFile) {
				if(!req.getPreviewFileName().isEmpty()) {
					for(int i = 0 ; apiService.contentPreviewFileTypes.length > i ; i++) {
						if(req.getPreviewFileName().toUpperCase().endsWith(apiService.contentPreviewFileTypes[i].toUpperCase())) {
							isValidFlag = true;
						}
					}
				}
				if(req.getPreviewFileName().isEmpty() && req.getActionCodeEnum() == ActionCode.U) {
					isValidFlag = true;
				}
				if(isValidFlag) {
					isValidFlag = false;
				} else {
					log.error("Content subweb preview file extension: {} is not valid", req.getPreviewFileName());
					log.info("Valid file extension for content preview: {}", (Object[])apiService.contentPreviewFileTypes);
					return ResponseCodes.INVALID_CONTENT_PREVIEW_NAME_EXTENSION;
				}
				
				if(!req.getIvrFileName().isEmpty()) {
					for(int i = 0 ; apiService.contentPreviewFileTypes.length > i ; i++) {
						if(req.getIvrFileName().toUpperCase().endsWith(apiService.contentPreviewFileTypes[i].toUpperCase())) {
							isValidFlag = true;
						}
					}
				}
				if(req.getIvrFileName().isEmpty() && req.getActionCodeEnum() == ActionCode.U) {
					isValidFlag = true;
				}
				if(isValidFlag) {
					isValidFlag = true;
				} else {
					log.error("Content ivr preview file extension: {} is not valid", req.getIvrFileName());
					log.info("Valid file extension for content preview: {}", (Object[])apiService.contentPreviewFileTypes);
					return ResponseCodes.INVALID_CONTENT_PREVIEW_NAME_EXTENSION;
				}
			}
			
			
			return ResponseCodes.GENERIC_SUCCESS;
		}
		
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}
	
	public ResponseCodes validateNullAndEmpty(Request request) {
		if(request instanceof UploadContentRequest) {
			UploadContentRequest req = (UploadContentRequest) request;
			// NULL / EMPTY CHECKS
			if(req.getItemId().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ITEM_ID, ResponseCodes.EMPTY_ITEM_ID.getCode(), req.getItemId());
				return ResponseCodes.EMPTY_ITEM_ID;
			}
			if(req.getRecordLabelName().isEmpty() && apiService.isRequiredMusicLabel) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_RECORD_LABEL_NAME, ResponseCodes.EMPTY_RECORD_LABEL_NAME.getCode(), req.getRecordLabelName());
				return ResponseCodes.EMPTY_RECORD_LABEL_NAME;
			}
			if(req.getRecordLabelNameOthers().isEmpty() && apiService.isRequiredMusicLabel) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_RECORD_LABEL_NAME_OTHERS, ResponseCodes.EMPTY_RECORD_LABEL_NAME_OTHERS.getCode(), req.getRecordLabelNameOthers());
				return ResponseCodes.EMPTY_RECORD_LABEL_NAME_OTHERS;
			}
			if(req.getContentName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CONTENT_NAME , ResponseCodes.EMPTY_CONTENT_NAME.getCode(), req.getContentName());
				return ResponseCodes.EMPTY_CONTENT_NAME;
			}
			if(req.getContentNameOthers().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CONTENT_NAME_OTHERS , ResponseCodes.EMPTY_CONTENT_NAME_OTHERS.getCode(), req.getContentNameOthers());
				return ResponseCodes.EMPTY_CONTENT_NAME_OTHERS;
			}
			if(req.getContentArtistName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ARTIST_NAME , ResponseCodes.EMPTY_ARTIST_NAME.getCode(), req.getContentArtistName());
				return ResponseCodes.EMPTY_ARTIST_NAME;
			}
			if(req.getContentArtistNameOthers().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ARTIST_NAME_OTHERS , ResponseCodes.EMPTY_ARTIST_NAME_OTHERS.getCode(), req.getContentArtistNameOthers());
				return ResponseCodes.EMPTY_ARTIST_NAME_OTHERS;
			}
//						if(req.getIsrcCode().isEmpty()) {
//							log.error("req.getIsrcCode(): {}", req.getIsrcCode());
//							return false;
//						}
//						if(req.getAlbumName()== null || req.getAlbumName().isEmpty()) {
//							log.error("req.getAlbumName(): {}", req.getAlbumName());
//							return false;
//						}
//						if(req.getAlbumNameOthers()== null || req.getAlbumNameOthers().isEmpty()) {
//							log.error("req.getAlbumNameOthers(): {}", req.getAlbumNameOthers());
//							return false;
//						}
//						if(req.getUpcCode()== null || req.getUpcCode().isEmpty()) {
//							log.error("req.getUpcCode(): {}", req.getUpcCode());
//							return false;
//						}
			if(!req.getAlbumName().isEmpty() && req.getAlbumMainArtistName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST , ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST.getCode(), req.getAlbumMainArtistName());
				return ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST;
			}
			if(!req.getAlbumName().isEmpty() && req.getAlbumMainArtistNameOthers().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST_OTHERS , ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST_OTHERS.getCode(), req.getAlbumMainArtistNameOthers());
				return ResponseCodes.EMPTY_ALBUM_MAIN_ARTIST_OTHERS;
			}
			if(req.getLanguageName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_LANGUAGE_NAME , ResponseCodes.EMPTY_LANGUAGE_NAME.getCode(), req.getLanguageName());
				return ResponseCodes.EMPTY_LANGUAGE_NAME;
			}
			if(req.getGenreName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_GENRE_NAME , ResponseCodes.EMPTY_GENRE_NAME.getCode(), req.getGenreName());
				return ResponseCodes.EMPTY_GENRE_NAME;
			}
			if(req.getContentServicePackageId().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CONTENT_SERVICE_PACKAGE_ID , ResponseCodes.EMPTY_CONTENT_SERVICE_PACKAGE_ID.getCode(), req.getContentServicePackageId());
				return ResponseCodes.EMPTY_CONTENT_SERVICE_PACKAGE_ID;
			}
//						if(req.getReleaseDate().isEmpty()) {
//							log.error("req.getReleaseDate(): {}", req.getReleaseDate());
//							return false;
//						}
//						if(req.getAlbumImageName().isEmpty()) {
//							log.error("req.getAlbumImageName(): {}", req.getAlbumImageName());
//							return false;
//						}
//						if(req.getArtistImageName().isEmpty()) {
//							log.error("req.getArtistImageName(): {}", req.getArtistImageName());
//							return false;
//						}
			if(req.getContentFileName().isEmpty()) {
				log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CONTENT_FILE_NAME , ResponseCodes.EMPTY_CONTENT_FILE_NAME.getCode(), req.getContentFileName());
				return ResponseCodes.EMPTY_CONTENT_FILE_NAME;
			}
			if(apiService.isRequiredPreviewFile) {
				if(req.getPreviewFileName().isEmpty()) {
					log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_CONTENT_PREVIEW_NAME , ResponseCodes.EMPTY_CONTENT_PREVIEW_NAME.getCode(), req.getPreviewFileName());
					return ResponseCodes.EMPTY_CONTENT_PREVIEW_NAME;
				}
				if(req.getIvrFileName().isEmpty()) {
					log.error(LOGGING_ERROR_CONST, ResponseCodes.EMPTY_IVR_PREVIEW_NAME , ResponseCodes.EMPTY_IVR_PREVIEW_NAME.getCode(), req.getIvrFileName());
					return ResponseCodes.EMPTY_IVR_PREVIEW_NAME;
				}
			}
			
			
			return ResponseCodes.GENERIC_SUCCESS;
		}
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}
	
	public ResponseCodes validateUploadFileExists(Request request, UploadFile uploadFile) {
		if(request instanceof UploadContentRequest) {
			UploadContentRequest req = (UploadContentRequest) request;
			
			File folder = uploadFile.getDirectory(req);
			Optional<String> actualFileName = FileOperationUtils.getActualFileName(folder.toPath(), uploadFile.getFileName(req));
			
			if(actualFileName.isPresent()) {
				return ResponseCodes.GENERIC_SUCCESS;
			}
			
			log.error("No such file exists: {} for {}. Stopping insert...", folder.toPath().resolve(uploadFile.getFileName(req)), uploadFile);
			switch(uploadFile) {
				case ALBUM_IMAGE:
					return ResponseCodes.FILE_NOT_FOUND_ALBUM_IMAGE;
				case ARTIST_IMAGE:
					return ResponseCodes.FILE_NOT_FOUND_ARTIST_IMAGE;
				case CONTENT_IVR_PREVIEW_TEMP:
					return ResponseCodes.FILE_NOT_FOUND_IVR_PREVIEW;
				case CONTENT_PLAYBACK_TEMP:
					return ResponseCodes.FILE_NOT_FOUND_CONTENT_FILE_NAME;
				case CONTENT_WEB_PREVIEW_TEMP:
					return ResponseCodes.FILE_NOT_FOUND_WEB_PREVIEW;
				default:
					return ResponseCodes.VALIDATION_GENERIC_FAIL;
			}
		}
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}
	
	public List<ResponseCodes> validateUploadFilesExist(Request request, List<UploadFile> uploadFiles) {
		List<ResponseCodes> result = new ArrayList<>();
		for(UploadFile uploadFile : uploadFiles) {
			ResponseCodes resp = validateUploadFileExists(request, uploadFile);
			result.add(resp);
			if(resp != ResponseCodes.GENERIC_SUCCESS) {
				return result;
			}
		}
		return result;
	}
	
	/**
	 * Validates unique album and artist name based on {@code uploadcontent.input.file.allow-same-name}
	 * @param request
	 * @return
	 * @throws SQLException
	 */
	public ResponseCodes validateInsertEntitiesSameName(Request request) throws SQLException {
		if(request instanceof UploadContentRequest) {
			UploadContentRequest req = (UploadContentRequest) request;
			log.info("req: {}, allowSameNameUploadArtist: {}, allowSameNameUploadAlbum: {}, allowSameNameUploadContent: {}",
					req, blockSameNameUploadArtist, blockSameNameUploadAlbum, blockSameNameUploadContent);
			
			if(req.getActionCodeEnum().getInternalDescription().contentEquals("Insert")) {
				if(blockSameNameUploadAlbum) {
					log.info("Record is Insert and uploadcontent.input.file.cp-diff.block-same-name-album is true");
					
					List<Album> albumList = apiService.albumMapper.getByName(req.getAlbumName());
					// Some contents have no album
					if(!albumList.isEmpty() && albumList.stream().noneMatch(a -> a.getContentProviderId().equals((int) req.getCpId()))) {
						log.error("Found same name album: {} different from request cpId: {}. Stopping insert...", 
								req.getAlbumName(), req.getCpId());
						return ResponseCodes.SAME_ALBUM_NAME_WITH_OTHER_CP;
					}
				}

				if(blockSameNameUploadArtist) {
					log.info("Record is Insert and uploadcontent.input.file.cp-diff.block-same-name-artist is true");
					for(String reqArtistName : req.getContentArtistNameList()){
						List<Artist> artistList = apiService.artistMapper.getByName(reqArtistName, null, null);
						if(!artistList.isEmpty() && artistList.stream().noneMatch(a -> a.getContentProvider().getId().equals(req.getCpId()))) {
							log.error("Found same name artist: {} different from request cpId: {}. Stopping insert...", 
									reqArtistName, req.getCpId());
							return ResponseCodes.SAME_ARTIST_NAME_WITH_OTHER_CP;
						}
					}
				}
				
				if(blockSameNameUploadContent) {
					log.info("Record is Insert and uploadcontent.input.file.cp-diff.block-same-name-content is true");
					
					Content content = apiService.contentMapper.getByName(req.getContentName());
					if(content != null && !content.getContentProvider().getId().equals(req.getCpId())) {
						log.error("Found same name content: {} different from request cpId: {}. Stopping insert...", 
								req.getContentName(), req.getCpId());
						return ResponseCodes.SAME_CONTENT_NAME_WITH_OTHER_CP;
					}
				}
			}
			return ResponseCodes.GENERIC_SUCCESS;
		}
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}
}
