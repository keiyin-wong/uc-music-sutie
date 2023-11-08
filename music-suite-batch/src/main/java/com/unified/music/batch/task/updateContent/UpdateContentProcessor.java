package com.unified.music.batch.task.updateContent;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.api_client.invoker.ApiException;
import com.unified.music.api_client.model.ApiResponseBoolean;
import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.model.ExistedContentAttributes;
import com.unified.music.batch.model.Request;
import com.unified.music.batch.repository.CustomMapper;
import com.unified.music.batch.services.DummyApiService;
import com.unified.music.batch.task.uploadcontent.UploadContentProcessor;
import com.unified.music.batch.task.uploadcontent.UploadContentRequest;
import com.unified.music.batch.task.uploadcontent.UploadContentResult;
import com.unified.music.batch.task.uploadcontent.UploadFile;
import com.unified.music.batch.utils.CustomStringUtils;
import com.unified.music.batch.validator.FieldSetValidator;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;
import com.unified.music.entities.album.AlbumGenre;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentPlayback;
import com.unified.music.entities.content.ContentPreview;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.content.ContentServicePackage;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.recordlabel.RecordLabel;

@Component
public class UpdateContentProcessor {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	ObjectMapper objectMapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

	@Autowired
	private DummyApiService apiService;

	@Autowired
	private UploadContentProcessor uploadContentProcessor;

	@Autowired
	private CustomMapper customMapper;

	@Autowired
	private FieldSetValidator validator;

	@Value("${updatecontent.input.file.artist-image.replace:true}")
	private boolean replaceArtistImage;

	@Value("${updatecontent.autoapprove.status.pending:false}")
	private boolean autoApprovePending;

	@Value("${updatecontent.autoapprove.status.approved:false}")
	private boolean autoApproveApproved;

	@Value("${updatecontent.autoapprove.status.edited:false}")
	private boolean autoApproveEdited;

	UpdateContentResult result;
	Content initialContent;
	ApiResponseBoolean apiResponse;
	long defaultLanguageId;
	boolean isTrustedCp;

	public UpdateContentResult process(UploadContentRequest req) throws ApiException, SQLException, IOException {

		result = new UpdateContentResult(req.getActionCode(),
				!req.getMusicSuiteId().isEmpty() ? req.getMusicSuiteId() : req.getItemId(),
				ResponseCodes.INITIALIZE.getCode(), ResponseCodes.INITIALIZE.getCode());

		ResponseCodes responseCode = validate(req);
		if (responseCode != ResponseCodes.GENERIC_SUCCESS) {
			log.error("File input related error! Returning response: {}, code: {}", responseCode,
					responseCode.getCode());
			result.setResultCode(responseCode.getCode());
			return result;
		}

		ExistedContentAttributes existed = optimizationCheckDB(req);
		if (existed.getContentId() == -1) {
			log.info("Record not existed in database to update! {}({}): CMT_ID:{}",
					ResponseCodes.UPDATE_FAILED_CONTENT_NOT_EXISTED,
					ResponseCodes.UPDATE_FAILED_CONTENT_NOT_EXISTED.getCode(), req.getMusicSuiteId());
			result.setResultCode(ResponseCodes.UPDATE_FAILED_CONTENT_NOT_EXISTED.getCode());
			return result;
		}

		UploadContentResult uploadResult = uploadContentProcessor.insertBySequence(req, existed);
		if (uploadResult.getResultCode() != ResponseCodes.GENERIC_SUCCESS.getCode()) {
			log.info("Failed to insert some attributes of record in database! Returning responseCode {}",
					uploadResult.getResultCode());
			result.setResultCode(uploadResult.getResultCode());
			return result;
		}

		UpdateContentRequest toUpdate = convertToUpdate(req, existed);
		loadLatestContent(toUpdate);
		initialContent = toUpdate.getContent();
		log.info("Initial content: {}", toUpdate.getContent());

		ContentProvider cp = apiService.contentProviderMapper.getById(toUpdate.getCpId());
		isTrustedCp = BooleanUtils.toBoolean(cp.getIsTrustedCp());
		result = updateBySequence(toUpdate, req, existed);

		if (result.getResultCode() != ResponseCodes.GENERIC_SUCCESS.getCode()) {
			log.info("Failed to update some attributes of record while update action! Returning responseCode {}",
					result.getResultCode());
			result.setResultCode(result.getResultCode());
			return result;
		}

		approveForUpdate(toUpdate);

		return result;
	}

