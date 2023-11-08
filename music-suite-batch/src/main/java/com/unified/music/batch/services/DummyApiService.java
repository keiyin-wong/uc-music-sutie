package com.unified.music.batch.services;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.BooleanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.squareup.okhttp.Credentials;
import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.batch.file.FileNameGenerator;
import com.unified.batch.file.SourceFile;
import com.unified.music.api_client.AlbumServicesApi;
import com.unified.music.api_client.ArtistServicesApi;
import com.unified.music.api_client.BundleServicesApi;
import com.unified.music.api_client.ContentServicesApi;
import com.unified.music.api_client.GenreServicesApi;
import com.unified.music.api_client.LanguageServicesApi;
import com.unified.music.api_client.RecordLabelServicesApi;
import com.unified.music.api_client.model.ApiResponseBoolean;
import com.unified.music.batch.constants.SystemParameterConstants;
import com.unified.music.batch.task.uploadcontent.UploadContentRequest;
import com.unified.music.batch.utils.CustomStringUtils;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.AlbumPictureMapper;
import com.unified.music.core.dao.mapper.ArtistMapper;
import com.unified.music.core.dao.mapper.ArtistPictureMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.ContentPlaybackMapper;
import com.unified.music.core.dao.mapper.ContentPreviewMapper;
import com.unified.music.core.dao.mapper.ContentProviderAdditionalIdRangeMapper;
import com.unified.music.core.dao.mapper.ContentProviderMapper;
import com.unified.music.core.dao.mapper.ContentServicePackageMapper;
import com.unified.music.core.dao.mapper.GenreMapper;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
import com.unified.music.core.dao.mapper.SystemParameterMapper;
import com.unified.music.entities.content.ContentServicePackage;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.systemparameter.SystemParameter;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;




/**
 * Utilizes music-suite-api-client to perform batch operation involving multiple tables by using music-suite-api
 * 
 * @author ym_low
 * @author tt_oon
 * 
 */
@Component
public class DummyApiService {
	
//	Immutable variables
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Value("${uploadcontent.channel.id}")
	public Integer channelId;

	@Value("${subweb.channel.id}")
	public Integer subWebChannelId;
	
	@Value("${ivr.channel.id}")
	public Integer ivrChannelId;
	
	@Value("${uploadcontent.input.file.backup.dir}")
	public String backupDir;
	
	@Value("${uploadcontent.output.file.dir}")
	public String outputDirectory;
	
	@Value("${uploadcontent.output.create.cpName.folder:false}")
	public boolean createCpNameFolder;
	
	@Value("${api.connect.timeout.milliseconds:20000}")
	private int apiConnectTimeout;
	
	@Value("${api.read.timeout.milliseconds:20000}")
	private int apiReadTimeout;
	
	@Value("${api.write.timeout.milliseconds:20000}")
	private int apiWriteTimeout;
	
	@Autowired
	@Qualifier("fileNameGeneratorBean")
	private FileNameGenerator fileNameGenerator;

//	Injections from xml
	private String url;
	private String username;
	private String password;
	private SourceFile sourceFile;
	
//	Declarations for post construct and other method usage
	private ApiClient apiClient = new ApiClient();
	public ContentServicesApi contentServicesApi = null;
	public RecordLabelServicesApi recordLabelServicesApi = null;
	public ArtistServicesApi artistServicesApi = null;
	public GenreServicesApi genreServicesApi = null;
	public AlbumServicesApi albumServicesApi = null;
	public LanguageServicesApi languageServicesApi = null;
	public BundleServicesApi bundleServicesApi = null;
	
	public String[] pictureFileTypes = null;
	public String[] contentPlayBackFileTypes = null;
	public String[] contentPreviewFileTypes = null;
	public boolean isRequiredMusicLabel;
	public boolean isRequiredPreviewFile;
	
	public static final String serviceCode = "rbt";
	private static final String EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION = "EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION";

	public Map<String, Long> languageMap = new HashMap<>();
	public Map<String, Long> languageCodeMap = new HashMap<>();
	
	public List<Long> translationLanguageIdList = new ArrayList<>();
	
	@Autowired
	public LanguageMapper languageMapper;
	
	@Autowired
	public GenreMapper genreMapper; 
	
	@Autowired
	public RecordLabelMapper recordLabelMapper; 
	
	@Autowired
	public ArtistMapper artistMapper;
	
