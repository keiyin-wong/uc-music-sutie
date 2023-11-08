package com.unified.music.batch.task.uploadcontent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.core.ItemWriteListener;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.squareup.okhttp.Credentials;
import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.music.api_client.model.ApiResponseApiTempFileHolder;
import com.unified.music.api_client.model.ApiResponseBoolean;
import com.unified.music.api_client.model.ApiResponseLong;
import com.unified.music.batch.constants.ActionCode;
import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.interfaces.PreProcessable;
import com.unified.music.batch.interfaces.Validable;
import com.unified.music.batch.model.ExistedContentAttributes;
import com.unified.music.batch.repository.CustomMapper;
import com.unified.music.batch.services.DummyApiService;
import com.unified.music.batch.task.updateContent.UpdateContentProcessor;
import com.unified.music.batch.task.updateContent.UpdateContentResult;
import com.unified.music.batch.utils.CustomStringUtils;
import com.unified.music.batch.utils.FileOperationUtils;
import com.unified.music.batch.validator.FieldSetValidator;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Picture.PictureType;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentForDuplicateCheck;
import com.unified.music.entities.content.ContentPlayback;
import com.unified.music.entities.content.ContentPreview;
import com.unified.music.entities.content.ContentServicePackage;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.recordlabel.RecordLabel;