	public ResponseCodes validate(Request request) throws SQLException {

		if (request instanceof UploadContentRequest || request instanceof UpdateContentRequest) {
			UploadContentRequest req = (UploadContentRequest) request;
			log.debug("Validating item from file: {}", req);
			ResponseCodes responseCode = validator.validateItemLengthAndType(req);
			if (responseCode != ResponseCodes.GENERIC_SUCCESS) {
				return responseCode;
			}

			if (!req.getMusicSuiteId().isEmpty()) {
				Content content = apiService.contentMapper.getById(Long.parseLong(req.getMusicSuiteId()));
				if (content == null) {
					log.info("Specified Music Suite ID does not exist in database!");
					return ResponseCodes.INVALID_MUSIC_SUITE_ID;
				}
			}

			List<UploadFile> listToValidate = new ArrayList<>();
			if (!req.getContentFileName().isEmpty()) {
				listToValidate.add(UploadFile.CONTENT_PLAYBACK_TEMP);
			}
			if (!req.getAlbumImageName().isEmpty()) {
				listToValidate.add(UploadFile.ALBUM_IMAGE);
			}
			if (!req.getArtistImageName().isEmpty()) {
				listToValidate.add(UploadFile.ARTIST_IMAGE);
			}
			if (!req.getPreviewFileName().isEmpty()) {
				listToValidate.add(UploadFile.CONTENT_WEB_PREVIEW_TEMP);
			}
			if (!req.getIvrFileName().isEmpty()) {
				listToValidate.add(UploadFile.CONTENT_IVR_PREVIEW_TEMP);
			}

			for (ResponseCodes resp : validator.validateUploadFilesExist(req, listToValidate)) {
				if (resp != ResponseCodes.GENERIC_SUCCESS) {
					return resp;
				}
			}

			return ResponseCodes.GENERIC_SUCCESS;
		}
		return ResponseCodes.VALIDATION_GENERIC_FAIL;
	}

	private ExistedContentAttributes optimizationCheckDB(UploadContentRequest req) throws SQLException {
		ExistedContentAttributes existed = new ExistedContentAttributes();
		Content content = apiService.contentMapper.getById(Long.parseLong(req.getMusicSuiteId()));
		if (content == null) {
			log.error("No such content ID existed: {}", req.getMusicSuiteId());
			return existed;
		}

		existed.setContentId(content.getId());
		log.info("content: {}", content);

		if (!req.getLanguageName().isEmpty()) {
			existed.setLanguageId(req.getLanguageId());
		} else {
			existed.setLanguageId(content.getLanguage().getId());
		}

		if (!req.getCpName().isEmpty()) {
			existed.setCpId(req.getCpId());
			existed.setCpName(req.getCpName());
		} else {
			existed.setCpId(content.getContentProvider().getId());
			existed.setCpName(content.getContentProvider().getName());
		}

		if (!req.getGenreName().isEmpty()) {
			Genre genreObjInDb = apiService.genreMapper.getByName(req.getGenreName());
			if (genreObjInDb != null) {
				existed.setGenreId(genreObjInDb.getId());
			}
		} else {
			existed.setGenreId(content.getGenreList().get(0).getId());
		}

		if (!req.getRecordLabelName().isEmpty()) {
			RecordLabel recordLabelObjInDb = apiService.recordLabelMapper.getByName(req.getRecordLabelName());
			if (recordLabelObjInDb != null) {
				existed.setRecordLabelId(recordLabelObjInDb.getId());
			}
		} else {
			if (content.getRecordLabel() != null) {
				existed.setRecordLabelId(content.getRecordLabel().getId());
			}
		}

		if (!req.getContentArtistNameList().isEmpty()) {
			for (String contentArtistName : req.getContentArtistNameList()) {
				Artist contentArtist = apiService.artistMapper.getByNameAndContentProviderId(contentArtistName,
						req.getCpId());
				if (contentArtist != null) {
					existed.getContentArtistIdList().add(contentArtist.getId());
				} else {
					existed.getContentArtistNotFound().add(contentArtistName);
				}
			}
		} else {
			for (Artist artist : content.getArtistList()) {
				existed.getContentArtistIdList().add(artist.getId());
			}
		}

		if (!req.getContentArtistNameOthersList().isEmpty()) {
			for (String contentArtistNameOthers : req.getContentArtistNameOthersList()) {
				existed.getContentArtistNotFoundOthers().add(contentArtistNameOthers);
			}
		}

		if (!req.getAlbumName().isEmpty()) {
			List<Album> albumList = apiService.albumMapper.getByName(req.getAlbumName());
			for (Album album : albumList) {
				// Each content have only 1 album, other than reserved albums (id less than 200)
				if (album.getId() > 200 && album.getContentProviderId().equals((int) req.getCpId())) {
					existed.setAlbumId(album.getId());
				}
			}
		} else {
			if (content.getAlbumList().isEmpty()) {
				// Special handling on contents with no album
				existed.setAlbumId(-2L);
				existed.setAlbumMainArtistId(-2L);
			} else {
				for (Album album : content.getAlbumList()) {
					existed.setAlbumId(album.getId());
				}
			}
		}

		if (!req.getAlbumMainArtistName().isEmpty()) {
			Artist albumArtist = apiService.artistMapper.getByNameAndContentProviderId(req.getAlbumMainArtistName(),
					req.getCpId());
			if (albumArtist != null) {
				existed.setAlbumMainArtistId(albumArtist.getId());
			}
		} else {
			if (!content.getAlbumList().isEmpty() && !content.getAlbumList().get(0).getAlbumArtistList().isEmpty()) {
				existed.setAlbumMainArtistId(
						content.getAlbumList().get(0).getAlbumArtistList().get(0).getArtist().getId());
			}
		}

		if (!req.getAlbumMainArtistNameOthers().isEmpty()) {
			existed.setAlbumMainArtistNameOthers(req.getAlbumMainArtistNameOthers());
		}

		log.info("To insert: {}, -1 means DB not exists", existed);
		return existed;
	}