	@Autowired
	public AlbumMapper albumMapper;

	@Autowired
	public ContentMapper contentMapper;
	
	@Autowired
	public AlbumPictureMapper albumPictureMapper;
	
	@Autowired
	public ArtistPictureMapper artistPictureMapper;

	@Autowired
	public ContentPlaybackMapper contentPlaybackMapper;
	
	@Autowired
	public ContentPreviewMapper contentPreviewMapper;
	
	@Autowired
	public SystemParameterMapper systemParameterMapper;
	
	@Autowired
	public ContentServicePackageMapper contentServicePackageMapper;
	
	@Autowired
	public ContentProviderMapper contentProviderMapper;
	
	@Autowired
	public ContentProviderAdditionalIdRangeMapper contentProviderAdditionalIdRangeMapper;
	
	@Autowired
	public CallHistoryMapper callHistoryMapper;
	
	@PostConstruct
	private void init() {
		
		initApiClient();
		initApiServices(apiClient);
		
		try {
			initSystemPara();
			initLanguageMap();
			initTranslation();
		} catch (SQLException e) {
			log.error("initSystemPara hit exception: ", e);
		}	
	}
	
	public ApiClient initApiClient() {
		apiClient.setBasePath(url);
		apiClient.addDefaultHeader("Authorization", Credentials.basic(username, password));
		
		apiClient.setConnectTimeout(apiConnectTimeout);
		apiClient.setReadTimeout(apiReadTimeout);
		apiClient.setWriteTimeout(apiWriteTimeout);
		return apiClient;
	}
	
	public void initApiServices(ApiClient apiClient) {
		contentServicesApi = new ContentServicesApi(apiClient);;
		recordLabelServicesApi = new RecordLabelServicesApi(apiClient);
		artistServicesApi = new ArtistServicesApi(apiClient);
		genreServicesApi = new GenreServicesApi(apiClient);
		albumServicesApi = new AlbumServicesApi(apiClient);
		languageServicesApi = new LanguageServicesApi(apiClient);
		bundleServicesApi = new BundleServicesApi(apiClient);
	}
	
	public Optional<ContentServicePackage> getContentServicesPackageById(UploadContentRequest req) throws SQLException {
		if(req.getContentServicePackageId().isEmpty()) {
			return Optional.empty();
		}
		Long contentServicePackageId = Long.parseLong(req.getContentServicePackageId());
		List<ContentServicePackage> contentServicesPackageList = contentServicePackageMapper.getAllByContentServicePackage();
		Assert.notEmpty(contentServicesPackageList, "content_service_package table is empty. Please put in some values.");
		for(ContentServicePackage contentServicesPackageObj : contentServicesPackageList) {
			if(contentServicePackageId.equals(contentServicesPackageObj.getId())) {
				return Optional.of(contentServicesPackageObj);
			}
		}
		
		return Optional.empty();
	}
	
	public long getRequestLanguageIdByRequest(UploadContentRequest req) {
		
		Long requestLanguageId = languageMap.get(req.getLanguageName().toLowerCase());
		if(requestLanguageId != null) {
			return requestLanguageId;
		}
		else {
			return 14; //Default set other language
		}
	}
	
	/**
	 * <p>Creates an output file that contains lines of text.
	 * <p>
	 * <p>Takes each string parameters as respective line of content of text file.
	 * <p> 
	 * <p>Output file is created at ${uploadcontent.output.file.dir} directory, with file name generated from
	 * {@code FileNameGenerator}. If ${uploadcontent.output.create.cpName.folder} is true, takes note of source file 
	 * parent directory name and appends it at output.
	 * <p>
	 * <p>
	 * 
	 * @param sourceFileFullPath
	 * @param linesOfText
	 */
	public void createErrorOutputFile(String ...linesOfText){
		File outputDir = new File(outputDirectory);
		
		if(createCpNameFolder)
		{
			File sourceFileParentDir = new File(sourceFile.getSourceFileFullPath()).getParentFile();
			outputDir = Paths.get(outputDirectory).toAbsolutePath().resolve(sourceFileParentDir.getName()).toFile();
		}
		
		if(outputDir.mkdirs()) {
			log.info("Created error output directory: {}", outputDir.getAbsolutePath());
		}
		Path outputFile = outputDir.toPath().resolve(fileNameGenerator.generateFileName());
		
		try(PrintWriter printWriter = new PrintWriter(new FileWriter(outputFile.toString()))){
			printWriter.println("Error.");
			for(String line : linesOfText) {
				printWriter.println(line);
			}
		} catch (IOException e) {
			log.error("Unable to create output file for error message: {}", outputFile, e);
		}
		if(outputFile.toFile().exists()) {
			log.info("Error outputFile created: {}", outputFile);	
		}
		
	}
	