public class UploadContentProcessor implements ItemProcessor<UploadContentRequest, UploadContentResult>, 
ItemWriteListener<UploadContentRequest>,
PreProcessable<UploadContentRequest>, Validable<UploadContentRequest>{

	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Value("${uploadcontent.autoapprove.untrusted:false}")
	private boolean isInsertAutoApprove;
	
	@Value("${uploadcontent.input.file.lowercase.filename:true}")
	private boolean isfileNameLowercase;
	
	@Value("${uploadcontent.input.file.cp-diff.reuse-same-name-artist:false}")
	private boolean isReuseSameNameArtist;
	
	@Value("${uploadcontent.input.file.cp-diff.reuse-same-name-album:false}")
	private boolean isReuseSameNameAlbum;
	
	@Value("${uploadcontent.input.file.backup.uploaded:false}")
	private boolean isMoveUploadedToBackup;
	
	@Value("${uploadcontent.input.file.case-sensitive.fix:false}")
	private boolean fixByActualFile;
	
	@Value("${uploadcontent.input.file.format:*egacy.txt}")
	private String uploadContentInputFileFormat;
	
	@Value("${uploadcontent.autocreate.genre:true}")
	private boolean autoCreateGenre;
	
	@Value("${api.exception.retry.count}")
	private int retryAllowed;
	
	@Autowired
	private CustomMapper customMapper;
	
	private UpdateContentProcessor updateContentProcessor;
	
	private DummyApiService apiService;

	private FieldSetValidator validator;
	
	private boolean enableEncryption = false;
	
	private static final String LOGGING_NOSUCHFILE_CONST = "no such file: {}";
	private static final long EMPTY_ALBUM = -2L;
	
	private EnumMap<UploadFile, File> currentItemUploadedFiles = new EnumMap<>(UploadFile.class);
	private List<EnumMap<UploadFile, File>> batchUploadedFiles = new ArrayList<>();
	
	long retryCounter = 0;
	
	@Override
	public UploadContentRequest preProcess(UploadContentRequest req) throws SQLException {
		
		req.setCpName(FileOperationUtils.getParentDirectoryName(req.getOriginateFilePath()));
		ContentProvider cp = apiService.contentProviderMapper.getByName(req.getCpName());
		req.setCpId(cp != null ? cp.getId() : -1);
		
		// Override basic auth as createdBy etc only accepts that, disregarding parameters passed 
		if(apiService.getUsername().isEmpty() && !req.getCpName().isEmpty()) {
			ApiClient apiClient = apiService.getApiClient();
			apiClient.addDefaultHeader("Authorization", Credentials.basic(req.getCpName(), req.getCpName()));
			apiService.initApiServices(apiClient);
		} else {
			apiService.initApiServices(apiService.initApiClient());
		}
		
		req.setLanguageId(apiService.getRequestLanguageIdByRequest(req));
		setMultipleArtistsWithPipe(fixCommonBadRequest(req));
		log.info("Preprocessed item from file: {}", req);
		return req;
	}

	@Override
	public ResponseCodes validate(UploadContentRequest req) throws SQLException {
		log.debug("Validating item from file: {}", req);
		
		ResponseCodes responseCode = validator.validateNullAndEmpty(req);
		if(responseCode != ResponseCodes.GENERIC_SUCCESS) {
			return responseCode;
		}
		
		responseCode = validator.validateItemLengthAndType(req);
		if(responseCode != ResponseCodes.GENERIC_SUCCESS) {
			return responseCode;
		}
		
		if(!req.getMusicSuiteId().isEmpty()) {
			Content content = apiService.contentMapper.getById(Long.parseLong(req.getMusicSuiteId()));
			if(content != null) {
				log.info("Specified Music Suite ID is already existed in database!");
				return ResponseCodes.INVALID_MUSIC_SUITE_ID;
			}
		}
		
		
		List<UploadFile> listToValidate = new ArrayList<>();
		if(!req.getContentFileName().isEmpty()) {
			listToValidate.add(UploadFile.CONTENT_PLAYBACK_TEMP);
		}
		if(!req.getAlbumImageName().isEmpty()) {
			listToValidate.add(UploadFile.ALBUM_IMAGE);
		}
		if(!req.getArtistImageName().isEmpty()) {
			listToValidate.add(UploadFile.ARTIST_IMAGE);
		}
		if(!req.getPreviewFileName().isEmpty()) {
			listToValidate.add(UploadFile.CONTENT_WEB_PREVIEW_TEMP);
		}
		if(!req.getIvrFileName().isEmpty()) {
			listToValidate.add(UploadFile.CONTENT_IVR_PREVIEW_TEMP);
		}
		
		for(ResponseCodes resp : validator.validateUploadFilesExist(req, listToValidate)) {
			if(resp != ResponseCodes.GENERIC_SUCCESS) {
				return resp;
			}
		}
		
		responseCode = validator.validateInsertEntitiesSameName(req);
		if(responseCode != ResponseCodes.GENERIC_SUCCESS) {
			return responseCode;
		}
		
		return ResponseCodes.GENERIC_SUCCESS;
	}

	@Override
	public UploadContentResult process(UploadContentRequest req) throws SQLException, IOException {
		if(req == null || req.getActionCode().isEmpty() || req.getActionCode().startsWith("\"")) {
			return null;
		}
		
		MDC.put("itemId", !req.getMusicSuiteId().isEmpty() ? req.getMusicSuiteId() : req.getItemId());
		MDC.put("parentDirectory", FileOperationUtils.getParentDirectoryName(req.getOriginateFilePath()));
		
		log.info("Items parsed from file: {}", req);
		UploadContentResult result = new UploadContentResult(
				req.getActionCode(),
				!req.getMusicSuiteId().isEmpty() ? req.getMusicSuiteId() : req.getItemId(),
				ResponseCodes.INITIALIZE.getCode(),
				ResponseCodes.INITIALIZE.getCode());
		
		try {
			UploadContentRequest preProcessed = preProcess(req);
			
			ResponseCodes responseCode = validator.validate(preProcessed);
			
			if(responseCode != ResponseCodes.GENERIC_SUCCESS) {
				log.error("File input related error! Returning response: {}, code: {}", responseCode, responseCode.getCode());
				result.setResultCode(responseCode.getCode());
				return result;
			}
			
			ActionCode actionCode = ActionCode.valueOf(preProcessed.getActionCode());
			if(actionCode.getInternalDescription().contentEquals("Insert")) {
				log.info("\n----INSERT ACTION----");
				result = uploadContentAction(preProcessed);
			}
			else if(actionCode.getInternalDescription().contentEquals("Update")) {
				log.info("\n----UPDATE ACTION----");
				UpdateContentResult updateResult = updateContentProcessor.process(preProcessed);
				result.setActionCode(updateResult.getActionCode());
				result.setItemId(updateResult.getItemId());
				result.setResultCode(updateResult.getResultCode());
				result.setNewId(updateResult.getNewId());
			}
			else if(actionCode.getInternalDescription().contentEquals("Offshelf")) {
				log.info("\n----OFFSHELF ACTION----");
				result = offShelfAction(preProcessed);
			}
		}
		catch(ApiException e) {
			log.error("Hit ApiException: ", e);
			if(retryCounter < retryAllowed) {
				log.info("Retrying. {}", req);
				retryCounter++;
				process(req);
			}
			apiService.createErrorOutputFile(e.getMessage());
			log.info("Error file created. Skipping this item.");
			return null;
		}
		catch(Exception e) {
			log.error("Hit Exception: ", e);
			apiService.createErrorOutputFile(e.getMessage());
			log.info("Error file created. Skipping this item.");
			return null;
		}
		finally {
			MDC.clear();
			log.info("Processor result: {}", result);
		}
		// Store upload files for move files after write (write ends when finish reading a single input file)
		batchUploadedFiles.add(new EnumMap<>(currentItemUploadedFiles));
		// Reset uploadFiles for each item
		currentItemUploadedFiles.clear();
		return result;
	}
	
	@Override
	public void afterWrite(List<? extends UploadContentRequest> items) {
		if(isMoveUploadedToBackup) {
			log.info("Batch upload ended. Moving success insert files.");
			batchUploadedFiles.forEach(uploadFiles -> {
				uploadFiles.entrySet().forEach(uploadFileEntry -> {
					log.info("Uploaded: {}. Original file at: {}", uploadFileEntry.getKey(), uploadFileEntry.getValue().getAbsolutePath());
					moveFileToBackup(uploadFileEntry.getValue());
				});
			});
		}
	}

	private UploadContentResult offShelfAction(UploadContentRequest req) throws ApiException, SQLException {
		UploadContentResult offShelfResult = new UploadContentResult(
				req.getActionCode(),
				req.getMusicSuiteId(), //use CMT ID to ease verify workflow
				ResponseCodes.INITIALIZE.getCode(),
				ResponseCodes.INITIALIZE.getCode());
		Content content = apiService.contentMapper.getById(Long.parseLong(req.getMusicSuiteId()));
		if(content == null) {
			log.error("Music suite ID not found for take down");
			offShelfResult.setResultCode(ResponseCodes.INVALID_MUSIC_SUITE_ID.getCode());
			return offShelfResult;
		}
		int offshelfResponseCode = apiService.contentServicesApi
				.offShelf(req.getReferenceId(), Long.parseLong(req.getMusicSuiteId())).getCode();
		if(offshelfResponseCode == ResponseCodes.GENERIC_SUCCESS.getCode()) {
			log.info("Successfully offshelf for {}! Returning responseCode {}", req.getMusicSuiteId(), offshelfResponseCode);
		}
		else {
			log.info("Failed to offshelf for {}! Returning responseCode {}", req.getMusicSuiteId(), offshelfResponseCode);
		}
		offShelfResult.setResultCode(offshelfResponseCode);
		return offShelfResult;
	}

	public UploadContentResult uploadContentAction(UploadContentRequest req) throws SQLException, ApiException, IOException {
		UploadContentResult uploadContentResult = new UploadContentResult(
				req.getActionCode(),
				req.getItemId(),
				ResponseCodes.INITIALIZE.getCode(),
				ResponseCodes.INITIALIZE.getCode());
		
		ResponseCodes responseCode = validate(req);
		if(responseCode != ResponseCodes.GENERIC_SUCCESS) {
			log.error("File input related error! Returning response: {}, code: {}", responseCode, responseCode.getCode());
			uploadContentResult.setResultCode(responseCode.getCode());
			return uploadContentResult;
		}
		
		ExistedContentAttributes existed = optimizationCheckDB(req);
		if(existed.getContentId() != -1) {
			checkAndInsertAlbumImage(req, existed);
			checkAndInsertArtistImage(req, existed);
			log.info("Record already existed in database! Returning responseCode {}", ResponseCodes.ALREADY_EXISTED_IN_DB.getCode());
			uploadContentResult.setResultCode(ResponseCodes.ALREADY_EXISTED_IN_DB.getCode());
			return uploadContentResult;
		}
		
		// Starts inserting content (with relevant attributes, if any)
		uploadContentResult = insertBySequence(req, existed);
		
		if(uploadContentResult.getResultCode() == ResponseCodes.GENERIC_SUCCESS.getCode()) {
			log.info("Successfully inserted all attributes of record in database! Returning responseCode {}", uploadContentResult.getResultCode());
		}
		else {
			log.info("Failed to insert some attributes of record in database! Returning responseCode {}", uploadContentResult.getResultCode());
		}
		return uploadContentResult;
	}
	
	private ExistedContentAttributes optimizationCheckDB(UploadContentRequest req) throws SQLException {
		
		// -1 then accept, else is duplicate
		ExistedContentAttributes existed = new ExistedContentAttributes();
		Genre genreObjInDb = apiService.genreMapper.getByName(req.getGenreName());
		existed.setGenreId(genreObjInDb != null ? genreObjInDb.getId() : -1);
		existed.setGenreName(genreObjInDb != null ? req.getGenreName() : "");
		
		RecordLabel recordLabelObjInDb = apiService.recordLabelMapper.getByName(req.getRecordLabelName());
		existed.setRecordLabelId(recordLabelObjInDb != null ? recordLabelObjInDb.getId() : -1);
		existed.setRecordLabelName(recordLabelObjInDb != null ? req.getRecordLabelName() : "");

		checkDuplicateContentArtist(req, existed);
		if(req.getAlbumName().isEmpty()) {
			existed.setAlbumId(EMPTY_ALBUM);
			existed.setAlbumMainArtistId(EMPTY_ALBUM);
		} else {
			checkDuplicateAlbum(req, existed);
			checkDuplicateAlbumArtist(req, existed);
		}
		checkDuplicateContentWithCpId(req, existed);

		log.info("To insert: {}, -1 means DB not exists", existed);
		return existed;
	}
	
	private ExistedContentAttributes checkDuplicateContentArtist(UploadContentRequest req, ExistedContentAttributes existed) throws SQLException {
		
		List<Long> artistIdList = new ArrayList<>(); // found artist
		List<String> artistNotFoundList = new ArrayList<>();
		List<String> artistNotFoundOthersList = new ArrayList<>();
		log.info("isReuseSameNameArtist: {}", isReuseSameNameArtist);
		
		// TODO consider translation name separate
		if(req.getContentArtistNameList().size() > 1) {
			// multiple artist		
			
			for(int i = 0; i < req.getContentArtistNameList().size() && i < req.getContentArtistNameOthersList().size(); i++) {
				String artistName = req.getContentArtistNameList().get(i);
				String artistNameOthers = req.getContentArtistNameOthersList().get(i);
				
				Artist currentArtist = null;
				if(isReuseSameNameArtist) {
					List<Artist> currentArtistList = apiService.artistMapper.getByName(artistName, null, null);
					if(!currentArtistList.isEmpty() && currentArtistList.size() == 1) {
						currentArtist = currentArtistList.get(0);
					}
				} else {
					currentArtist = apiService.artistMapper.getByNameAndContentProviderId(artistName, req.getCpId());	
				}
				log.info("Found existing content artist: {}", currentArtist);
				if(currentArtist != null) {
					artistIdList.add(currentArtist.getId());
					existed.setContentArtistName(req.getContentArtistName());
					existed.setContentArtistNameOthers(req.getContentArtistNameOthers());
					existed.getContentArtistNameList().add(currentArtist.getName());
					for(Translation translation : currentArtist.getTranslationList()) {
						existed.getContentArtistNameOthersList().add(translation.getName());	
					}
				}
				else {
					// create artist
					artistNotFoundList.add(artistName);
					artistNotFoundOthersList.add(artistNameOthers);
				}
			}
		}
		else {
			// single artist
			
			Artist artistObjInDb = null;
			if(isReuseSameNameArtist) {
				List<Artist> currentArtistList = apiService.artistMapper.getByName(req.getContentArtistNameList().get(0), null, null);
				if(!currentArtistList.isEmpty() && currentArtistList.size() == 1) {
					artistObjInDb = currentArtistList.get(0);
				}
			} else {
				artistObjInDb = apiService.artistMapper.getByNameAndContentProviderId(req.getContentArtistNameList().get(0), req.getCpId());	
			}
			log.info("Found existing content artist: {}", artistObjInDb);
			
			if(artistObjInDb != null) {
				Long artistId = artistObjInDb.getId();
				artistIdList.add(artistId);
				existed.setContentArtistName(req.getContentArtistName());
				existed.setContentArtistNameOthers(req.getContentArtistNameOthers());
				existed.getContentArtistNameList().add(artistObjInDb.getName());
				for(Translation translation : artistObjInDb.getTranslationList()) {
					existed.getContentArtistNameOthersList().add(translation.getName());	
				}
			}
			else {
				artistNotFoundList.add(req.getContentArtistName());
				artistNotFoundOthersList.add(req.getContentArtistNameOthers());
			}
		}

		existed.setContentArtistNotFound(artistNotFoundList);
		existed.setContentArtistNotFoundOthers(artistNotFoundOthersList);
		existed.setContentArtistIdList(artistIdList);
		
		return existed;
	}
	
	private ExistedContentAttributes checkDuplicateAlbumArtist(UploadContentRequest req, ExistedContentAttributes existed) throws SQLException {
		
		Artist albumMainArtistInDb = null;
		if(isReuseSameNameArtist) {
			List<Artist> currentArtistList = apiService.artistMapper.getByName(req.getAlbumMainArtistName(), null, null);
			if(!currentArtistList.isEmpty() && currentArtistList.size() == 1) {
				albumMainArtistInDb = currentArtistList.get(0);
			}
		} else {
			albumMainArtistInDb = apiService.artistMapper.getByNameAndContentProviderId(req.getAlbumMainArtistName(),req.getCpId());	
		}
		log.info("Found existing album artist:: {}", albumMainArtistInDb);
		
		if(albumMainArtistInDb != null) {
			existed.setAlbumMainArtistId(albumMainArtistInDb.getId());
			existed.setAlbumMainArtistName(albumMainArtistInDb.getName());
		}
		return existed;
	}
	
	private ExistedContentAttributes checkDuplicateAlbum(UploadContentRequest req, ExistedContentAttributes existed) throws SQLException {
		List<Album> existedAlbumList = apiService.albumMapper.getByName(req.getAlbumName());
		if(!existedAlbumList.isEmpty() && existedAlbumList.size() == 1) {
			log.info("isReuseSameNameAlbum: {}", isReuseSameNameAlbum);
			
			if(isReuseSameNameAlbum) {
				existed.setAlbumId(existedAlbumList.get(0).getId());
				return existed;
			}
			existedAlbumList.stream()
				.filter(album -> album.getContentProviderId().equals((int)req.getCpId()))
				.findFirst()
				.ifPresent(album -> existed.setAlbumId(album.getId()));
		}
		else if(!existedAlbumList.isEmpty() && existedAlbumList.size() > 1) {
			
			List<Album> filtered = null;
			if(isReuseSameNameAlbum) {
				filtered = existedAlbumList;
			} else {
				filtered = existedAlbumList.stream()
						.filter(album -> album.getContentProviderId().equals((int)req.getCpId()))
						.collect(Collectors.toList());	
			}
			log.info("Found existing album: {}", filtered);
			
			for(Album existedAlbum : filtered) {
				List<Long> existedAlbumMainArtistIdList = new ArrayList<>();
				for(AlbumArtist existedAlbumArtist : existedAlbum.getAlbumArtistList()) {
					existedAlbumMainArtistIdList.add(existedAlbumArtist.getArtist().getId());
				}
				if(existed.getContentArtistIdList().size() == existedAlbumMainArtistIdList.size() && 
						existed.getContentArtistIdList().containsAll(existedAlbumMainArtistIdList)) {
					existed.setAlbumId(existedAlbum.getId());
					existed.setAlbumName(existedAlbum.getName());
				}
//				for(Artist existedAlbumArtist : existedAlbum.getArtistList()) { //null pointer
//					existedAlbumMainArtistIdList.add(existedAlbumArtist.getId());
//				}
				
			}
		}
		
		return existed;
	}

	private ExistedContentAttributes checkDuplicateContentWithCpId(UploadContentRequest req, ExistedContentAttributes existed) throws SQLException {
		long duplicateContentId = -1;
		ContentForDuplicateCheck contentForDuplicateCheck = 
				customMapper.getContentForDuplicateCheckByContentNameAndCpId(req.getContentName(), req.getCpId());
		if(contentForDuplicateCheck != null) {
			List<String> albumNameList = new ArrayList<>();
			if(contentForDuplicateCheck.getAlbumName() != null) {
				albumNameList = Arrays.asList(CustomStringUtils.splitStringByPipe(contentForDuplicateCheck.getAlbumName()
						.trim().toLowerCase()));
			}
			log.debug("albumNameList (lowercased): {}", albumNameList);
			
			List<String> artistNameList = new ArrayList<>();
			if(contentForDuplicateCheck.getArtistName() != null) {
				artistNameList = Arrays.asList(CustomStringUtils.splitStringByPipe(contentForDuplicateCheck.getArtistName()
						.trim().toLowerCase()));
			}
			log.debug("artistNameList (lowercased): {}", artistNameList);
			
			List<String> requestArtistList = Arrays.asList(CustomStringUtils.splitStringByPipe(req.getContentArtistName()
					.trim().toLowerCase()));
			log.debug("requestArtistList (lowercased): {}", requestArtistList);
			
			if(requestArtistList.size() == artistNameList.size() && artistNameList.containsAll(requestArtistList)) {
				if(req.getAlbumName().isEmpty() && albumNameList.isEmpty()) {
					log.info("No album but same artists, is duplicate content");
					duplicateContentId = contentForDuplicateCheck.getContentId();
				} else {
					if(albumNameList.contains(req.getAlbumName().trim().toLowerCase())) {
						log.info("Same album, same artists, is duplicate content");
						duplicateContentId = contentForDuplicateCheck.getContentId();
					}
				}
			}
			if(duplicateContentId == -1) {
				log.info("No identical album and artist, is unique content.");
			}
		}
		else {
			log.info("Confirm not duplicate content, check artist and album for existence");
		}
		existed.setContentId(duplicateContentId);
		existed.setContentName(req.getContentName());
		existed.setContentNameOthers(req.getContentNameOthers());
		return existed;
	}
	
	private void checkAndInsertAlbumImage(UploadContentRequest req, ExistedContentAttributes existed) 
			throws ApiException, SQLException, IOException {
		if(!req.getAlbumImageName().isEmpty()) {
			if(existed.getAlbumId() != -1 && !existed.getAlbumId().equals(EMPTY_ALBUM)) {
				List<Picture> checkAlbumPictureInDb = apiService.albumPictureMapper.getByAlbumId(existed.getAlbumId());
				if(checkAlbumPictureInDb.stream().noneMatch(p -> p.getPictureType().equals(PictureType.AVATAR))) {
					log.info("No album picture found in DB.");
					insertAlbumImage(req, existed.getAlbumId());
				}
				else {
					log.info("Album picture already exists in DB");
				}
			}
			else {
				log.warn("Cannot insert album picture since no existing album in db or newly inserted album");
			}
		}
		else {
			log.info("Album picture input is empty");
		}
	}
	
	public UploadContentResult insertBySequence(UploadContentRequest req, ExistedContentAttributes existed) 
			throws ApiException, SQLException, IOException {
		
		InsertedContent inserted = new InsertedContent();
		
		UploadContentResult insertResult = new UploadContentResult(
				req.getActionCode(),
				req.getItemId(),
				ResponseCodes.INITIALIZE.getCode(),
				ResponseCodes.INITIALIZE.getCode());
		
		if(existed.getGenreId() == -1) {
			if(!autoCreateGenre) {
				log.info("Auto create genre disabled. Rejecting upload.");
				insertResult.setResultCode(ResponseCodes.INVALID_GENRE_NAME.getCode());
				return insertResult;
			}
			inserted = insertGenre(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		if(existed.getRecordLabelId() == -1 && !req.getRecordLabelName().isEmpty()) {
			inserted = insertRecordLabel(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				rollbackInserted(req, inserted);
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		if(existed.getContentArtistNotFound() != null && !existed.getContentArtistNotFound().isEmpty()) {
			inserted = insertContentArtist(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				rollbackInserted(req, inserted);
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		if(existed.getAlbumMainArtistId() == -1) {
			inserted = insertAlbumArtist(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				rollbackInserted(req, inserted);
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		checkAndInsertArtistImage(req, existed);
		if(existed.getAlbumId() == -1) {
			inserted = insertAlbum(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				rollbackInserted(req, inserted);
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		checkAndInsertAlbumImage(req, existed);
		if(existed.getContentId() == -1) {
			inserted = insertContent(req, existed, inserted);
			if(inserted.getResponseCode() != ResponseCodes.INITIALIZE){
				rollbackInserted(req, inserted);
				insertResult.setResultCode(inserted.getResponseCode().getCode());
				return insertResult;
			}
		}
		if(inserted.getContentId() != -1) {
			insertContentServices(req, inserted);
			Optional<String> playbackTempId = checkAndInsertContentPlayback(req, inserted);
			if(!playbackTempId.isPresent()) {
				log.info("insert temp prompt playback failed");
				rollbackInserted(req, inserted);
				insertResult.setResultCode(ResponseCodes.FILE_NOT_FOUND_CONTENT_FILE_NAME.getCode());
				return insertResult;
			}
			Optional<String> previewWebTempId = checkAndInsertContentWebPreview(req, inserted);
			Optional<String> previewIvrTempId = checkAndInsertContentIvrPreview(req, inserted);
			int responseCode = updateContentWithSameFullParameters(req, existed, inserted,
					playbackTempId.get(), previewWebTempId, previewIvrTempId);
			if(responseCode != ResponseCodes.GENERIC_SUCCESS.getCode()) {
				log.info("update after insert temp prompts failed");
				rollbackInserted(req, inserted);
				insertResult.setResultCode(responseCode);
				return insertResult;
			}
			hideContentIfNotYetReleased(req, inserted);
			approveContentAndOffShelfIfLegacy(req, inserted);
		}
		log.info("Inserted: {}", inserted);
		insertResult.setResultCode(ResponseCodes.GENERIC_SUCCESS.getCode());
		insertResult.setNewId(inserted.getContentId());
		return insertResult;
	}

	private InsertedContent insertGenre(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted) 
			throws ApiException {
		ApiResponseLong apiResponse = null;
		Long genreInsertedId = null;
		
		log.info("\n----Inserting genre----: {}",req.getGenreName());
		apiResponse = apiService.genreServicesApi.insert(req.getReferenceId(), req.getGenreName(), null, null, null);
		genreInsertedId = apiResponse.getData();
		if(genreInsertedId != null) {
			log.info("Insert genre success. new id={}", genreInsertedId);
			inserted.setGenreId(genreInsertedId);
			existed.setGenreId(genreInsertedId);
			return inserted;
		}
		else {
			log.error("Insert genre failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
			inserted.setResponseCode(ResponseCodes.INSERT_GENRE_FAILED);
			return inserted;
		}
	}
	
	private InsertedContent insertRecordLabel(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted) 
			throws ApiException, SQLException {
		ApiResponseLong apiResponse = null;
		Long recordLabelInsertedId = null;
		log.info("\n----Inserting recordLabel----: {}",req.getRecordLabelName());
		apiResponse = apiService.recordLabelServicesApi
				.insert(req.getReferenceId(), req.getRecordLabelName(), null, null, null, null, (int) req.getCpId());
		recordLabelInsertedId = apiResponse.getData();
		if(recordLabelInsertedId == null) {
			log.error("Insert record label failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
			inserted.setResponseCode(ResponseCodes.INSERT_RECORDLABEL_FAILED);
			return inserted;
		}
		
		log.info("Insert record label success. new id={}", recordLabelInsertedId);
		inserted.setRecordLabelId(recordLabelInsertedId);
		existed.setRecordLabelId(recordLabelInsertedId);
		
		insertRecordLabelOthers(req, recordLabelInsertedId, inserted);
		
		return inserted;
	}
	
	private void insertRecordLabelOthers(UploadContentRequest req, Long recordLabelId, InsertedContent inserted) throws ApiException, SQLException {
		ApiResponseBoolean apiResponse = null;
		
		List<Long> copyTranslationLanguageIdList = new ArrayList<>();
		copyTranslationLanguageIdList.addAll(apiService.translationLanguageIdList);
		copyTranslationLanguageIdList.add(apiService.languageMap.getOrDefault("english", 14L));
		
		for(Long langId : copyTranslationLanguageIdList) {
			if(req.getRecordLabelNameOthers().isEmpty() || langId.equals(apiService.languageMap.getOrDefault("english", 14L))) {
				// Inserts new value with English name if not given translation
				apiResponse = apiService.recordLabelServicesApi.insertTranslation(req.getReferenceId(),
						recordLabelId, req.getRecordLabelName(), langId, null);	
			} else {
				apiResponse = apiService.recordLabelServicesApi.insertTranslation(req.getReferenceId(),
						recordLabelId, req.getRecordLabelNameOthers(), langId, null);	
			}
			if(apiResponse.getCode() != 0) {
				log.error("Insert record label translation failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
				inserted.setResponseCode(ResponseCodes.INSERT_RECORDLABEL_FAILED);
				return;
			}
		}
		log.info("Insert record label translation success. ");
	}
	
	private InsertedContent insertContentArtist(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted)
			throws ApiException{
		
		ApiResponseLong apiResponse = null;
		Long artistInsertedId = null;
		
		log.info("\n----Inserting content artist----: {}", req.getContentArtistName());
		
		for (int i = 0; i < existed.getContentArtistNotFound().size(); i ++) {
			apiResponse = apiService.artistServicesApi
					.insert(req.getReferenceId(), 
							existed.getContentArtistNotFound().get(i),
							null,
							null,
							existed.getGenreId() != -1 ? "" + existed.getGenreId() : "" +inserted.getGenreId(),
							null,
							getTranslationNamesAsInput(existed.getContentArtistNotFoundOthers().get(i), existed.getContentArtistNotFound().get(i)),
							null,
							null,
							null,
							null,
							req.getCpId(),
							null);
			
			artistInsertedId = apiResponse.getData();
			if(artistInsertedId != null) {
				log.info("Insert content artist success. new id={}", artistInsertedId);
				inserted.getContentArtistIdList().add(artistInsertedId);
				existed.getContentArtistIdList().add(artistInsertedId);
			}
			else {
				log.error("Insert content artist failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
				inserted.setResponseCode(ResponseCodes.INSERT_ARTIST_FAILED);
				return inserted;
			}
		}
		return inserted;
	}
	
	private InsertedContent insertAlbumArtist(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted) 
			throws ApiException, SQLException{

		if(existed.getAlbumMainArtistId().equals(EMPTY_ALBUM)) {
			return inserted;
		}
		
		ApiResponseLong apiResponse = null;
		Long artistInsertedId = null;
		
		if(req.getContentArtistNameList().contains(req.getAlbumMainArtistName())) {
			for(Long insertedContentArtistId : inserted.getContentArtistIdList()) {
				Artist contentArtistInsertedSame = this.apiService.artistMapper.getById(insertedContentArtistId.longValue());
				if (contentArtistInsertedSame != null && contentArtistInsertedSame.getName().contentEquals(req.getAlbumMainArtistName())) {
					inserted.setAlbumMainArtistId(contentArtistInsertedSame.getId());
					existed.setAlbumMainArtistId(contentArtistInsertedSame.getId());
					return inserted;
		        }
			}
		}
		
		log.info("\n----Inserting album artist----: {}", req.getAlbumMainArtistName());
		apiResponse = apiService.artistServicesApi
				.insert(req.getReferenceId(), 
						req.getAlbumMainArtistName(),
						null,
						null, 
						existed.getGenreId() != -1 ? "" + existed.getGenreId() : "" +inserted.getGenreId(),
						null,
						getTranslationNamesAsInput(req.getAlbumMainArtistNameOthers(), req.getAlbumMainArtistName()),
						null,
						null,
						null,
						null,
						req.getCpId(),
						null);
		
		artistInsertedId = apiResponse.getData();
		if(artistInsertedId != null) {
			log.info("Insert album artist success. new id={}", artistInsertedId);
			inserted.setAlbumMainArtistId(artistInsertedId);
			existed.setAlbumMainArtistId(artistInsertedId);
		}
		else {
			log.error("Insert album artist failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
			inserted.setResponseCode(ResponseCodes.INSERT_ARTIST_FAILED);
			return inserted;
		}
		
		return inserted;
	}
	
	private InsertedContent insertAlbum(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted)
			throws ApiException, SQLException, IOException{
		
		if(existed.getAlbumId().equals(EMPTY_ALBUM)) {
			return inserted;
		}
		
		ApiResponseLong apiResponse = null;
		Long albumInsertedId = null;
		Integer yearReleased = req.getReleaseDate().isEmpty() ? 
				null : Integer.parseInt(req.getReleaseDate().substring(req.getReleaseDate().length() - 4));

		
		log.info("\n----Inserting album----: {}", req.getAlbumName());
		apiResponse = apiService.albumServicesApi
				.insert(req.getReferenceId(),
						req.getAlbumName(),
						null,
						req.getUpcCode().isEmpty() ? null : req.getUpcCode(),
						null,
						yearReleased, 
						existed.getRecordLabelId() != -1 ? existed.getRecordLabelId() :
							!req.getRecordLabelName().isEmpty() ? inserted.getRecordLabelId() : null,
						existed.getGenreId() != -1 ? "" + existed.getGenreId() : "" + inserted.getGenreId(),
						null,
						existed.getAlbumMainArtistId() != -1 ? 
								""+ existed.getAlbumMainArtistId() : ""+ inserted.getAlbumMainArtistId(),
						getTranslationNamesAsInput(req.getAlbumNameOthers(), req.getAlbumName()),
						null,
						null,
						null,
						(int) req.getCpId());
		albumInsertedId = apiResponse.getData();
		if(albumInsertedId != null) {
			log.info("Insert album success. new id={}", albumInsertedId);
			inserted.setAlbumId(albumInsertedId);
			existed.setAlbumId(albumInsertedId);
			
			if(!req.getAlbumImageName().isEmpty() && (req.getAlbumName() != null || existed.getAlbumId() != -1)) {
//					validate album image
				List<Picture> checkAlbumPictureInDb = apiService.albumPictureMapper.getByAlbumId(albumInsertedId);
				if(checkAlbumPictureInDb.stream().noneMatch(p -> p.getPictureType().equals(PictureType.AVATAR))) {
					log.info("No album picture found in DB. Checking input field for image...");
					if(!req.getAlbumImageName().isEmpty()) {
						insertAlbumImage(req, albumInsertedId);	
					}
					else {
						log.info("Album picture is empty");
					}
				}
			}
			
			return inserted;
		}
		else {
			log.error("Insert album failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
			inserted.setResponseCode(ResponseCodes.INSERT_ALBUM_FAILED);
			return inserted;
		}
	}
	
	private InsertedContent insertContent(UploadContentRequest req, ExistedContentAttributes existed, InsertedContent inserted) 
			throws ApiException{
		ApiResponseLong apiResponse = null;
		Long contentInsertedId = null;
		
		log.info("\n----Inserting content----: {}", req.getContentName());
		apiResponse = apiService.contentServicesApi
				.insert(req.getReferenceId(),
						!req.getMusicSuiteId().isEmpty() ? Long.parseLong(req.getMusicSuiteId()) : null,
						req.getContentName(),
						req.getItemId() + '|',
						null,
						req.getLanguageId(),
						null,
						req.getCpId(),
						CustomStringUtils.handleDateStringContentReleaseDateInputToStringForParameter(req.getReleaseDate()),
						null,
						existed.getAlbumId() != -1 && !existed.getAlbumId().equals(EMPTY_ALBUM) ? "" + existed.getAlbumId() : null,
						req.getIsrcCode(),
						existed.getGenreId() != -1 ? "" + existed.getGenreId() : "" + inserted.getGenreId(),
						null,
						!existed.getContentArtistIdList().isEmpty() ?
								StringUtils.join(existed.getContentArtistIdList(), ",") : StringUtils.join(inserted.getContentArtistIdList(), ","),
						getTranslationNamesAsInput(req.getContentNameOthers(), req.getContentName()),
						""+ apiService.channelId,
						null,
						null,
						null,
						existed.getRecordLabelId() != -1 ? existed.getRecordLabelId() : 
							!req.getRecordLabelName().isEmpty() ? inserted.getRecordLabelId() : null,
						null,
						null,
						null,
						0,
						null,
						null);
		contentInsertedId = apiResponse.getData();
		if(contentInsertedId != null) {
			log.info("Insert content success. new id={}", contentInsertedId);
			inserted.setContentId(contentInsertedId);
			existed.setContentId(contentInsertedId);
			return inserted;
		}
		else {
			log.error("Insert content failed. API response code: {}, API message: {}",apiResponse.getCode(), apiResponse.getMessage());
			inserted.setResponseCode(ResponseCodes.INSERT_CONTENT_FAILED);
			return inserted;
		}
	}
	
	private Optional<String> checkAndInsertContentPlayback(UploadContentRequest req, InsertedContent inserted) 
			throws ApiException, SQLException, IOException {
		if(!req.getContentFileName().isEmpty()) {
			ContentPlayback checkContentPlaybackInDb = apiService.contentPlaybackMapper.getByContentId(inserted.getContentId());
			if(checkContentPlaybackInDb == null) {
				log.info("No content playback found in DB.");
				log.info("\n----Inserting content playback----");
				return insertTempContentPlaybackBeforeUpdate(req, inserted.getContentId());
			}
			else {
				log.info("Content playback already exists in DB");
			}
		}
		else {
			log.info("Content playback input is empty");
		}
		return Optional.empty();
	}
	
	private Optional<String> checkAndInsertContentWebPreview(UploadContentRequest req, InsertedContent inserted) 
			throws ApiException, SQLException, IOException {
		if(!req.getPreviewFileName().isEmpty()) {
			ContentPreview webContentPreviewInDb = apiService.contentPreviewMapper.getByContentIdAndChannelId(inserted.getContentId(), (long)apiService.subWebChannelId);
			if(webContentPreviewInDb == null) {
				log.info("No web content preview found in DB.");
				log.info("\n----Inserting web content preview----");
				return insertTempContentWebPreviewBeforeUpdate(req, inserted.getContentId());
			}
			else {
				log.info("Content web preview already exists in DB");
			}
		}
		else {
			log.info("Content web preview input is empty");
		}
		return Optional.empty();
	}
	
	private Optional<String> checkAndInsertContentIvrPreview(UploadContentRequest req, InsertedContent inserted) 
			throws ApiException, SQLException, IOException {
		if(!req.getIvrFileName().isEmpty()) {
			ContentPreview ivrContentPreviewInDb = apiService.contentPreviewMapper.getByContentIdAndChannelId(inserted.getContentId(), (long)apiService.ivrChannelId);
			if(ivrContentPreviewInDb == null) {
				log.info("No ivr content preview found in DB.");
				log.info("\n----Inserting ivr content preview----");
				return insertTempContentIvrPreviewBeforeUpdate(req, inserted.getContentId());
			}
			else {
				log.info("Content ivr preview already exists in DB");
			}
		}
		else {
			log.info("Content ivr preview input is empty");
		}
		return Optional.empty();
	}
	
	private int updateContentWithSameFullParameters(UploadContentRequest req, ExistedContentAttributes existed,
			InsertedContent inserted, String playbackTempId, Optional<String> previewWebTempId, 
			Optional<String> previewIvrTempId) throws ApiException, SQLException{
		
		// Checked at fieldSetValidator
		Optional<ContentServicePackage> contentServicePackage = apiService.getContentServicesPackageById(req);
		
		String comma = ",";
		StringBuilder previewTempIds = new StringBuilder();
		StringBuilder channelIds = new StringBuilder();
		if(previewWebTempId.isPresent()) { 
			previewTempIds.append(previewWebTempId.get()).append(comma);
			channelIds.append(apiService.subWebChannelId).append(comma);
		}
		if(previewIvrTempId.isPresent()) {
			previewTempIds.append(previewIvrTempId.get()).append(comma);
			channelIds.append(apiService.ivrChannelId).append(comma);
		}
		if(previewTempIds.toString().endsWith(",")) {
			previewTempIds = new StringBuilder(previewTempIds.substring(0, previewTempIds.length() - 1));
			channelIds = new StringBuilder(channelIds.substring(0, channelIds.length() - 1));
		} else {
			previewTempIds = null;
			channelIds = new StringBuilder("" + apiService.subWebChannelId);
		}
		
		log.info("\n----Updating after insert temp prompt----: {}", req.getContentName());
		
		ApiResponseBoolean apiResponse = apiService.contentServicesApi.update(req.getReferenceId(),
				inserted.getContentId(),
				null,
				req.getContentName(),
				req.getItemId() + '|',
				null,
				req.getLanguageId(),
				null,
				req.getCpId(),
				CustomStringUtils.handleDateStringContentReleaseDateInputToStringForParameter(req.getReleaseDate()),
				null,
				existed.getAlbumId() != -1 && !existed.getAlbumId().equals(EMPTY_ALBUM) ? "" + existed.getAlbumId() : null,
				req.getIsrcCode(),
				existed.getGenreId() != -1 ? "" + existed.getGenreId() : "" + inserted.getGenreId(),
				null,
				!existed.getContentArtistIdList().isEmpty() ?
						StringUtils.join(existed.getContentArtistIdList(), ",") : StringUtils.join(inserted.getContentArtistIdList(), ","),
				getTranslationNamesAsInput(req.getContentNameOthers(), req.getContentName()),
				channelIds.toString(),
				null,
				playbackTempId,
				previewTempIds == null ? null : previewTempIds.toString(),
				existed.getRecordLabelId() != -1 ? existed.getRecordLabelId() : 
					!req.getRecordLabelName().isEmpty() ? inserted.getRecordLabelId() : null,
				null,
				null,
				null,
				0,
				null,
				0,
				true,
				apiService.serviceCode,
				true,
				true,
				null,
				null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getDownloadPrice().getId() : null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getRenewalPrice().getId() : null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getDownloadDuration().intValue() : null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getRenewalDuration().intValue() : null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getDownloadDayLifeCycleUnit() : null,
				contentServicePackage.isPresent() ? contentServicePackage.get().getRenewalDayLifeCycleUnit() : null);
		
		if(apiResponse.isData() != null) {
			log.info("Updated content related values on content id: {}", inserted.getContentId());
			return ResponseCodes.GENERIC_SUCCESS.getCode();
		}
		else {
			log.error("updateContentWithSameFullParameters failed. API response code: {}, API message: {}",
					apiResponse.getCode(), apiResponse.getMessage());
			return apiResponse.getCode();
		}
	}

	private void approveContentAndOffShelfIfLegacy(UploadContentRequest req, InsertedContent inserted) 
			throws ApiException, SQLException {
		
		ContentProvider cp = apiService.contentProviderMapper.getById(req.getCpId());
		int result = -1;
		
		if(isInsertAutoApprove || BooleanUtils.toBoolean(cp.getIsTrustedCp())) {
			log.info("\n----Approving content----");
			result = apiService.contentServicesApi.approve(req.getReferenceId(), inserted.getContentId(), 
					!req.getCpName().isEmpty() ? req.getCpName() : apiService.getUsername(), null).getCode();
			log.info("Approve result code: {}", result);
		}
		
		// Display = 0 for legacy contents
		log.info("File format: {}", uploadContentInputFileFormat);
		if(uploadContentInputFileFormat.endsWith("egacy.txt") && result == 0) {
			log.info("This content is legacy content. Offshelf.");
			apiService.contentServicesApi.offShelf(req.getReferenceId(), inserted.getContentId());	
		}

		log.info("\n----END----");
	}
	
	private void hideContentIfNotYetReleased(UploadContentRequest req, InsertedContent inserted) throws ApiException {
		ApiResponseBoolean apiResponse = null;
		Integer success = null;
		
		if(CustomStringUtils.handleDateStringInputToDate(req.getReleaseDate()).after(new Date())) {
			
			// Specify other values other than content table, else will delete linkage with other tables and not replace
			apiResponse = apiService.contentServicesApi.offShelf(req.getReferenceId(), inserted.getContentId());
			success = apiResponse.getCode();
			
			if(success == 0) {
				log.info("Hide content success for id: {}", inserted.getContentId());
			}
			else {
				log.error("Hide content failed for id: {}. API response code: {}, API message: {}", inserted.getContentId(), 
						apiResponse.getCode(), apiResponse.getMessage());
			}
		}
		
	}
	
	private void checkAndInsertArtistImage(UploadContentRequest req, ExistedContentAttributes existed) 
			throws ApiException, SQLException, IOException {

		if(!req.getArtistImageName().isEmpty()) {
			for(Long contentArtistId : existed.getContentArtistIdList()) {
				checkAndInsertArtistImageActual(req, contentArtistId);
			}
//			No insert album main artist image
//			if(existed.getAlbumMainArtistId() != -1) {
//				checkAndInsertArtistImageActual(req, existed.getAlbumMainArtistId());
//			}
		}
		else {
			log.info("Artist picture input is empty");
		}
		
	}

	private void checkAndInsertArtistImageActual(UploadContentRequest req, Long contentArtistId)
			throws SQLException, ApiException, IOException {
		List<Picture> checkArtistPictureInDb = apiService.artistPictureMapper.getByArtistId(contentArtistId);
		if(checkArtistPictureInDb.stream().noneMatch(p -> p.getPictureType().equals(PictureType.AVATAR))) {
			log.info("No artist picture found in DB. Checking input field for image...");
			if(!req.getArtistImageName().isEmpty()) {
				log.info("\n----Inserting artist picture----");
				insertArtistImage(req, contentArtistId);	
			}
			else {
				log.info("Artist picture is empty");
			}
		}
	}

	private int insertContentServices(UploadContentRequest req, InsertedContent inserted) throws ApiException, SQLException {
		int contentServiceResponseCode = -1;
		Optional<ContentServicePackage> contentServicePackage = apiService.getContentServicesPackageById(req);
		if(contentServicePackage.isPresent()) {
			Long downloadPriceId = contentServicePackage.get().getDownloadPrice().getId();
			Long renewalPriceId = contentServicePackage.get().getRenewalPrice().getId();
			Integer downloadDuration = contentServicePackage.get().getDownloadDuration().intValue();
			Integer renewalDuration = contentServicePackage.get().getRenewalDuration().intValue();
			String downloadLifeCycleUnit = contentServicePackage.get().getDownloadDayLifeCycleUnit();
			String renewalDayLifeCycleUnit = contentServicePackage.get().getRenewalDayLifeCycleUnit();
			
			log.info("\n----Inserting content services----");
			contentServiceResponseCode = apiService.contentServicesApi
					.insertService(req.getReferenceId(), inserted.getContentId(), apiService.serviceCode , null,
							null, null, null, downloadPriceId, renewalPriceId, downloadDuration, renewalDuration,
							downloadLifeCycleUnit, renewalDayLifeCycleUnit, 0).getCode();
			log.info("contentServiceResponseCode: {}", contentServiceResponseCode);
		}
		else {
			log.info("No content services found");
		}
		return contentServiceResponseCode;
	}
	
	public Optional<String> insertTempContentWebPreviewBeforeUpdate(UploadContentRequest req, Long contentInsertedId) throws ApiException, IOException{
		File file = FileOperationUtils.getContentWebPreviewDirectoryPath(req).toPath().resolve(req.getPreviewFileName()).toFile();
		if(file.exists()) {
			if(file.getName().contentEquals(req.getPreviewFileName())) {
				ApiResponseApiTempFileHolder response = apiService.contentServicesApi.insertTempPromptByChannelId(req.getReferenceId(), (long) apiService.subWebChannelId, contentInsertedId, file);
				if(response.getData() != null) {
					log.info("Insert temp prompt web preview success for: {} ", file.getAbsolutePath());
					currentItemUploadedFiles.put(UploadFile.CONTENT_WEB_PREVIEW_TEMP, file);
					return Optional.of(response.getData().getTempFileId());
				}
				else {
					log.info("Insert temp prompt web preview failed for: {}, message: {} ", file.getAbsolutePath(), response.getMessage());
				}
			}
		}
		else {
			log.error(LOGGING_NOSUCHFILE_CONST, file.getAbsolutePath());
		}
		return Optional.empty();
	}
	
	public Optional<String> insertTempContentIvrPreviewBeforeUpdate(UploadContentRequest req, Long contentInsertedId) throws ApiException, IOException{
		
		File file = FileOperationUtils.getContentIvrPreviewDirectoryPath(req).toPath().resolve(req.getIvrFileName()).toFile();
		if(file.exists()) {
			if(file.getName().contentEquals(req.getIvrFileName())) {
				ApiResponseApiTempFileHolder response = apiService.contentServicesApi.insertTempPromptByChannelId(req.getReferenceId(), (long) apiService.ivrChannelId, contentInsertedId, file);
				if(response.getData() != null) {
					log.info("Insert temp prompt ivr preview success for: {} ", file.getAbsolutePath());
					currentItemUploadedFiles.put(UploadFile.CONTENT_IVR_PREVIEW_TEMP, file);
					return Optional.of(response.getData().getTempFileId());
				}
				else {
					log.info("Insert temp prompt ivr preview failed for: {}, message: {} ", file.getAbsolutePath(), response.getMessage());
				}
			}
		}
		else {
			log.error(LOGGING_NOSUCHFILE_CONST, file.getAbsolutePath());
		}
		return Optional.empty();
	}
	
	public Optional<String> insertTempContentPlaybackBeforeUpdate(UploadContentRequest req,
			Long contentInsertedId) throws ApiException, IOException {
		
		File file = FileOperationUtils.getContentPlaybackDirectoryPath(req).toPath().resolve(req.getContentFileName()).toFile();
		if(file.exists()) {
			if(file.getName().contentEquals(req.getContentFileName())) {
				ApiResponseApiTempFileHolder response = apiService.contentServicesApi.insertTempPromptByPlaybackId(req.getReferenceId(), contentInsertedId, file);
				if(response.getData() != null) {
					log.info("Insert temp prompt playback success for: {} ", file.getAbsolutePath());
					currentItemUploadedFiles.put(UploadFile.CONTENT_PLAYBACK_TEMP, file);
					return Optional.of(response.getData().getTempFileId());
				}
				else {
					log.info("Insert temp prompt playback failed for: {}, message: {} ", file.getAbsolutePath(), response.getMessage());					
				}
			}
		}
		else {
			log.error(LOGGING_NOSUCHFILE_CONST, file.getAbsolutePath());
		}
		return Optional.empty();
	}
	
	public int insertAlbumImage(UploadContentRequest req, Long albumInsertedId) throws ApiException, IOException {
		
		log.info("\n----Inserting album picture----");
		
		int responseCode = -1;
		
		File file = FileOperationUtils.getArtistOrAlbumDirectoryPath(req).toPath().resolve(req.getAlbumImageName()).toFile();
		if(file.exists()) {
			if(file.getName().contentEquals(req.getAlbumImageName())) {
				responseCode= apiService.albumServicesApi.insertPicture(req.getReferenceId(), albumInsertedId, PictureType.AVATAR.toString(), file, true).getCode();
				currentItemUploadedFiles.put(UploadFile.ALBUM_IMAGE, file);
				log.info("albumPictureResponseCode: {} for {}", responseCode, file.getAbsolutePath());
			}
		}
		else {
			log.warn(LOGGING_NOSUCHFILE_CONST, file.getAbsolutePath());
		}
		return responseCode;
		
	}

	public int insertArtistImage(UploadContentRequest req, Long artistInsertedId) throws ApiException, IOException {
		
		log.info("\n----Inserting artist picture----");
		
		int responseCode = -1;
		
		File file = FileOperationUtils.getArtistOrAlbumDirectoryPath(req).toPath().resolve(req.getArtistImageName()).toFile();
		if(file.exists()) {
			if(file.getName().contentEquals(req.getArtistImageName())) {
				responseCode = apiService.artistServicesApi.insertPicture(req.getReferenceId(), artistInsertedId, PictureType.AVATAR.toString(), file, true).getCode();
				currentItemUploadedFiles.put(UploadFile.ARTIST_IMAGE, file);
				log.info("artistPictureResponseCode: {} for {}", responseCode, file.getAbsolutePath());
			}
		}
		else {
			log.warn(LOGGING_NOSUCHFILE_CONST, file.getAbsolutePath());
		}
		return responseCode;
	}
	
	private void rollbackInserted(UploadContentRequest req, InsertedContent inserted) throws ApiException {
		log.info("\n----Deleting previous inserted if any----: {}", inserted);
		int responseCode = -1;
		if(inserted.getGenreId() != -1) {
			responseCode = apiService.genreServicesApi.deleteById(req.getReferenceId(), inserted.getGenreId()).getCode();
			log.info("delete genre id: {}, response code: {}", inserted.getGenreId(), responseCode);
		}
		if(inserted.getRecordLabelId() != -1) {
			responseCode = apiService.recordLabelServicesApi.deleteById(req.getReferenceId(), inserted.getRecordLabelId()).getCode();
			log.info("delete recordLabel id: {}, response code: {}", inserted.getRecordLabelId(), responseCode);
		}
		if(!inserted.getContentArtistIdList().isEmpty()) {
			for(Long artistId : inserted.getContentArtistIdList()) {
				responseCode = apiService.artistServicesApi.deleteById(req.getReferenceId(), artistId).getCode();
				log.info("delete content artist id: {}, response code: {}", artistId, responseCode);
			}
		}
		if(inserted.getAlbumMainArtistId() != -1) {
			responseCode = apiService.artistServicesApi.deleteById(req.getReferenceId(), inserted.getAlbumMainArtistId()).getCode();
			log.info("delete album artist id: {}, response code: {}", inserted.getAlbumMainArtistId(), responseCode);
		}
		if(inserted.getAlbumId() != -1) {
			responseCode = apiService.albumServicesApi.deleteById(req.getReferenceId(), inserted.getAlbumId()).getCode();
			log.info("delete album id: {}, response code: {}", inserted.getAlbumId(), responseCode);
		}
	}
	
	private String getTranslationNamesAsInput(String translationName, String englishName) {
		StringBuilder translationNames = new StringBuilder();
		for(Long langId : apiService.translationLanguageIdList) {
			translationNames.append(langId).append(":").append(CustomStringUtils.wrapWithDoubleQuotes(translationName)).append(",");
		}
		translationNames.append(apiService.languageMap.getOrDefault("english", 14L)).append(":").append(englishName);
		return translationNames.toString();
	}
	
	/**
	 * Creates backup target parent directories if not exists, and move file to target directory.  
	 * @param originalFile
	 */
	private void moveFileToBackup(File originalFile) {
		File outputFile = Paths.get(apiService.backupDir).toAbsolutePath()
				.resolve(originalFile.getParentFile().getName())
				.resolve(originalFile.getName()).toFile();
		
		if(apiService.createCpNameFolder) {
			outputFile = Paths.get(apiService.backupDir).toAbsolutePath()
					.resolve(originalFile.getParentFile().getParentFile().getName())
					.resolve(originalFile.getParentFile().getName())
					.resolve(originalFile.getName()).toFile();	
		}
		
		if(outputFile.getParentFile().mkdirs()) {
			log.info("Created directory and its parent directories: {}", outputFile.getParentFile().getAbsolutePath());
		}
		
		if(originalFile.exists()) {
			try {
				if(outputFile.exists()) {
					// Rename outputFile to append time stamp before file extension if same name
					int index = outputFile.getName().lastIndexOf(".");
					outputFile = outputFile.toPath().resolveSibling(
							outputFile.getName().substring(0, index)+
							"_"+new Date().getTime()+
							outputFile.getName().substring(index)).toFile();
				}
				log.info("Moving original file: {} to target: {}", originalFile.getAbsolutePath(), outputFile.getAbsolutePath());
				Files.copy(originalFile.toPath(), outputFile.toPath(), StandardCopyOption.COPY_ATTRIBUTES);
				Files.deleteIfExists(originalFile.toPath());
			} catch (IOException e) {
				apiService.createErrorOutputFile(e.getMessage());
				throw new IllegalArgumentException("Move file failed", e);
			}
		}
	}
	
	// PreProcess methods
	private UploadContentRequest setMultipleArtistsWithPipe(UploadContentRequest trimmedAndFixed) {
		List<String> artistNameList = Arrays.asList(CustomStringUtils.splitStringByPipe(trimmedAndFixed.getContentArtistName()));
		List<String> artistNameOthersList = Arrays.asList(CustomStringUtils.splitStringByPipe(trimmedAndFixed.getContentArtistNameOthers()));
		
		if(!Arrays.asList("").containsAll(artistNameList)) {
			for(String artistName : artistNameList) {
				log.info("Request artist name: {}", artistName);
				trimmedAndFixed.getContentArtistNameList().add(artistName);
			}
			if(!Arrays.asList("").containsAll(artistNameOthersList)) {
				for(String artistNameOthers : artistNameOthersList) {
					log.info("Request artist translation name: {}", artistNameOthers);
					trimmedAndFixed.getContentArtistNameOthersList().add(artistNameOthers);
				}
			}
		}
		else if(!Arrays.asList("").containsAll(artistNameOthersList)) {
			log.info("One request artist translation name only: {}", artistNameOthersList.get(0));
			trimmedAndFixed.getContentArtistNameOthersList().add(artistNameOthersList.get(0));
		}
		else {
			log.info("No request artist name found");
		}
		
		return trimmedAndFixed;
	}
	
	private UploadContentRequest fixCommonBadRequest(UploadContentRequest req) {
		
		// ISRC code should be [A-Z]{2,}[0-9]+$ 
		// Removes all non word characters, as we expect a lot of dashes
		String fixedIsrcCode = req.getIsrcCode();
		if(fixedIsrcCode.isEmpty()) {
			fixedIsrcCode = "NA";
		}
		if(!CustomStringUtils.isISRC(fixedIsrcCode)) {
			log.info("Processing original ISRC code: {}", fixedIsrcCode);
			fixedIsrcCode = CustomStringUtils.removeIsrcSpecialCharacters(fixedIsrcCode);
			log.info("Removed all non word in ISRC code: {}", fixedIsrcCode);
		}
		req.setIsrcCode(fixedIsrcCode);
		
		// UPC code should be all numbers. 
		// Can tolerate 1 instance of non number only, if more than 1 means badly formatted
		String fixedUpcCode = req.getUpcCode();
		if(!fixedUpcCode.isEmpty() && !CustomStringUtils.isUPC(fixedUpcCode)) {
			log.info("Processing original UPC code: {}", fixedUpcCode);
			fixedUpcCode = fixedUpcCode.replaceFirst("[^0-9]", "");
			log.info("Removed 1 character in UPC code: {}", fixedUpcCode);
		}
		req.setUpcCode(fixedUpcCode);
		
		// File names: artistImageName, albumImageName, contentPreviewName, contentPlaybackName needs to be transferred to lower case
		if(isfileNameLowercase) {
			req.setAlbumImageName(req.getAlbumImageName().toLowerCase());
			req.setArtistImageName(req.getArtistImageName().toLowerCase());
			req.setContentFileName(req.getContentFileName().toLowerCase());
			req.setPreviewFileName(req.getPreviewFileName().toLowerCase());
			req.setIvrFileName(req.getIvrFileName().toLowerCase());
		}
		
		// Performance might suffer, but useful for real time use cases
		if(fixByActualFile) {
			log.info("uploadcontent.input.file.case-sensitive.fix is true, attempting to match case insensitive input to case sensitive actual file");
			req.setAlbumImageName(FileOperationUtils.getActualFileName(FileOperationUtils.getArtistOrAlbumDirectoryPath(req).toPath(), req.getAlbumImageName()).orElse(req.getAlbumImageName()));
			req.setArtistImageName(FileOperationUtils.getActualFileName(FileOperationUtils.getArtistOrAlbumDirectoryPath(req).toPath(), req.getArtistImageName()).orElse(req.getArtistImageName()));
			req.setContentFileName(FileOperationUtils.getActualFileName(FileOperationUtils.getContentPlaybackDirectoryPath(req).toPath(), req.getContentFileName()).orElse(req.getContentFileName()));
			req.setPreviewFileName(FileOperationUtils.getActualFileName(FileOperationUtils.getContentWebPreviewDirectoryPath(req).toPath(), req.getPreviewFileName()).orElse(req.getPreviewFileName()));
			req.setIvrFileName(FileOperationUtils.getActualFileName(FileOperationUtils.getContentIvrPreviewDirectoryPath(req).toPath(), req.getIvrFileName()).orElse(req.getIvrFileName()));
		}
		
		return req;
	}

	public boolean isEnableEncryption() {
		return enableEncryption;
	}

	public void setEnableEncryption(boolean enableEncryption) {
		this.enableEncryption = enableEncryption;
	}

	public DummyApiService getApiService() {
		return apiService;
	}

	public void setApiService(DummyApiService apiService) {
		this.apiService = apiService;
	}

	public UpdateContentProcessor getUpdateContentProcessor() {
		return updateContentProcessor;
	}

	public void setUpdateContentProcessor(UpdateContentProcessor updateContentProcessor) {
		this.updateContentProcessor = updateContentProcessor;
	}

	public FieldSetValidator getValidator() {
		return validator;
	}

	public void setValidator(FieldSetValidator validator) {
		this.validator = validator;
	}

	@Override
	public void beforeWrite(List<? extends UploadContentRequest> items) {
		// Not implemented
		
	}

	@Override
	public void onWriteError(Exception exception, List<? extends UploadContentRequest> items) {
		// Not implemented
	}
}