	private UpdateContentRequest convertToUpdate(UploadContentRequest req, ExistedContentAttributes existed) {
		UpdateContentRequest toUpdate = new UpdateContentRequest();
		toUpdate.setReferenceId(req.getReferenceId());
		toUpdate.setActionCode(req.getActionCode());
		toUpdate.setActionCodeEnum(req.getActionCodeEnum());
		toUpdate.setMusicSuiteId(req.getMusicSuiteId());
		toUpdate.setItemId(req.getItemId());
		toUpdate.setRecordLabelName(req.getRecordLabelName());
		toUpdate.setContentName(req.getContentName());
		toUpdate.setContentNameOthers(req.getContentNameOthers());
		toUpdate.setContentArtistName(req.getContentArtistName());
		toUpdate.setContentArtistNameList(req.getContentArtistNameList());
		toUpdate.setContentArtistNameOthers(req.getContentArtistNameOthers());
		toUpdate.setContentArtistNameOthersList(req.getContentArtistNameOthersList());
		toUpdate.setAlbumMainArtistName(req.getAlbumMainArtistName());
		toUpdate.setAlbumMainArtistNameOthers(req.getAlbumMainArtistNameOthers());
		toUpdate.setIsrcCode(req.getIsrcCode());
		toUpdate.setAlbumName(req.getAlbumName());
		toUpdate.setAlbumNameOthers(req.getAlbumNameOthers());
		toUpdate.setUpcCode(req.getUpcCode());
		toUpdate.setLanguageName(req.getLanguageName());
		toUpdate.setGenreName(req.getGenreName());
		toUpdate.setContentServicePackageId(req.getContentServicePackageId());
		toUpdate.setReleaseDate(req.getReleaseDate());
		toUpdate.setAlbumImageName(req.getAlbumImageName());
		toUpdate.setArtistImageName(req.getArtistImageName());
		toUpdate.setContentFileName(req.getContentFileName());
		toUpdate.setPreviewFileName(req.getPreviewFileName());
		toUpdate.setIvrFileName(req.getIvrFileName());
		toUpdate.setOriginateFilePath(req.getOriginateFilePath());

		// Depend on fields whether empty, done at optimizationCheckDb
		toUpdate.setLanguageId(existed.getLanguageId());
		toUpdate.setCpId(existed.getCpId());
		toUpdate.setCpName(existed.getCpName());

		// Update own fields
		toUpdate.setGenreId(existed.getGenreId());
		toUpdate.setRecordLabelId(existed.getRecordLabelId());
		toUpdate.setContentArtistIdList(existed.getContentArtistIdList());
		toUpdate.setAlbumMainArtistId(existed.getAlbumMainArtistId());
		toUpdate.setAlbumId(existed.getAlbumId());
		toUpdate.setContentId(existed.getContentId());

		return toUpdate;
	}