	/**
	 * @param referenceId
	 * @param id
	 * @param itemId
	 * @param contentId
	 * @return
	 * @throws ApiException
	 */
	public int replaceContentInBundle(String referenceId, long id, long itemId, long existingContentId, long newContentId) throws ApiException {
		int responseCode = -1;
		
		ApiResponseBoolean resp = bundleServicesApi.updateItem(referenceId, id, itemId, newContentId, null, true, null);
		responseCode = resp.getCode();
		if(responseCode == 0) {
			log.info("Success replace content in bundle of id: {}, itemId: {}, existingContentId: {}, newContentId: {}", 
					id, itemId, existingContentId, newContentId);
		}
		else {
			log.warn("Replace content in bundle failed, returned response code: {}, message: {}", 
					responseCode, resp.getMessage());
		}
		return responseCode;	
	}

	 // Initiate methods
	private void initSystemPara() throws SQLException {
		Assert.notNull(systemParameterMapper.getByName("PICTURE_FILE_TYPES"), "System parameter named PICTURE_FILE_TYPES is NULL. Please fix it");
		Assert.notNull(systemParameterMapper.getByName("CONTENT_PLAYBACK_FILE_TYPES"), "System parameter named CONTENT_PLAYBACK_FILE_TYPES is NULL. Please fix it");
		Assert.notNull(systemParameterMapper.getByName("CONTENT_PREVIEW_FILE_TYPES"), "System parameter named CONTENT_PREVIEW_FILE_TYPES is NULL. Please fix it");
		pictureFileTypes = CustomStringUtils.splitStringByComma(systemParameterMapper.getByName("PICTURE_FILE_TYPES").getValue());
		contentPlayBackFileTypes = CustomStringUtils.splitStringByComma(systemParameterMapper.getByName("CONTENT_PLAYBACK_FILE_TYPES").getValue());
		contentPreviewFileTypes = CustomStringUtils.splitStringByComma(systemParameterMapper.getByName("CONTENT_PREVIEW_FILE_TYPES").getValue());
		
		isRequiredMusicLabel = BooleanUtils.toBooleanObject(
				Optional.ofNullable(systemParameterMapper.getByName(
						SystemParameterConstants.REQUIRED_MUSIC_LABEL_SELECTION_FLAG.name()))
			.map(SystemParameter::getValue).orElse("0"));
		isRequiredPreviewFile = BooleanUtils.toBooleanObject(
				Optional.ofNullable(systemParameterMapper.getByName(
						SystemParameterConstants.REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG.name()))
			.map(SystemParameter::getValue).orElse("0"));
	}
	
	private void initLanguageMap() throws SQLException{
		
		List<Language> languageList = languageMapper.getAll(null, null);
		Assert.notEmpty(languageList, "language table is empty. Please put in some values.");
		for(Language language : languageList) {
			languageMap.put(language.getName().toLowerCase(), language.getId());
			languageCodeMap.put(language.getLanguageCode().toLowerCase(), language.getId());
		}	
	}
	
	private void initTranslation() throws SQLException {
		Optional<String> extraLangToValidate = Optional.ofNullable(systemParameterMapper.getByName(EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION)).map(SystemParameter::getValue);
		if(extraLangToValidate.isPresent()) {
			List<String> languageCodeToValidateList = Arrays.asList(CustomStringUtils.splitStringByComma(extraLangToValidate.get()));
			translationLanguageIdList = languageCodeToValidateList.stream()
					.map(languageCodeMap::get)
					.filter(Objects::nonNull)
					.collect(Collectors.toList());
		}
	}
	
	/*
	 * Setter / Getters
	 */
	
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public SourceFile getSourceFile() {
		return sourceFile;
	}

	public void setSourceFile(SourceFile sourceFile) {
		this.sourceFile = sourceFile;
	}

	public ApiClient getApiClient() {
		return apiClient;
	}

	public void setApiClient(ApiClient apiClient) {
		this.apiClient = apiClient;
	}
}
