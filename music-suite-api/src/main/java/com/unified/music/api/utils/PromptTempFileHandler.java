package com.unified.music.api.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.error.TempFileNotDeletedException;
import com.unified.music.api.exception.error.TempFileNotSavedException;
import com.unified.music.api.exception.error.UnsupportedAudioFileChannelException;
import com.unified.music.api.exception.error.UnsupportedAudioFileEncodingException;
import com.unified.music.api.exception.error.UnsupportedAudioFileFrameRateSizeException;
import com.unified.music.api.exception.error.UnsupportedFileException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.PromptTempFileIdsBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.api.validator.AudioFileValidator;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.core.dao.mapper.ChannelMapper;
import com.unified.music.core.dao.mapper.ContentPlaybackMapper;
import com.unified.music.core.dao.mapper.ContentPreviewMapper;
import com.unified.music.entities.MultiplePromptable;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentPlayback;
import com.unified.music.entities.content.ContentPreview;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PromptTempFileHandler {
	
	@Autowired
	private ChannelMapper channelMapper;
	
	@Autowired
	private ContentPreviewMapper contentPreviewMapper;
	
	@Autowired
	private ContentPlaybackMapper contentPlaybackMapper;
	
	@Autowired
	private FileUrlResolver fileUrlResolver;

	@Autowired
	private LanguageMapper languageMapper;

	@Autowired
	private ObjectMapper mapper;

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	private String getFullPromptPath(String promptFolder, MultiplePromptable multiplePromptable, Language language) {
		return this.getFullPromptPath(promptFolder, multiplePromptable, language, 0);
	}

	private String getFullPromptPath(String promptFolder, MultiplePromptable multiplePromptable, Language language, Integer version) {
		String path = promptFolder + multiplePromptable.getId();
		path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
		if (version != 0) {
			path = path + "_" + version;
		}
		return path;
	}

	private String getFullPromptPathByPlaybackId(String promptFolder, MultiplePromptable multiplePromptable, Integer version) {
		Date date = Calendar.getInstance().getTime();
		String path = promptFolder + (multiplePromptable.getId() % 1000) + "/" + multiplePromptable.getId();
		path = path + "_" + MusicSuiteConstants.FILE_DATETIME_FORMAT.format(date);
		if (version != 0) {
			path = path + "_" + version;
		}
		return path;
	}

	private String getFullPromptPathByPreviewId(
			String promptFolder, 
			MultiplePromptable multiplePromptable,
			Channel channel, 
			Integer version) {
		String path = promptFolder + (multiplePromptable.getId() % 1000) + "/" + multiplePromptable.getId();
		path = path + "_" + channel.getCode();
		if (version != 0) {
			path = path + "_" + version;
		}
		return path;
	}

	private String getTempPromptPath(
			String promptFolder,
			String tempFileId, 
			Language language,
			FormDataContentDisposition formDataContentDisposition
			) {
		String path = promptFolder + tempFileId;
		path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}

	private String getTempPromptPathByPlaybackId(String promptFolder, String tempFileId, ContentPlayback playback,
			FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + playback.getId();
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}

	private String getTempPromptPathByPlaybackId(
			String promptFolder, 
			String tempFileId, 
			Long playbackId,
			FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + playbackId;
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}

	private String getTempPromptPathByChannelId(String promptFolder, String tempFileId, Channel channel,
			FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + channel.getCode();
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}

	private String getTempPromptPath(String promptFolder, String tempFileId, Language language) {
		return this.getTempPromptPath(promptFolder, tempFileId, language, null);
	}

	private String getTempPromptPathByPlaybackId(String promptFolder, String tempFileId, ContentPlayback playback) {
		return this.getTempPromptPathByPlaybackId(promptFolder, tempFileId, playback, null);
	}

	private String getTempPromptPathByChannelId(String promptFolder, String tempFileId, Channel channel) {
		return this.getTempPromptPathByChannelId(promptFolder, tempFileId, channel, null);
	}
	
	private String getTempPlaybackPathByContentId(String promptFolder, String tempFileId, Long contentId, FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + contentId;
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}
	
	private void clearTempPromptDir(String promptFolder) {
		try {
			String tempDir = MusicSuiteConstants.ROOT_TEMP_FILE_UPLOAD_PATH + promptFolder;
			File file = new File(tempDir);
			if(file.isDirectory()){
				if(file.list().length > 0){
					// To guarantee the files in the temp directory can be deleted
					file.setWritable(true);
					FileUtils.cleanDirectory(file);
				}
			}
		} catch (IOException e) {
			// Just simple logging will do since its not a big deal if the temp dir cannot be cleaned up
			logger.info("Unable to clear the temp file directory, e: {}", e.getMessage());
		}
	}

	// Content Language Translations Prompt Files 
	public void saveTempFileAsActualPromptFile(String strPromptTempFileIds, String promptFolder, MultiplePromptable multiplePromptable, Integer version) throws Exception {
		
		List<String> promptTempFileIds = PromptTempFileIdsBatchExtractor.extractPromptTempFileIds(strPromptTempFileIds);
		List<Language> languageList = languageMapper.getAll(null, null);

		languageList.stream().forEach(l -> {
			promptTempFileIds.stream().forEach(promptTempFileId -> {
				String tempPromptFileName = this.getTempPromptPath(promptFolder, promptTempFileId, l);
				String promptFileName = this.getFullPromptPath(promptFolder, multiplePromptable, l, version);

				MusicSuiteConstants.PROMPT_FILE_TYPE_LIST.stream().forEach(fileType -> {

					String tempFileNameWithType = tempPromptFileName + "." + fileType;
					String fileNameWithType = promptFileName + "." + fileType;

					if (FileUploader.checkTempFile(tempFileNameWithType) == true) {
						try {
							boolean isSaved = FileUploader.saveTempFile(tempFileNameWithType, fileNameWithType);
							if (!isSaved) {
								throw new RuntimeException(new TempFileNotSavedException()
										.set(ApiException.Metadata.FILE_NAME, fileNameWithType));
							} else {
								if ( Objects.equals(l.getId(), MusicSuiteConstants.DEFAULT_LANGUAGE.getId())) {
									multiplePromptable.getPrompt().setPromptFile(fileNameWithType);
								}
								if (multiplePromptable.getTranslationList() != null
										&& !multiplePromptable.getTranslationList().isEmpty()) {
									multiplePromptable.getTranslationList().stream()
											.filter(t ->  Objects.equals(t.getLanguage().getId(), l.getId())).forEach(t -> {
												t.getPrompt().setPromptFile(fileNameWithType);
											});
								}
							}
						} catch (Exception e) {
							throw new RuntimeException(new TempFileNotSavedException()
									.set(ApiException.Metadata.FILE_NAME, fileNameWithType));
						}
					}
				});
			});
		});
		
		// After finished doing everything, check temp folder for any remainder temp files
		// If it exists, delete them
		this.clearTempPromptDir(promptFolder);
	}

	// Content Preview Files
	public void saveTempFileAsActualPreviewFile(
			String strPromptTempFileIds, 
			String promptFolder,
			MultiplePromptable multiplePromptable, 
			Integer version, 
			Content content, 
			String strChannelIds,
			boolean comeFromInsertEditedContent) throws Exception {
		
		List<String> promptTempFileIds = PromptTempFileIdsBatchExtractor.extractPromptTempFileIds(strPromptTempFileIds);
		List<Long> channelIds = Arrays.asList(strChannelIds.split(",")).stream().map(Long::parseLong).collect(Collectors.toList());
		List<Channel> channelList = channelMapper.getAll(null, null);
		
		// If one the uploaded audio belonged to IVR channel, move it to the first index, so that
		// when validation of that audio file fails, the remaining audio files will not be inserted
		Channel ivrChannel = channelMapper.getByName(MusicSuiteConstants.DEFAULT_IVR_CHANNEL_NAME);
		if (ivrChannel != null) {
			int previewItemPos = -1;
			for (Long channelId : channelIds) {
				Channel channel = channelMapper.getByIdWithCache(channelId);
				if (channel.getName().equals(MusicSuiteConstants.DEFAULT_IVR_CHANNEL_NAME)) {
					previewItemPos = channelIds.indexOf(channel.getId());
					channelIds.remove(previewItemPos);
					String tempPreviewFileId = promptTempFileIds.get(previewItemPos);
					promptTempFileIds.remove(previewItemPos);
					channelIds.add(0, channel.getId());
					promptTempFileIds.add(0, tempPreviewFileId);
					break;
				}
			}
		}

		Map<Long, Channel> channelMap = channelList.stream().collect(Collectors.toMap(Channel::getId, c -> c));
		List<ContentPreview> originalPreviewList = null;
		
		String editedJson = content.getEditedContent();
		if (editedJson != null && !editedJson.isEmpty()) {
			Content editedContent = this.mapper.readValue(editedJson, Content.class);
			originalPreviewList = editedContent.getContentPreviewList();
		} else {
			originalPreviewList = content.getContentPreviewList();
		}

		Map<Long, ContentPreview> originalPreviewMap = originalPreviewList.stream()
				.collect(Collectors.toMap(preview -> preview.getChannel().getId(), preview -> preview));

		List<ContentPreview> newPreviewList = new LinkedList<>();

		for (int i = 0; i < channelIds.size(); i++) {
			
			long channelId = channelIds.get(i);
			Channel channel = channelMap.get(channelId);

			String tempPromptFileName = this.getTempPromptPathByChannelId(
					promptFolder, 
					promptTempFileIds.get(i), 
					channel);
			
			String promptFileName = this.getFullPromptPathByPreviewId(
					promptFolder, 
					multiplePromptable, 
					channel, 
					version);
			
			for(String fileExt : MusicSuiteConstants.CONTENT_PREVIEW_FILE_TYPE_LIST) {
				String tempFileNameWithType = tempPromptFileName + "." + fileExt;
				String fileNameWithType = promptFileName + "." + fileExt;

				if (FileUploader.checkTempFile(tempFileNameWithType)) {
					try {
						if (channel.getName().equals(MusicSuiteConstants.DEFAULT_IVR_CHANNEL_NAME)) {
							File tempPreviewFile = new File(FileNameResolver.resolveTempFileName(tempFileNameWithType));
							AudioFileValidator.validateAudioFileFrameRateAndEncodingAndChannel(
									tempFileNameWithType, 
									MusicSuiteConstants.DEFAULT_IVR_CHANNEL_NAME,
									tempPreviewFile
									);
						}
						
						boolean isSaved = FileUploader.saveTempFile(tempFileNameWithType, fileNameWithType);
						if (!isSaved) {
							throw new TempFileNotSavedException()
								.set(ApiException.Metadata.FILE_NAME, fileNameWithType);
						} else {
							ContentPreview modifiedPreview = originalPreviewMap.get(channelId);
							if (modifiedPreview == null) {
								modifiedPreview = new ContentPreview();
								modifiedPreview.setChannel(channel);
							}
							modifiedPreview.setFile(fileNameWithType);
							newPreviewList.add(modifiedPreview);
						}
					} catch (UnsupportedAudioFileException | IOException e) {
						logger.info("Exception when saveTempFileAsActualPreviewFile: ", e);
						throw new UnsupportedFileException();
					}
				}
			}
		}

		Set<ContentPreview> contentPreviewSet = new LinkedHashSet<>(newPreviewList);
		contentPreviewSet.addAll(originalPreviewList);
		List<ContentPreview> combinedList = new ArrayList<>(contentPreviewSet);
		content.setContentPreviewList(combinedList);
		
		if (!comeFromInsertEditedContent) {
			contentPreviewMapper.deleteByContentId(content.getId());		
	   		for (ContentPreview contentPreview: content.getContentPreviewList()) {
				contentPreviewMapper.insert(content.getId(), contentPreview.getFile(), contentPreview.getChannel().getId());
			}
		}

		// After finished doing everything, check temp folder for any remainder temp files
		// If it exists, delete them
		this.clearTempPromptDir(promptFolder);
	}

	// Content Playback Files
	public void saveTempFileAsActualPlaybackFile(
			String strPromptTempFileIds, 
			String promptFolder,
			MultiplePromptable multiplePromptable, 
			Integer version, 
			Content content,
			boolean comeFromInsertEditedContent) throws Exception {

		ContentPlayback contentPlayback = new ContentPlayback();

		MusicSuiteConstants.CONTENT_PLAYBACK_FILE_TYPE_LIST.stream().forEach(fileType -> {

			String tempPromptFileName = this.getTempPlaybackPathByContentId(
					promptFolder, 
					strPromptTempFileIds,
					content.getId(),
					null
					);
			
			String promptFileName = this.getFullPromptPathByPlaybackId(
					promptFolder, 
					multiplePromptable,
					version
					);

			String tempFileNameWithType = tempPromptFileName + "." + fileType;
			String fileNameWithType = promptFileName + "." + fileType;

			if (FileUploader.checkTempFile(tempFileNameWithType)) {
				try {
					File tempPreviewFile = new File(FileNameResolver.resolveTempFileName(tempFileNameWithType));
					AudioFormat baseFormat = AudioFileValidator.validateAudioFileFrameRateAndEncodingAndChannel(
							tempFileNameWithType,
							"Playback",
							tempPreviewFile
							);
					
					contentPlayback.setId(content.getId());
					contentPlayback.setFile(promptFileName + "." + fileType);
					contentPlayback.setFileFormat(fileType);
	
					boolean isSaved = FileUploader.saveTempFile(tempFileNameWithType, fileNameWithType);

					if (!isSaved) {
						throw new RuntimeException(new TempFileNotSavedException()
								.set(ApiException.Metadata.FILE_NAME, fileNameWithType));
					} else {

						contentPlayback.setFrameRate(Math.round(baseFormat.getFrameRate()));
						contentPlayback.setFrameSize(baseFormat.getFrameSize());
						contentPlayback.setSampleRate(Math.round(baseFormat.getSampleRate()));
						contentPlayback.setSampleSize(Math.round(baseFormat.getSampleSizeInBits()));
						contentPlayback.setAudioEncoding(baseFormat.getEncoding().toString());
						contentPlayback.setPriorityLevel(1);

						content.setContentPlaybackList(Arrays.asList(contentPlayback));
					}
				} catch (UnsupportedAudioFileException e) {
					logger.info("UnsupportedAudioFileException was thrown, e: {}", e.getMessage(), e);
					throw new RuntimeException(new UnsupportedFileException());
				} catch (IOException e) {
					logger.info("IOException was thrown, e: {}", e.getMessage(), e);
					throw new RuntimeException(new UnsupportedFileException());
				} catch (ApiException e) {
					logger.info("ApiException was thrown, e: {}", e.getMessage(), e);
					throw new RuntimeException(e);
				}
			}
		});
		
		if (!comeFromInsertEditedContent) {
			contentPlaybackMapper.insertByContent(content);	
		}
		
		// After finished doing everything, check temp folder for any remainder temp files
		// If it exists, delete them
		this.clearTempPromptDir(promptFolder);
	}

	public ApiRawFileHolder getTempPromptFile(String promptFolder, Long languageId, String tempFileId)
			throws Exception {

		ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

		Language language = languageMapper.getById(languageId);

		if (language != null) {

			String tempPromptFileName = this.getTempPromptPath(promptFolder, tempFileId, language);

			MusicSuiteConstants.PROMPT_FILE_TYPE_LIST.stream().forEach(fileType -> {

				String tempFileNameWithType = tempPromptFileName + "." + fileType;

				if (FileUploader.checkTempFile(tempFileNameWithType) == true) {

					try {

						String actualTempFileName = FileNameResolver.resolveTempFileName(tempFileNameWithType);

						File actualTempFile = new File(actualTempFileName);

						if (!actualTempFile.exists()) {
							throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, tempFileNameWithType);
						}

						InputStream promptFileInputStream = new FileInputStream(actualTempFile);

						apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(tempFileNameWithType));
						apiRawFileHolder.setByteStream(IOUtils.toByteArray(promptFileInputStream));

						IOUtils.closeQuietly(promptFileInputStream);

					} catch (Exception e) {
						throw new RuntimeException(e);
					}

				}

			});

		} else {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
					.set(ApiException.Metadata.ID, languageId);
		}

		return apiRawFileHolder;

	}

	public ApiRawFileHolder getTempPromptFileByChannelId(String promptFolder, Long channelId, String tempFileId)
			throws Exception {

		ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

		Channel channel = channelMapper.getByIdWithCache(channelId);

		if (channel != null) {

			String tempPromptFileName = this.getTempPromptPathByChannelId(promptFolder, tempFileId, channel);

			MusicSuiteConstants.PROMPT_FILE_TYPE_LIST.stream().forEach(fileType -> {

				String tempFileNameWithType = tempPromptFileName + "." + fileType;

				if (FileUploader.checkTempFile(tempFileNameWithType) == true) {

					try {

						String actualTempFileName = FileNameResolver.resolveTempFileName(tempFileNameWithType);

						File actualTempFile = new File(actualTempFileName);

						if (!actualTempFile.exists()) {
							throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, tempFileNameWithType);
						}

						InputStream promptFileInputStream = new FileInputStream(actualTempFile);

						apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(tempFileNameWithType));
						apiRawFileHolder.setByteStream(IOUtils.toByteArray(promptFileInputStream));

						IOUtils.closeQuietly(promptFileInputStream);

					} catch (Exception e) {
						throw new RuntimeException(e);
					}

				}

			});

		} else {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
					.set(ApiException.Metadata.ID, channelId);
		}

		return apiRawFileHolder;

	}

	public ApiRawFileHolder getTempPromptFileByPlaybackId(String promptFolder, Long playbackId, String tempFileId)
			throws Exception {

		ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

		ContentPlayback playback = contentPlaybackMapper.getByContentId(playbackId);

		if (playback != null) {

			String tempPromptFileName = this.getTempPromptPathByPlaybackId(promptFolder, tempFileId, playback);

			MusicSuiteConstants.PROMPT_FILE_TYPE_LIST.stream().forEach(fileType -> {

				String tempFileNameWithType = tempPromptFileName + "." + fileType;

				if (FileUploader.checkTempFile(tempFileNameWithType) == true) {

					try {

						String actualTempFileName = FileNameResolver.resolveTempFileName(tempFileNameWithType);

						File actualTempFile = new File(actualTempFileName);

						if (!actualTempFile.exists()) {
							throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, tempFileNameWithType);
						}

						InputStream promptFileInputStream = new FileInputStream(actualTempFile);

						apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(tempFileNameWithType));
						apiRawFileHolder.setByteStream(IOUtils.toByteArray(promptFileInputStream));

						IOUtils.closeQuietly(promptFileInputStream);

					} catch (Exception e) {
						throw new RuntimeException(e);
					}

				}

			});

		} else {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
					.set(ApiException.Metadata.ID, playbackId);
		}

		return apiRawFileHolder;

	}

	public void validateInsertTempPrompt(Long languageId, PromptBeanParam promptBeanParam) throws Exception {

		if (languageId == null) {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
					.set(ApiException.Metadata.ID, languageId);
		} else {

			Language language = languageMapper.getById(languageId);

			if (language == null) {
				throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
						.set(ApiException.Metadata.ID, languageId);
			}
		}

		if (promptBeanParam.getPromptFileContentDisposition() != null) {
			String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(promptBeanParam.getPromptFileContentDisposition());
			FileTypeValidator.validatePromptFile(fileType);
		}
	}

	public void validateInsertTempPromptByFileType(PromptBeanParam promptBeanParam) throws Exception {
		if (promptBeanParam.getPromptFileContentDisposition() != null) {
			String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(promptBeanParam.getPromptFileContentDisposition());
			FileTypeValidator.validateContentPlaybackFileType(fileType);
		}
	}

	public void validateInsertTempPromptByChannelId(Long channelId, PromptBeanParam promptBeanParam) throws Exception {
		// Validate Channel
		if (channelId == null) {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
					.set(ApiException.Metadata.ID, channelId);
		} else {
			Channel channel = channelMapper.getByIdWithCache(channelId);
			if (channel == null) {
				throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
						.set(ApiException.Metadata.ID, channelId);
			}
		}

		// Validate file type
		if (promptBeanParam.getPromptFileContentDisposition() != null) {
			String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(promptBeanParam.getPromptFileContentDisposition());
			FileTypeValidator.validateContentPreviewFileType(fileType);
		}
	}

	public ApiTempFileHolder insertTempPrompt(
			String promptFolder, 
			String urlPrefix, 
			Long languageId,
			PromptBeanParam promptBeanParam
			) throws Exception {

		ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();

		Language language = languageMapper.getById(languageId);

		if (promptBeanParam.getPromptFileContentDisposition() != null) {

			String tempPromptFileId = UUID.randomUUID().toString();

			String tempPromptFileName = this.getTempPromptPath(promptFolder, tempPromptFileId, language,
					promptBeanParam.getPromptFileContentDisposition());

			FileUploader.uploadTempFile(tempPromptFileName, promptBeanParam.getPromptFileInputStream());
//			String tempPath = Hex.encodeHexString(tempPromptFileName.getBytes("UTF-8"));

			tempFileHolder.setTempFileId(tempPromptFileId);
//            tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl(urlPrefix + "/temp/prompt/"+languageId+"/"+tempPromptFileId));
			// TODO: Commented below for new file referencing implementation
//			tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl("/content/play/temp/" + tempPath));
//			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_AUDIO_PREVIEW_URL_PREFIX + MusicSuiteConstants.CONTENT_AUDIO_TEMP_URL_AFFIXER + tempPromptFileName);
			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_ASSETS_TEMP_PATH + tempPromptFileName);

		}

		return tempFileHolder;

	}

	public ApiTempFileHolder insertTempPromptByPlaybackId(
			String promptFolder, 
			String urlPrefix, 
			Long playbackId,
			PromptBeanParam promptBeanParam) throws Exception {

		ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();

		if (promptBeanParam.getPromptFileContentDisposition() != null) {

			String tempPromptFileId = UUID.randomUUID().toString();

			String tempPromptFileName = this.getTempPromptPathByPlaybackId(promptFolder, tempPromptFileId, playbackId, promptBeanParam.getPromptFileContentDisposition());

			FileUploader.uploadTempFile(tempPromptFileName, promptBeanParam.getPromptFileInputStream());

//			String tempPath = Hex.encodeHexString(tempPromptFileName.getBytes("UTF-8"));

			tempFileHolder.setTempFileId(tempPromptFileId);
//            tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl(urlPrefix + "/temp/prompt/playback/"+playbackId+"/"+tempPromptFileId));
//			tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl("/content/play/temp/" + tempPath));
//			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_AUDIO_PREVIEW_URL_PREFIX + MusicSuiteConstants.CONTENT_AUDIO_TEMP_URL_AFFIXER + tempPromptFileName);
			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_ASSETS_TEMP_PATH + tempPromptFileName);

		}

		return tempFileHolder;

	}

	public ApiTempFileHolder insertTempPromptByChannelId(
			String promptFolder,
			String urlPrefix,
			Long channelId,
			PromptBeanParam promptBeanParam) throws Exception {

		ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();

		Channel channel = channelMapper.getByIdWithCache(channelId);

		if (promptBeanParam.getPromptFileContentDisposition() != null) {

			String tempPromptFileId = UUID.randomUUID().toString();

			String tempPromptFileName = this.getTempPromptPathByChannelId(promptFolder, tempPromptFileId, channel,
					promptBeanParam.getPromptFileContentDisposition());

			FileUploader.uploadTempFile(tempPromptFileName, promptBeanParam.getPromptFileInputStream());

//			String tempPath = Hex.encodeHexString(tempPromptFileName.getBytes("UTF-8"));

			tempFileHolder.setTempFileId(tempPromptFileId);
//            tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl(urlPrefix + "/temp/prompt/channel/"+channelId+"/"+tempPromptFileId));
//			tempFileHolder.setTempFileUrl(fileUrlResolver.resolveUrl("/content/play/temp/" + tempPath));
//			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_AUDIO_PREVIEW_URL_PREFIX + MusicSuiteConstants.CONTENT_AUDIO_TEMP_URL_AFFIXER + tempPromptFileName);
			tempFileHolder.setTempFileUrl(MusicSuiteConstants.CONTENT_ASSETS_TEMP_PATH + tempPromptFileName);
		}

		return tempFileHolder;

	}

	public void deleteTempPrompt(String promptFolder, Long languageId, String tempFileId) throws Exception {

		Language language = languageMapper.getById(languageId);

		if (language != null) {

			String tempPromptFileName = this.getTempPromptPath(promptFolder, tempFileId, language);

			MusicSuiteConstants.PROMPT_FILE_TYPE_LIST.stream().forEach(fileType -> {

				String tempFileNameWithType = tempPromptFileName + "." + fileType;

				if (FileUploader.checkTempFile(tempFileNameWithType) == true) {

					try {

						boolean isDeleted = FileUploader.removeTempFile(tempFileNameWithType);

						if (isDeleted == false) {
							throw new RuntimeException(new TempFileNotDeletedException()
									.set(ApiException.Metadata.FILE_NAME, tempFileNameWithType));
						}

					} catch (Exception e) {
						throw new RuntimeException(new TempFileNotDeletedException()
								.set(ApiException.Metadata.FILE_NAME, tempFileNameWithType));
					}

				}

			});

		}

	}

}