	// flushCache="true"
	private void loadLatestContent(UpdateContentRequest toUpdate) throws SQLException {
		if (toUpdate.getContentId() != -1) {
			toUpdate.setContent(apiService.contentMapper.getByIdAndVersion(toUpdate.getContentId(), 
					customMapper.getLatestUpdatableContentVersion(toUpdate.getContentId())));
		} else {
			log.error("{}({}): {}", ResponseCodes.UPDATE_FAILED_CONTENT_NOT_EXISTED,
					ResponseCodes.UPDATE_FAILED_CONTENT_NOT_EXISTED.getCode(), toUpdate.getMusicSuiteId());
		}
	}

	private UpdateContentResult updateBySequence(UpdateContentRequest toUpdate, UploadContentRequest req,
			ExistedContentAttributes existed) throws SQLException, ApiException, IOException {
		defaultLanguageId = toUpdate.getLanguageId();
		updateContentArtistValues(toUpdate);
		if (result.getResultCode() != ResponseCodes.INITIALIZE.getCode()) {
			result.setResultCode(ResponseCodes.UPDATE_FAILED_ENTITIES_CONTENT_ARTIST.getCode());
			return result;
		}
		// Content Artist takes precedence if overlap artist ID
		for (Long contentArtistId : toUpdate.getContentArtistIdList()) {
			if (!toUpdate.getAlbumMainArtistId().equals(contentArtistId) && toUpdate.getAlbumId() != -2
					&& (!toUpdate.getContent().getAlbumList().isEmpty() || toUpdate.getAlbumId() != -1)) {
				updateAlbumArtistValues(toUpdate);
				if (result.getResultCode() != ResponseCodes.INITIALIZE.getCode()) {
					result.setResultCode(ResponseCodes.UPDATE_FAILED_ENTITIES_ALBUM_MAIN_ARTIST.getCode());
					return result;
				}
			}
		}
		if ((!toUpdate.getContent().getAlbumList().isEmpty() || toUpdate.getAlbumId() != -1)
				&& toUpdate.getAlbumId() != -2) {
			updateAlbumValues(toUpdate);
		}
		if (result.getResultCode() != ResponseCodes.INITIALIZE.getCode()) {
			result.setResultCode(ResponseCodes.UPDATE_FAILED_ENTITIES_ALBUM.getCode());
			return result;
		}

		updateContentServicePackage(toUpdate);
		if (result.getResultCode() != ResponseCodes.INITIALIZE.getCode()) {
			result.setResultCode(ResponseCodes.UPDATE_FAILED_ENTITIES_CONTENT_SERVICE_PACKAGE.getCode());
			return result;
		}

		updateFiles(toUpdate, req, existed);
		
		if (!toUpdate.getContent().getAlbumList().isEmpty() || toUpdate.getAlbumId() != -1) {
			updateContentEntityAndValues(toUpdate);
		}
		if (result.getResultCode() != ResponseCodes.INITIALIZE.getCode()) {
			result.setResultCode(ResponseCodes.UPDATE_FAILED_ENTITIES_CONTENT.getCode());
			return result;
		}

		result.setResultCode(ResponseCodes.GENERIC_SUCCESS.getCode());
		return result;
	}

	private void updateFiles(UpdateContentRequest toUpdate, UploadContentRequest req,
			ExistedContentAttributes existed) throws ApiException, IOException, SQLException{
		// File related
		if (replaceArtistImage && !toUpdate.getArtistImageName().isEmpty()
				&& !existed.getContentArtistIdList().isEmpty()) {
			for (Long artistId : existed.getContentArtistIdList()) {
				uploadContentProcessor.insertArtistImage(toUpdate, artistId);
			}
		}
		if (!toUpdate.getAlbumImageName().isEmpty() && existed.getAlbumId() != -1 && toUpdate.getAlbumId() != -2
				&& (!toUpdate.getContent().getAlbumList().isEmpty() || toUpdate.getAlbumId() != -1)) {
			uploadContentProcessor.insertAlbumImage(toUpdate, existed.getAlbumId());
		}
		if (!toUpdate.getContentFileName().isEmpty()) {
			uploadContentProcessor.insertTempContentPlaybackBeforeUpdate(req, toUpdate.getContent().getId())
					.ifPresent(tempPlaybackId -> toUpdate.setTempPromptPlaybackId(tempPlaybackId));
		}
		Content latestApprovedContent = apiService.contentMapper.getById(toUpdate.getContent().getId());
		StringBuilder tempPreviewId = new StringBuilder();
		StringBuilder channelId = new StringBuilder();
		for (ContentPreview contentPreview : latestApprovedContent.getContentPreviewList()) {
			if (!toUpdate.getPreviewFileName().isEmpty()
					&& contentPreview.getChannel().getId().equals(apiService.subWebChannelId.longValue())) {
				uploadContentProcessor.insertTempContentWebPreviewBeforeUpdate(req, toUpdate.getContent().getId())
						.ifPresent(id -> {
							tempPreviewId.append(id).append(",");
							channelId.append(apiService.subWebChannelId).append(",");
						});
			} else if (!toUpdate.getIvrFileName().isEmpty()
					&& contentPreview.getChannel().getId().equals(apiService.ivrChannelId.longValue())) {
				uploadContentProcessor.insertTempContentIvrPreviewBeforeUpdate(req, toUpdate.getContent().getId())
						.ifPresent(id -> {
							tempPreviewId.append(id).append(",");
							channelId.append(apiService.ivrChannelId).append(",");
						});
			}
		}
		if (tempPreviewId.length() != 0 && channelId.length() != 0) {
			tempPreviewId.deleteCharAt(tempPreviewId.length() - 1);
			channelId.deleteCharAt(channelId.length() - 1);
			toUpdate.setTempPromptPreviewId(tempPreviewId.toString());
			toUpdate.setPreviewChannelIds(channelId.toString());
		}
	}

	private UpdateContentResult updateContentServicePackage(UpdateContentRequest toUpdate)
			throws SQLException, ApiException {

		Optional<ContentServicePackage> contentServicePackage = apiService.getContentServicesPackageById(toUpdate);
		if (contentServicePackage.isPresent()) {
			apiResponse = apiService.contentServicesApi.updateService(toUpdate.getReferenceId(),
					toUpdate.getContent().getId(), apiService.serviceCode, toUpdate.getContent().getVersion(), null,
					null, null, null, contentServicePackage.get().getDownloadPrice().getId(),
					contentServicePackage.get().getRenewalPrice().getId(),
					contentServicePackage.get().getDownloadDuration().intValue(),
					contentServicePackage.get().getRenewalDuration().intValue(),
					contentServicePackage.get().getDownloadDayLifeCycleUnit(),
					contentServicePackage.get().getRenewalDayLifeCycleUnit());

			if (apiResponse.isData() != null) {
				log.info("Updated content service package id: {} on content id: {}",
						toUpdate.getContentServicePackageId(), toUpdate.getContent().getId());

				loadLatestContent(toUpdate);
				return result;
			} else {
				log.error("updateContentServicePackage failed. API response code: {}, API message: {}",
						apiResponse.getCode(), apiResponse.getMessage());
				result.setResultCode(apiResponse.getCode());
			}
		}
		return result;
	}

	private UpdateContentResult updateContentEntityAndValues(UpdateContentRequest toUpdate)
			throws ApiException, SQLException, IOException {

		List<Long> artistIdList = toUpdate.getContent().getArtistList().stream().map(Artist::getId)
				.collect(Collectors.toList());
		ContentService contentService = getContentServiceFromList(toUpdate.getContent().getContentServiceList());
		if (contentService == null) {
			log.info("Failed to find record in content_service table with serviceCode: {}. {}({}): CMT_ID:{}",
					apiService.serviceCode, ResponseCodes.UPDATE_FAILED_GENERIC,
					ResponseCodes.UPDATE_FAILED_GENERIC.getCode(), toUpdate.getMusicSuiteId());
			result.setResultCode(ResponseCodes.UPDATE_FAILED_GENERIC.getCode());
			return result;
		}

		Date deactivationDate = resetDeactivationDateIfPassed(toUpdate.getContent().getDeactivationDate());
		long contentTranslationLanguageId = getTranslationLanguageId(toUpdate.getContent().getTranslationList());

		// Always get latest content play back for editedContent due approvedAfterEdited
		// weird behavior
		if (toUpdate.getContent().getEditedContent() != null) {
			Content editedContent = objectMapper.readValue(toUpdate.getContent().getEditedContent(), Content.class);
			ContentPlayback contentPlayback = customMapper
					.getLatestContentPlaybackByContentId(toUpdate.getContent().getId());
			log.info("contentPlayback from customMapper: {}", contentPlayback);
			editedContent.setContentPlaybackList(Arrays.asList(contentPlayback));
			customMapper.updateEditedContent(
					objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(editedContent),
					toUpdate.getContentId());
		}

		apiResponse = apiService.contentServicesApi.update(toUpdate.getReferenceId(), toUpdate.getContent().getId(),
				null,
				!toUpdate.getContentName().isEmpty() ? toUpdate.getContentName() : toUpdate.getContent().getName(),
				!toUpdate.getItemId().isEmpty() ? toUpdate.getItemId() + "|" : toUpdate.getContent().getComment(), null,
				toUpdate.getLanguageId() != -1 ? toUpdate.getLanguageId() : toUpdate.getContent().getLanguage().getId(),
				null, null,
				toUpdate.getContent().getReleaseDate() != null
						? CustomStringUtils.dateToString(toUpdate.getContent().getReleaseDate())
						: null,
				deactivationDate != null ? CustomStringUtils.dateToString(deactivationDate) : null,
				null,
				!toUpdate.getIsrcCode().isEmpty() ? toUpdate.getIsrcCode() : toUpdate.getContent().getIsrcCode(),
				toUpdate.getGenreId() != -1 ? toUpdate.getGenreId().toString() : null, null,
				!toUpdate.getContentArtistIdList().isEmpty() ? StringUtils.join(toUpdate.getContentArtistIdList(), ",")
						: !artistIdList.isEmpty() ? StringUtils.join(artistIdList, ",") : null,
				!toUpdate.getContentNameOthers().isEmpty() ? contentTranslationLanguageId + ":"
						+ CustomStringUtils.wrapWithDoubleQuotes(toUpdate.getContentNameOthers()) : null,
				toUpdate.getPreviewChannelIds() != null ? toUpdate.getPreviewChannelIds() : null, null,
				toUpdate.getTempPromptPlaybackId() != null ? toUpdate.getTempPromptPlaybackId() : null,
				toUpdate.getTempPromptPreviewId() != null ? toUpdate.getTempPromptPreviewId() : null,
				toUpdate.getRecordLabelId() != -1 ? toUpdate.getRecordLabelId() : null, null,
				!toUpdate.getCpName().isEmpty() ? toUpdate.getCpName() : apiService.getUsername(), null,
				toUpdate.getContent().getVersion(), null, toUpdate.getContent().getVersion(), null,
				apiService.serviceCode, null, null, null, null, null, null, null, null, null, null);

		if (apiResponse.isData() != null) {
			log.info("Updated content related values on content id: {}", toUpdate.getContent().getId());

			loadLatestContent(toUpdate);
			return result;
		} else {
			log.error("updateContentEntityAndValues failed. API response code: {}, API message: {}",
					apiResponse.getCode(), apiResponse.getMessage());
			result.setResultCode(apiResponse.getCode());
			return result;
		}
	}

	private void approveForUpdate(UpdateContentRequest toUpdate) throws SQLException, ApiException {
		
		loadLatestContent(toUpdate);
		log.info("latest content: {}", toUpdate);
		// Trusted CP always approve
		if(isTrustedCp) {
			approveUpdateDecisionForPossibleLatestPending(toUpdate);
		} else {
			// Non trusted CP check properties
			if(initialContent.getApprovalStatusValue() == ApprovalStatus.PENDING.getValue() && autoApprovePending) {
				approveUpdateDecisionForPossibleLatestPending(toUpdate);
			} else if(initialContent.getApprovalStatusValue() == ApprovalStatus.APPROVED.getValue() && autoApproveApproved) {
				approveAfterEdited(toUpdate);
			} else if(initialContent.getApprovalStatusValue() == ApprovalStatus.APPROVED_AND_EDITED.getValue() && autoApproveEdited) {
				approveAfterEdited(toUpdate);
			}
		}
	}
	
	private void approveUpdateDecisionForPossibleLatestPending(UpdateContentRequest toUpdate) throws SQLException, ApiException {
		if(toUpdate.getContent().getApprovalStatusValue() == ApprovalStatus.PENDING.getValue()) {
			approveAfterPending(toUpdate);
		} else {
			approveAfterEdited(toUpdate);
		}
	}

	private ContentService getContentServiceFromList(List<ContentService> contentServiceList) {
		for (ContentService cs : contentServiceList) {
			if (cs.getService().getCode().equals(apiService.serviceCode)) {
				log.info("Content service found: {}", cs);
				return cs;
			}
		}
		return null;
	}

	private Date resetDeactivationDateIfPassed(Date deactivationDate) {
		if (deactivationDate != null && new Date().after(deactivationDate)) {
			deactivationDate = DateUtils.addYears(new Date(), 99);
		}
		return deactivationDate;
	}

	private UpdateContentResult approveAfterEdited(UpdateContentRequest toUpdate) throws ApiException, SQLException {
		apiResponse = apiService.contentServicesApi.approvedAfterEdited(toUpdate.getReferenceId(),
				toUpdate.getContent().getId(), toUpdate.getContent().getVersion());
		if (apiResponse.isData() != null) {
			log.info("Approved edited content on content id: {}", toUpdate.getContent().getId());
			loadLatestContent(toUpdate);
			return result;
		} else {
			log.error("approveAfterEdited failed. API response code: {}, API message: {}", apiResponse.getCode(),
					apiResponse.getMessage());
			result.setResultCode(apiResponse.getCode());
			return result;
		}
	}

	private UpdateContentResult approveAfterPending(UpdateContentRequest toUpdate) throws ApiException, SQLException {
		apiResponse = apiService.contentServicesApi.approve(toUpdate.getReferenceId(), toUpdate.getContent().getId(),
				!toUpdate.getCpName().isEmpty() ? toUpdate.getCpName() : apiService.getUsername(),
				toUpdate.getContent().getComment());
		if (apiResponse.isData() != null) {
			log.info("Approved pending content on content id: {}", toUpdate.getContent().getId());
			loadLatestContent(toUpdate);
			return result;
		} else {
			log.error("approveAfterPending failed. API response code: {}, API message: {}", apiResponse.getCode(),
					apiResponse.getMessage());
			result.setResultCode(apiResponse.getCode());
			return result;
		}
	}

	private UpdateContentResult updateContentArtistValues(UpdateContentRequest toUpdate)
			throws ApiException, SQLException {

		if (!toUpdate.getContentArtistIdList().isEmpty()) {
			for (int i = 0; i < toUpdate.getContent().getArtistList().size(); i++) {
				long artistTranslationLanguageId = getTranslationLanguageId(
						toUpdate.getContent().getArtistList().get(i).getTranslationList());

				apiResponse = apiService.artistServicesApi.update(toUpdate.getReferenceId(),
						toUpdate.getContent().getArtistList().get(i).getId(), null, null, null,
						toUpdate.getGenreId() != -1 ? toUpdate.getGenreId().toString() : null, null,
						!toUpdate.getContentArtistNameOthersList().isEmpty()
								? artistTranslationLanguageId + ":"
										+ CustomStringUtils
												.wrapWithDoubleQuotes(toUpdate.getContentArtistNameOthersList().get(i))
								: null,
						null,
						null, !toUpdate.getCpName().isEmpty() ? toUpdate.getCpName() : apiService.getUsername(), null, null);
				if (apiResponse.isData() != null) {
					log.info("Updated content artist related values on artist id: {}",
							toUpdate.getContentArtistIdList().get(i));
					loadLatestContent(toUpdate);
				} else {
					log.error("updateContentArtistValues failed. API response code: {}, API message: {}",
							apiResponse.getCode(), apiResponse.getMessage());
					result.setResultCode(apiResponse.getCode());
					return result;
				}
			}
		}
		return result;
	}

	private UpdateContentResult updateAlbumArtistValues(UpdateContentRequest toUpdate)
			throws ApiException, SQLException {

		if (toUpdate.getAlbumMainArtistId() != -1) {
			Artist albumArtist = apiService.artistMapper.getById(toUpdate.getAlbumMainArtistId());
			long albumArtistTranslationLanguageId = getTranslationLanguageId(albumArtist.getTranslationList());
			apiResponse = apiService.artistServicesApi
					.update(toUpdate.getReferenceId(), toUpdate.getAlbumMainArtistId(), null, null, null,
							toUpdate.getGenreId() != -1 ? toUpdate.getGenreId().toString() : null, null,
							!toUpdate.getAlbumMainArtistNameOthers().isEmpty()
									? albumArtistTranslationLanguageId + ":"
											+ CustomStringUtils
													.wrapWithDoubleQuotes(toUpdate.getAlbumMainArtistNameOthers())
									: null,
							null,
							null, !toUpdate.getCpName().isEmpty() ? toUpdate.getCpName() : apiService.getUsername(), null,
							null);
			if (apiResponse.isData() != null) {
				log.info("Updated album artist related values on artist id: {}", toUpdate.getAlbumMainArtistId());
				loadLatestContent(toUpdate);
			} else {
				log.error("updateAlbumArtistValues failed. API response code: {}, API message: {}",
						apiResponse.getCode(), apiResponse.getMessage());
				result.setResultCode(apiResponse.getCode());
				return result;
			}
		}

		return result;
	}

	private UpdateContentResult updateAlbumValues(UpdateContentRequest toUpdate) throws ApiException, SQLException {

		Album album = apiService.albumMapper.getById(toUpdate.getAlbumId());

		if (toUpdate.getAlbumId() != -1 && album != null) {
			List<Long> albumGenreIdList = new ArrayList<>();
			for (AlbumGenre albumGenre : album.getAlbumGenreList()) {
				albumGenreIdList.add(albumGenre.getGenre().getId());
			}
			List<Long> artistIdList = new ArrayList<>();
			for (AlbumArtist albumArtist : album.getAlbumArtistList()) {
				artistIdList.add(albumArtist.getArtist().getId());
			}
			long albumTranslationLanguageId = getTranslationLanguageId(album.getTranslationList());

			apiResponse = apiService.albumServicesApi.update(toUpdate.getReferenceId(), toUpdate.getAlbumId(), null,
					null, !toUpdate.getUpcCode().isEmpty() ? toUpdate.getUpcCode() : album.getUpcCode(), null,
					!toUpdate.getReleaseDate().isEmpty() ? Integer.parseInt(
							toUpdate.getReleaseDate().substring(toUpdate.getReleaseDate().length() - 4)) : null,
					toUpdate.getRecordLabelId() != -1 ? toUpdate.getRecordLabelId() : album.getRecordLabel().getId(),
					toUpdate.getGenreId() != -1 ? toUpdate.getGenreId().toString()
							: StringUtils.join(albumGenreIdList, ","),
					null,
					toUpdate.getAlbumMainArtistId() != -1 ? toUpdate.getAlbumMainArtistId().toString()
							: StringUtils.join(artistIdList, ","),
					!toUpdate.getAlbumNameOthers().isEmpty() ? albumTranslationLanguageId + ":"
							+ CustomStringUtils.wrapWithDoubleQuotes(toUpdate.getAlbumNameOthers()) : null,
					null, !toUpdate.getCpName().isEmpty() ? toUpdate.getCpName() : apiService.getUsername(), null, null,
					null, null);

			if (apiResponse.isData() != null) {
				log.info("Updated album related values on album id: {}", toUpdate.getAlbumId());
				loadLatestContent(toUpdate);
			} else {
				log.error("updateAlbumValues failed. API response code: {}, API message: {}", apiResponse.getCode(),
						apiResponse.getMessage());
				result.setResultCode(apiResponse.getCode());
				return result;
			}
		}

		return result;
	}

	private long getTranslationLanguageId(List<Translation> translationList) {
		long contentTranslationLanguageId = defaultLanguageId;
		for (Translation translation : translationList) {
			if (translation.getLanguage().getId() != 1) {
				contentTranslationLanguageId = translation.getLanguage().getId();
				break; // takes first next translation other than english
			}
		}
		return contentTranslationLanguageId;
	}
}
