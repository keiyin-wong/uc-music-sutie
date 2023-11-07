package com.unified.music.api.constants;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CodeNotExistedException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.ValueInvalidException;
import com.unified.music.api.exception.fail.systemparameter.SystemParameterNotExistedException;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.service.Service;

@Component
public class MusicSuiteConstants {

    private static Logger logger = LoggerFactory.getLogger(MusicSuiteConstants.class);
    
    static CoreDAO coreDAO;
    
    private static Map<String, String> systemParaMap = new HashMap<>(); 

    public static String CHANNEL_CODE;
    public static boolean EXCEPTION_DETAIL_ENABLED;

    public static final String REFERENCE_ID = "referenceId";

    public static final String SERVICE_CODE = "serviceCode";
    public static final String MSISDN = "msisdn";
    public static final String ID = "id";
    public static final String KEYWORD = "keyword";
    public static final String ATTR_AUDIT = "_audit";
    public static final String ATTR_EVENT = "_event";
    public static final String HEADER_LANG = "_language";
    
    public static final String JOINTYPE_NEW = "new_user";
    public static final String JOINTYPE_REJOIN = "rejoin_user";

    public static Channel DEFAULT_CHANNEL;
    public static Map<String, Long> CHANNEL_CODE_TO_ID_MAP;
    public static Map<Long, String> CHANNEL_ID_TO_CODE_MAP;

    public static Map<String, Service> SERVICE_MAP;
    public static Map<Integer, Service> SERVICE_ID_MAP;

    private static String DEFAULT_LANGUAGE_ID;
    public static Language DEFAULT_LANGUAGE;

    public static String ROOT_FILE_UPLOAD_PATH;
    public static String ROOT_TEMP_FILE_UPLOAD_PATH;
    public static String ROOT_PERM_FILE_UPLOAD_PATH;

    private static String PROMPT_FILE_TYPES;
    public static List<String> PROMPT_FILE_TYPE_LIST;

    private static String PICTURE_FILE_TYPES;
    public static List<String> PICTURE_FILE_TYPE_LIST;

    private static String CONTENT_PLAYBACK_FILE_TYPES;
    public static List<String> CONTENT_PLAYBACK_FILE_TYPE_LIST;

    private static String CONTENT_PREVIEW_FILE_TYPES;
    public static List<String> CONTENT_PREVIEW_FILE_TYPE_LIST;

    private static String ADVERTISEMENT_FILE_TYPES;
    public static List<String> ADVERTISEMENT_FILE_TYPE_LIST;

    private static String GREETING_FILE_TYPES;
    public static List<String> GREETING_FILE_TYPE_LIST;

    public static String LANGUAGE_PROMPT_PATH;
    public static String CONTENT_PROVIDER_PROMPT_PATH;
    public static String ALBUM_PROMPT_PATH;
    public static String RECORD_LABEL_PROMPT_PATH;
    public static String CONTENT_PROMPT_PATH;
    public static String CONTENT_CHANNEL_PROMPT_PATH;
    public static String CONTENT_PLAYBACK_PROMPT_PATH;
    public static String GENRE_PROMPT_PATH;
    public static String TAG_PROMPT_PATH;
    public static String ARTIST_PROMPT_PATH;
    public static String BUNDLE_PROMPT_PATH;
    public static String CONTENT_CHART_PROMPT_PATH;
    public static String ALBUM_CHART_PROMPT_PATH;
    public static String ARTIST_CHART_PROMPT_PATH;

    public static String ALBUM_PICTURE_PATH;
    public static String ARTIST_PICTURE_PATH;

    public static int ALBUM_PICTURE_MAX_WIDTH;
    public static int ALBUM_PICTURE_MAX_HEIGHT;
    public static int ALBUM_PICTURE_MIN_WIDTH;
    public static int ALBUM_PICTURE_MIN_HEIGHT;
    public static int ARTIST_PICTURE_MAX_WIDTH;
    public static int ARTIST_PICTURE_MAX_HEIGHT;
    public static int ARTIST_PICTURE_MIN_WIDTH;
    public static int ARTIST_PICTURE_MIN_HEIGHT;
    
    public static String BUNDLE_PICTURE_PATH;
    public static int BUNDLE_PICTURE_MAX_WIDTH;
    public static int BUNDLE_PICTURE_MAX_HEIGHT;
    public static int BUNDLE_PICTURE_MIN_WIDTH;
    public static int BUNDLE_PICTURE_MIN_HEIGHT;

    public static String CONTENT_PREVIEW_FILE_PATH;
    public static String CONTENT_PLAYBACK_FILE_PATH;

    public static String ADVERTISEMENT_FILE_PATH;
    public static String GREETING_FILE_PATH;

    public static String MSISDN_REGEX;
    public static String ISRC_CODE_REGEX;
    public static String KEYPAD_REGEX;

    private static String DATE_FORMAT_PATTERN;
    private static String DATETIME_FORMAT_PATTERN;
    private static String TIMESTAMP_FORMAT_PATTERN;
    private static String TIME_FORMAT_PATTERN;
	private static String UPS_JSON_DATETIME_FORMAT_PATTERN;
	private static String FILE_DATETIME_FORMAT_PATTERN;

    public static FastDateFormat DATE_FORMAT;
    public static FastDateFormat DATETIME_FORMAT;
    public static FastDateFormat TIMESTAMP_FORMAT;
    public static FastDateFormat TIME_FORMAT;
    public static FastDateFormat UPS_JSON_DATETIME_FORMAT;
    public static FastDateFormat FILE_DATETIME_FORMAT;

    public static boolean GREETING_AUTO_APPROVAL;
    public static boolean RECORDED_CONTENT_AUTO_APPROVAL;

    public static boolean ARTIST_AUTO_APPROVAL;
    public static boolean ARTIST_AUTO_APPROVAL_TRUSTED_CP;
    public static boolean ARTIST_AUTO_APPROVAL_UNTRUSTED_CP;
    public static boolean ARTIST_AUTO_APPROVAL_CM;
    public static boolean BUNDLE_AUTO_APPROVAL;
    public static boolean CONTENT_AUTO_APPROVAL;
    
    public static boolean CONTENT_AUTO_DRAFT_AS_ARCHIVE;
    public static boolean CONTENT_AUTO_APPROVED_AND_EDITED;

    public static int MAX_CONTENT_PROVIDER_USERNAME;

    public static boolean DOWNLOADED_BUNDLE_SKIP_CHARGING;
    public static boolean DOWNLOADED_CONTENT_SKIP_CHARGING;
    public static boolean DOWNLOADED_BUNDLE_RENEWAL_SKIP_CHARGING;
    public static boolean DOWNLOADED_CONTENT_RENEWAL_SKIP_CHARGING;
    
    public static int DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT;

    public static String CHARGING_URL;

    public static final String BILL_ID_SEPARATOR = "-";
    public static final String CHARGING_DOWNLOADED_CONTENT_BILL_ID_REGEX = "^[a-z]{3}-dc-[0-9]+$";
    public static final String CHARGING_DOWNLOADED_CONTENT_RENEWAL_BILL_ID_REGEX = "^[a-z]{3}-dc-[0-9]+-r-[0-9]+$";
    public static final String CHARGING_DOWNLOADED_BUNDLE_BILL_ID_REGEX = "^db-[0-9]+$";
    public static final String CHARGING_DOWNLOADED_BUNDLE_RENEWAL_BILL_ID_REGEX = "^db-[0-9]+-r-[0-9]+$";
    
    
    public static final String SERVICE_PACKAGE_PROPERTY_RBT_COLLECTION_SIZE = "rbt.collection.size";
    public static final String SERVICE_PACKAGE_PROPERTY_RBT_CALLERLIST_SIZE = "rbt.callerlist.size";
    public static final String SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_ALBUM = "rbt.default.album.id";
    public static final String SERVICE_PACKAGE_PROPERTY_IS_SUPER_SERVICE_PACKAGE = "is.super.service.package";
    public static final String SERVICE_PACKAGE_PROPERTY_UPS_BUNDLE_ID = "ups.bundle.id";
    public static final String SERVICE_PACKAGE_PROPERTY_SWITCH_UPS_BUNDLE_ON_UNMATCH_DOWNLOAD = "switch.ups.bundle.on.unmatch.download";
    public static final String SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_RANDOM_PLAYMODE_ENABLED = "rbt.default.random.playmode.enabled"; 
    
    public static final int ACTION_CODE_TO_UPS_BASE_NUMBER = 10000;
    
    public static int FILTER_RECORD_LABEL_BY_CPID;
    public static int FILTER_ALBUM_BY_CPID;
    public static int FILTER_ARTIST_BY_CPID;
    public static int FILTER_BUNDLE_BY_CPID;
    public static int FILTER_CONTENT_BY_CPID;
    
    public static int SUPPORTED_AUDIO_FRAME_RATE;
    public static int SUPPORTED_AUDIO_CHANNEL;
    private static String SUPPORTED_AUDIO_ENCODING;
    public static List<String> SUPPORTED_AUDIO_ENCODING_TYPE_LIST;
    public static String DEFAULT_IVR_CHANNEL_NAME;
    
    public static int REQUIRED_MUSIC_LABEL_SELECTION_FLAG;
    
    private static String SERVICE_BUNDLE_ID_PRIORITY;
    public static List<String> SERVICE_BUNDLE_ID_PRIORITY_LIST;
    public static int SERVICE_BUNDLE_ID_WHEN_SUBSCRIBE;
    public static int SERVICE_BUNDLE_ID_WHEN_BLACKLIST_SUBSCRIPTION;
    public static int SERVICE_BUNDLE_ID_WHEN_TOGGLE_SERVICE_AVAILABILITY;
    
    public static String GREETING_SMS_LANGUAGE_CODES;
    
    public static int SHOW_CONTENT_ID_INPUT_FLAG;
    
    public static String CONTENT_ASSETS_PERM_PATH;
    public static String CONTENT_ASSETS_TEMP_PATH;
    
    public static Boolean SET_CONTENT_DEFAULT_SUPPORT;
    public static Boolean ENABLE_DISABLE_PLAYBACK_RBT_SUPPORT;
    
    public static Boolean SHOW_CALLER_LIST_TAB;
    public static Boolean ALLOW_EDIT_CALLER_LIST_GROUP;
    
    public static String CONTENT_REJECTION_LANGUAGES;
    
    private static String EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION;
    public static List<String> EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST = new ArrayList<>();
    
    public static Boolean CALLER_GROUP_OVERWRITE_VALUE;
    public static Boolean CONTENT_UPLOAD_FILTER_ARTIST_BY_CP_FLAG;
    public static Boolean REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG;
    
    @Autowired
    public void setCoreDAO(CoreDAO coreDAO){
    	MusicSuiteConstants.coreDAO = coreDAO;
    }
    
    @Value("${channel.code}")
    public void setChannelCode(String channelCode){
        CHANNEL_CODE = channelCode;
    }

    @Value("${exception.detail.enabled:true}")
    public void setExceptionDetailEnabled(boolean exceptionDetailEnabled){
        EXCEPTION_DETAIL_ENABLED = exceptionDetailEnabled;
    }

    @Value("${downloaded.bundle.skip.charging:false}")
    public void setDownloadedBundleSkipCharging(boolean downloadedBundleSkipCharging){

        DOWNLOADED_BUNDLE_SKIP_CHARGING = downloadedBundleSkipCharging;

        logger.info("Downloaded bundle skip charging: "+DOWNLOADED_BUNDLE_SKIP_CHARGING);

    }

    @Value("${downloaded.content.skip.charging:false}")
    public void setDownloadedContentSkipCharging(boolean downloadedContentSkipCharging){

        DOWNLOADED_CONTENT_SKIP_CHARGING = downloadedContentSkipCharging;

        logger.info("Downloaded content skip charging: "+DOWNLOADED_CONTENT_SKIP_CHARGING);

    }

    @Value("${downloaded.bundle.renewal.skip.charging:false}")
    public void setDownloadedBundleRenewalSkipCharging(boolean downloadedBundleRenewalSkipCharging){

        DOWNLOADED_BUNDLE_RENEWAL_SKIP_CHARGING = downloadedBundleRenewalSkipCharging;

        logger.info("Downloaded bundle renewal skip charging: "+DOWNLOADED_BUNDLE_RENEWAL_SKIP_CHARGING);

    }

    @Value("${downloaded.content.renewal.skip.charging:false}")
    public void setDownloadedContentRenewalSkipCharging(boolean downloadedContentRenewalSkipCharging){

        DOWNLOADED_CONTENT_RENEWAL_SKIP_CHARGING = downloadedContentRenewalSkipCharging;

        logger.info("Downloaded content renewal skip charging: "+DOWNLOADED_CONTENT_RENEWAL_SKIP_CHARGING);

    }

    @Value("${charging.url}")
    public void setChargingUrl(String chargingUrl){

        CHARGING_URL = chargingUrl;

        logger.info("Charging url: "+CHARGING_URL);

    }
    
    @Value("${ups.json.date-time.format:yyyyMMddHHmmss}")
	public void setUpsJsonDateTimeFormat(String dateTimeFormat) {
    	UPS_JSON_DATETIME_FORMAT_PATTERN = dateTimeFormat;
	}
    
    @Value("${music.file.date-time.format:yyyyMMddHHmmss}")
    public void setFileDatetimeFormat(String dateTimeFormat) {
    	FILE_DATETIME_FORMAT_PATTERN = dateTimeFormat;
	}

    @PostConstruct
    public void init() throws SQLException, ApiException {
    	
    	reloadDbSettings();

        DEFAULT_CHANNEL = coreDAO.getChannelMapper().getByCode(CHANNEL_CODE);
        if(DEFAULT_CHANNEL == null){
            throw new CodeNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                    .set(ApiException.Metadata.CODE, CHANNEL_CODE);
        }
        logger.info("Default channel: "+DEFAULT_CHANNEL);
        
        
        // For mapping music suite channel code to UPS channel ID
		List<Channel> channelList = coreDAO.getChannelMapper().getAll(null, null);
		CHANNEL_CODE_TO_ID_MAP = channelList.stream().collect(Collectors.toMap(Channel::getCode, Channel::getId));
		CHANNEL_ID_TO_CODE_MAP = channelList.stream().collect(Collectors.toMap(Channel::getId, Channel::getCode));

		
        List<Service> serviceList = coreDAO.getServiceMapper().getAll(null, null);
        SERVICE_MAP = serviceList.stream().collect(Collectors.toMap(Service::getCode, Function.identity()));
        SERVICE_ID_MAP = serviceList.stream().collect(Collectors.toMap(Service::getId, Function.identity()));
        logger.info("Service map: "+SERVICE_MAP);
    	
        DEFAULT_LANGUAGE_ID = getValue("DEFAULT_LANGUAGE_ID");
        logger.info("Default language id: " + DEFAULT_LANGUAGE_ID);
        

        DEFAULT_LANGUAGE = Optional.ofNullable(coreDAO.getLanguageMapper().getById(Long.parseLong(DEFAULT_LANGUAGE_ID)))
        		.orElseThrow(() -> new IdNotExistedException()
        				.set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
        				.set(ApiException.Metadata.ID, DEFAULT_LANGUAGE_ID));
        logger.info("Default language: "+DEFAULT_LANGUAGE);


        ROOT_FILE_UPLOAD_PATH = getValue("ROOT_FILE_UPLOAD_PATH");
        logger.info("Root file upload path: "+ ROOT_FILE_UPLOAD_PATH);

        
        ROOT_TEMP_FILE_UPLOAD_PATH = getValue("ROOT_TEMP_FILE_UPLOAD_PATH");
        logger.info("Root temp file upload path: "+ ROOT_TEMP_FILE_UPLOAD_PATH);
        

        PROMPT_FILE_TYPES = getValue("PROMPT_FILE_TYPES");
        PROMPT_FILE_TYPE_LIST = Arrays.asList(PROMPT_FILE_TYPES.split(","));
        logger.info("Prompt file types: "+ PROMPT_FILE_TYPE_LIST.toString());

        
        PICTURE_FILE_TYPES = getValue("PICTURE_FILE_TYPES");
        PICTURE_FILE_TYPE_LIST = Arrays.asList(PICTURE_FILE_TYPES.split(","));
        logger.info("Picture file types: "+ PICTURE_FILE_TYPE_LIST.toString());


        CONTENT_PLAYBACK_FILE_TYPES = getValue("CONTENT_PLAYBACK_FILE_TYPES");
        CONTENT_PLAYBACK_FILE_TYPE_LIST = Arrays.asList(CONTENT_PLAYBACK_FILE_TYPES.split(","));
        logger.info("Content playback file types: "+CONTENT_PLAYBACK_FILE_TYPE_LIST.toString());


        CONTENT_PREVIEW_FILE_TYPES = getValue("CONTENT_PREVIEW_FILE_TYPES");
        CONTENT_PREVIEW_FILE_TYPE_LIST = Arrays.asList(CONTENT_PREVIEW_FILE_TYPES.split(","));
        logger.info("Content preview file types: "+CONTENT_PREVIEW_FILE_TYPE_LIST.toString());


        ADVERTISEMENT_FILE_TYPES = getValue("ADVERTISEMENT_FILE_TYPES");
        ADVERTISEMENT_FILE_TYPE_LIST = Arrays.asList(ADVERTISEMENT_FILE_TYPES.split(","));
        logger.info("Advertisement file types: "+ADVERTISEMENT_FILE_TYPE_LIST.toString());


        GREETING_FILE_TYPES = getValue("GREETING_FILE_TYPES");
        GREETING_FILE_TYPE_LIST = Arrays.asList(GREETING_FILE_TYPES.split(","));
        logger.info("Greeting file types: "+GREETING_FILE_TYPE_LIST.toString());


        LANGUAGE_PROMPT_PATH = getValue("LANGUAGE_PROMPT_PATH");
        logger.info("Language prompt path: "+ LANGUAGE_PROMPT_PATH);


        CONTENT_PROVIDER_PROMPT_PATH = getValue("CONTENT_PROVIDER_PROMPT_PATH");
        logger.info("Content provider prompt path: "+ CONTENT_PROVIDER_PROMPT_PATH);


        ALBUM_PROMPT_PATH = getValue("ALBUM_PROMPT_PATH");
        logger.info("Album prompt path: "+ ALBUM_PROMPT_PATH);


        RECORD_LABEL_PROMPT_PATH = getValue("RECORD_LABEL_PROMPT_PATH");
        logger.info("Record label prompt path: "+ RECORD_LABEL_PROMPT_PATH);


        CONTENT_PROMPT_PATH = getValue("CONTENT_PROMPT_PATH");
        logger.info("Content prompt path: "+ CONTENT_PROMPT_PATH);
        
        
        CONTENT_CHANNEL_PROMPT_PATH = getValue("CONTENT_CHANNEL_PROMPT_PATH");
        logger.info("Content channel prompt path: "+ CONTENT_CHANNEL_PROMPT_PATH);
        
        
        CONTENT_PLAYBACK_PROMPT_PATH = getValue("CONTENT_PLAYBACK_PROMPT_PATH");

        
        GENRE_PROMPT_PATH = getValue("GENRE_PROMPT_PATH");
        logger.info("Genre prompt path: "+ GENRE_PROMPT_PATH);


        TAG_PROMPT_PATH = getValue("TAG_PROMPT_PATH");
        logger.info("Tag prompt path: "+ TAG_PROMPT_PATH);


        ARTIST_PROMPT_PATH = getValue("ARTIST_PROMPT_PATH");
        logger.info("Artist prompt path: "+ ARTIST_PROMPT_PATH);


        BUNDLE_PROMPT_PATH = getValue("BUNDLE_PROMPT_PATH");
        logger.info("Bundle prompt path: "+ BUNDLE_PROMPT_PATH);


        CONTENT_CHART_PROMPT_PATH = getValue("CONTENT_CHART_PROMPT_PATH");
        logger.info("Content chart prompt path: "+ CONTENT_CHART_PROMPT_PATH);


        ALBUM_CHART_PROMPT_PATH = getValue("ALBUM_CHART_PROMPT_PATH");
        logger.info("Album chart prompt path: "+ ALBUM_CHART_PROMPT_PATH);


        ARTIST_CHART_PROMPT_PATH = getValue("ARTIST_CHART_PROMPT_PATH");
        logger.info("Artist chart prompt path: "+ ARTIST_CHART_PROMPT_PATH);

        ALBUM_PICTURE_PATH = getValue("ALBUM_PICTURE_PATH");
        logger.info("Album picture path: "+ ALBUM_PICTURE_PATH);
        
        
        BUNDLE_PICTURE_PATH = getValue("BUNDLE_PICTURE_PATH");
        logger.info("Bundle picture path: "+ BUNDLE_PICTURE_PATH);


        ARTIST_PICTURE_PATH = getValue("ARTIST_PICTURE_PATH");
        logger.info("Artist picture path: "+ ARTIST_PICTURE_PATH);

        ALBUM_PICTURE_MAX_WIDTH = getValueIntCached("ALBUM_PICTURE_MAX_WIDTH");
        logger.info("Album picture max width: "+ALBUM_PICTURE_MAX_WIDTH);

        ALBUM_PICTURE_MAX_HEIGHT = getValueIntCached("ALBUM_PICTURE_MAX_HEIGHT");
        logger.info("Album picture max height: "+ALBUM_PICTURE_MAX_HEIGHT);

        ALBUM_PICTURE_MIN_WIDTH = getValueIntCached("ALBUM_PICTURE_MIN_WIDTH");
        logger.info("Album picture min width: "+ALBUM_PICTURE_MIN_WIDTH);

        ALBUM_PICTURE_MIN_HEIGHT = getValueIntCached("ALBUM_PICTURE_MIN_HEIGHT");
        logger.info("Album picture min height: "+ALBUM_PICTURE_MIN_HEIGHT);

        BUNDLE_PICTURE_MAX_WIDTH = getValueIntCached("BUNDLE_PICTURE_MAX_WIDTH");
        logger.info("Bundle picture max width: " + BUNDLE_PICTURE_MAX_WIDTH);
        
        
        BUNDLE_PICTURE_MAX_HEIGHT = getValueIntCached("BUNDLE_PICTURE_MAX_HEIGHT");
        logger.info("Bundle picture max height: " + BUNDLE_PICTURE_MAX_HEIGHT);
        
        
        BUNDLE_PICTURE_MIN_WIDTH = getValueIntCached("BUNDLE_PICTURE_MIN_WIDTH");
        logger.info("Bundle picture min width: " + BUNDLE_PICTURE_MIN_WIDTH);
        
        
        BUNDLE_PICTURE_MIN_HEIGHT = getValueIntCached("BUNDLE_PICTURE_MIN_HEIGHT");
        logger.info("Bundle picture min height: " + BUNDLE_PICTURE_MIN_HEIGHT);


        ARTIST_PICTURE_MAX_WIDTH = getValueIntCached("ARTIST_PICTURE_MAX_WIDTH");
        logger.info("Artist picture max width: "+ARTIST_PICTURE_MAX_WIDTH);


        ARTIST_PICTURE_MAX_HEIGHT = getValueIntCached("ARTIST_PICTURE_MAX_HEIGHT");
        logger.info("Artist picture max height: "+ARTIST_PICTURE_MAX_HEIGHT);


        ARTIST_PICTURE_MIN_WIDTH = getValueIntCached("ARTIST_PICTURE_MIN_WIDTH");
        logger.info("Artist picture min width: "+ARTIST_PICTURE_MIN_WIDTH);


        ARTIST_PICTURE_MIN_HEIGHT = getValueIntCached("ARTIST_PICTURE_MIN_HEIGHT");
        logger.info("Artist picture min height: "+ARTIST_PICTURE_MIN_HEIGHT);


        CONTENT_PLAYBACK_FILE_PATH = getValue("CONTENT_PLAYBACK_FILE_PATH");
        logger.info("Content playback file path: "+ CONTENT_PLAYBACK_FILE_PATH);


        CONTENT_PREVIEW_FILE_PATH = getValue("CONTENT_PREVIEW_FILE_PATH");
        logger.info("Content preview file path: "+ CONTENT_PREVIEW_FILE_PATH);


        ADVERTISEMENT_FILE_PATH = getValue("ADVERTISEMENT_FILE_PATH");
        logger.info("Advertisement file path: "+ ADVERTISEMENT_FILE_PATH);


        GREETING_FILE_PATH = getValue("GREETING_FILE_PATH");
        logger.info("Greeting file path: "+ GREETING_FILE_PATH);


        MSISDN_REGEX = getValue("MSISDN_REGEX");
        logger.info("MSISDN regex: "+MSISDN_REGEX);

        
        ISRC_CODE_REGEX = getValue("ISRC_CODE_REGEX");
        logger.info("ISRC code regex: "+ISRC_CODE_REGEX);


        KEYPAD_REGEX = getValue("KEYPAD_REGEX");
        logger.info("Keypad regex: "+KEYPAD_REGEX);


        DATE_FORMAT_PATTERN = getValue("DATE_FORMAT_PATTERN");
        DATE_FORMAT = FastDateFormat.getInstance(DATE_FORMAT_PATTERN);
        logger.info("Date format: {}", DATE_FORMAT.getPattern());


        DATETIME_FORMAT_PATTERN = getValue("DATETIME_FORMAT_PATTERN");
        DATETIME_FORMAT = FastDateFormat.getInstance(DATETIME_FORMAT_PATTERN);
        logger.info("Date time format: {}", DATETIME_FORMAT.getPattern());


        TIMESTAMP_FORMAT_PATTERN = getValue("TIMESTAMP_FORMAT_PATTERN");
        TIMESTAMP_FORMAT = FastDateFormat.getInstance(TIMESTAMP_FORMAT_PATTERN);
        logger.info("Timestamp format: {}", TIMESTAMP_FORMAT.getPattern());


        TIME_FORMAT_PATTERN = getValue("TIME_FORMAT_PATTERN");
        TIME_FORMAT = FastDateFormat.getInstance(TIME_FORMAT_PATTERN);
        logger.info("Time format: {}", TIME_FORMAT.getPattern());

        FILE_DATETIME_FORMAT = FastDateFormat.getInstance(FILE_DATETIME_FORMAT_PATTERN);
        
        // For UPS outgoing adapter use only
        UPS_JSON_DATETIME_FORMAT = FastDateFormat.getInstance(UPS_JSON_DATETIME_FORMAT_PATTERN);

        String greetingAutoApproval = getValue("GREETING_AUTO_APPROVAL");
        GREETING_AUTO_APPROVAL = Boolean.parseBoolean(greetingAutoApproval);
        logger.info("Greeting auto approval: "+GREETING_AUTO_APPROVAL);


        String recordedContentAutoApproval = getValue("RECORDED_CONTENT_AUTO_APPROVAL");
        RECORDED_CONTENT_AUTO_APPROVAL = Boolean.parseBoolean(recordedContentAutoApproval);
        logger.info("Recorded content auto approval: "+RECORDED_CONTENT_AUTO_APPROVAL);


        String artistAutoApproval = getValue("ARTIST_AUTO_APPROVAL");
        ARTIST_AUTO_APPROVAL = Boolean.parseBoolean(artistAutoApproval);
        logger.info("Artist auto approval: "+ARTIST_AUTO_APPROVAL);
        
        String artistAutoApprovalTrustedCp = getValue("ARTIST_AUTO_APPROVAL_TRUSTED_CP");
        ARTIST_AUTO_APPROVAL_TRUSTED_CP = Boolean.parseBoolean(artistAutoApprovalTrustedCp);
        logger.info("Artist auto approval trusted CP: "+ARTIST_AUTO_APPROVAL_TRUSTED_CP);
        
        String artistAutoApprovalUntrustedCp = getValue("ARTIST_AUTO_APPROVAL_UNTRUSTED_CP");
        ARTIST_AUTO_APPROVAL_UNTRUSTED_CP = Boolean.parseBoolean(artistAutoApprovalUntrustedCp);
        logger.info("Artist auto approval untrusted CP: "+ARTIST_AUTO_APPROVAL_UNTRUSTED_CP);

        String artistAutoApprovalCm = getValue("ARTIST_AUTO_APPROVAL_CM");
        ARTIST_AUTO_APPROVAL_CM = Boolean.parseBoolean(artistAutoApprovalCm);
        logger.info("Artist auto approval CM: "+ARTIST_AUTO_APPROVAL_CM);
        
        String bundleAutoApproval = getValue("BUNDLE_AUTO_APPROVAL");
        BUNDLE_AUTO_APPROVAL = Boolean.parseBoolean(bundleAutoApproval);
        logger.info("Bundle auto approval: "+BUNDLE_AUTO_APPROVAL);


        String contentAutoApproval = getValue("CONTENT_AUTO_APPROVAL");
        CONTENT_AUTO_APPROVAL = Boolean.parseBoolean(contentAutoApproval);
        logger.info("Content auto approval: "+CONTENT_AUTO_APPROVAL);
        
        
        String contentAutoDraftAsArchive = getValue("CONTENT_AUTO_DRAFT_AS_ARCHIVE");
        CONTENT_AUTO_DRAFT_AS_ARCHIVE = Boolean.parseBoolean(contentAutoDraftAsArchive);
        logger.info("Content auto draft as archive: "+CONTENT_AUTO_DRAFT_AS_ARCHIVE);
        
        
        String contentAutoApprovedAndEdited = getValue("CONTENT_AUTO_DRAFT_AS_ARCHIVE");
        CONTENT_AUTO_APPROVED_AND_EDITED = Boolean.parseBoolean(contentAutoApprovedAndEdited);
        logger.info("Content auto approved and edited: "+ CONTENT_AUTO_APPROVED_AND_EDITED);

        
        MAX_CONTENT_PROVIDER_USERNAME = getValueIntCached("MAX_CONTENT_PROVIDER_USERNAME");
        logger.info("Max content provider username: "+MAX_CONTENT_PROVIDER_USERNAME);

        
        DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT = Integer.parseInt(getValueOrDefault("DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT", "1"));

        
        FILTER_RECORD_LABEL_BY_CPID = getValueIntCached("FILTER_RECORD_LABEL_BY_CPID");
        logger.info("Filter Record Label by CPID: " + FILTER_RECORD_LABEL_BY_CPID);
        
        
        FILTER_ALBUM_BY_CPID = getValueIntCached("FILTER_ALBUM_BY_CPID");
        logger.info("Filter Album by CPID: " + FILTER_ALBUM_BY_CPID);
        
        
        FILTER_ARTIST_BY_CPID = getValueIntCached("FILTER_ARTIST_BY_CPID");
        logger.info("Filter Artist by CPID: " + FILTER_ARTIST_BY_CPID);
        
        
        FILTER_BUNDLE_BY_CPID = getValueIntCached("FILTER_BUNDLE_BY_CPID");
        logger.info("Filter Bundle by CPID: " + FILTER_BUNDLE_BY_CPID);
        
        
        FILTER_CONTENT_BY_CPID = getValueIntCached("FILTER_CONTENT_BY_CPID");
        logger.info("Filter Content by CPID: " + FILTER_CONTENT_BY_CPID);
        
        
        SUPPORTED_AUDIO_FRAME_RATE = getValueIntCached("SUPPORTED_AUDIO_FRAME_RATE");
        logger.info("Supported audio frame rate: " + SUPPORTED_AUDIO_FRAME_RATE);
        
        
        SERVICE_BUNDLE_ID_WHEN_SUBSCRIBE = getValueIntCached("SERVICE_BUNDLE_ID_WHEN_SUBSCRIBE");
        logger.info("Service bundle id when subscribe: " + SERVICE_BUNDLE_ID_WHEN_SUBSCRIBE);
        
        
        SERVICE_BUNDLE_ID_WHEN_BLACKLIST_SUBSCRIPTION = getValueIntCached("SERVICE_BUNDLE_ID_WHEN_BLACKLIST_SUBSCRIPTION");
        logger.info("Service bundle id when blacklist subscription: " + SERVICE_BUNDLE_ID_WHEN_BLACKLIST_SUBSCRIPTION);
        

        SERVICE_BUNDLE_ID_WHEN_TOGGLE_SERVICE_AVAILABILITY = getValueIntCached("SERVICE_BUNDLE_ID_WHEN_TOGGLE_SERVICE_AVAILABILITY");
        logger.info("Service bundle id when toggle service availability: " + SERVICE_BUNDLE_ID_WHEN_TOGGLE_SERVICE_AVAILABILITY);
        
        
        SUPPORTED_AUDIO_CHANNEL = getValueIntCached("SUPPORTED_AUDIO_CHANNEL");
        logger.info("Supported audio channel: " + SUPPORTED_AUDIO_CHANNEL);
        
        
        SUPPORTED_AUDIO_ENCODING = getValue("SUPPORTED_AUDIO_ENCODING");
        SUPPORTED_AUDIO_ENCODING_TYPE_LIST = Arrays.asList(SUPPORTED_AUDIO_ENCODING.split(","));
        
        
        DEFAULT_IVR_CHANNEL_NAME = getValue("DEFAULT_IVR_CHANNEL_NAME");
        logger.info("Default IVR Channel name: "+ DEFAULT_IVR_CHANNEL_NAME);
        
        
        REQUIRED_MUSIC_LABEL_SELECTION_FLAG = getValueIntCached("REQUIRED_MUSIC_LABEL_SELECTION_FLAG");
        logger.info("Required Music Label selection flag: "+ REQUIRED_MUSIC_LABEL_SELECTION_FLAG);
        
        
        SERVICE_BUNDLE_ID_PRIORITY = getValue("SERVICE_BUNDLE_ID_PRIORITY");
        SERVICE_BUNDLE_ID_PRIORITY_LIST = Arrays.asList(SERVICE_BUNDLE_ID_PRIORITY.split(","));
        logger.info("Service bundle id priority list: "+ SERVICE_BUNDLE_ID_PRIORITY_LIST);
        
        GREETING_SMS_LANGUAGE_CODES = getValue("GREETING_SMS_LANGUAGE_CODES");
        logger.info("Greeting SMS Language: "+ GREETING_SMS_LANGUAGE_CODES);
        
        
        SHOW_CONTENT_ID_INPUT_FLAG = getValueIntCached("SHOW_CONTENT_ID_INPUT_FLAG");
        logger.info("Show content ID input flag: {}", SHOW_CONTENT_ID_INPUT_FLAG);
        
        CONTENT_ASSETS_PERM_PATH = getValue("CONTENT_ASSETS_PERM_PATH");
        logger.info("Content assets permanent path: {}", CONTENT_ASSETS_PERM_PATH);
        
        CONTENT_ASSETS_TEMP_PATH = getValue("CONTENT_ASSETS_TEMP_PATH");
        logger.info("Content assets temporary path: {}", CONTENT_ASSETS_TEMP_PATH);
        
        SET_CONTENT_DEFAULT_SUPPORT = getValueBoolCached("SET_CONTENT_DEFAULT_SUPPORT");
        logger.info("Support for Set Content as Default: {}", SET_CONTENT_DEFAULT_SUPPORT);
        
        
        ENABLE_DISABLE_PLAYBACK_RBT_SUPPORT = getValueBoolCached("ENABLE_DISABLE_PLAYBACK_RBT_SUPPORT");
        logger.info("Support for Enable/Disable Playback RBT: {}", ENABLE_DISABLE_PLAYBACK_RBT_SUPPORT);
        
        
        SHOW_CALLER_LIST_TAB = getValueBoolCached("SHOW_CALLER_LIST_TAB");
        logger.info("Show Caller List tab/info: {}", SHOW_CALLER_LIST_TAB);
        
        ALLOW_EDIT_CALLER_LIST_GROUP = getValueBoolCached("ALLOW_EDIT_CALLER_LIST_GROUP");
        logger.info("Allow edit Caller List/Group tab/info: {}", ALLOW_EDIT_CALLER_LIST_GROUP);
        
        
        CONTENT_REJECTION_LANGUAGES = getValue("CONTENT_REJECTION_LANGUAGES");
        logger.info("Content rejection languages: "+ CONTENT_REJECTION_LANGUAGES);
        
        
        EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION = getValue("EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION");
        if (EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION != null && !EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION.trim().isEmpty()) {
        	EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST = Arrays.asList(EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION.split(","));	
        }
        logger.info("Extra language codes for language_translation validation: "+ EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST.toString());
        
        
        CALLER_GROUP_OVERWRITE_VALUE = getValueBoolCached("CALLER_GROUP_OVERWRITE_VALUE");
        logger.info("Caller Group overwrite value: {}", CALLER_GROUP_OVERWRITE_VALUE);
        
        
        CONTENT_UPLOAD_FILTER_ARTIST_BY_CP_FLAG = getValueBoolCached("CONTENT_UPLOAD_FILTER_ARTIST_BY_CP_FLAG");
        logger.info("Content upload filter artist by cp flag: {}", CONTENT_UPLOAD_FILTER_ARTIST_BY_CP_FLAG);
        
        
        REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG = getValueBoolCached("REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG");
        logger.info("Required content preview selection flag: {}", REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG);
    }

    /**
     * <p>Get hot reload integer value from system_parameter.
     * 
     * @param name
     * @return
     * @throws ApiException Either missing system_parameter.name or value related error
     * @throws SQLException
     */
    public static int getValueInt(String name) throws ApiException, SQLException {
    	reloadDbSetting(name);
    	return Integer.parseInt(getValueNumeric(name));
	}
	
    /**
     * <p>Get hot reload long value from system_parameter.
     * 
     * @param name
     * @return
     * @throws ApiException Either missing system_parameter.name or value related error
     * @throws SQLException
     */
    public static long getValueLong(String name) throws ApiException, SQLException {
    	reloadDbSetting(name);
		return Long.parseLong(getValueNumeric(name));
	}
    
    /**
     * <p>Get hot reload boolean value from system_parameter.
     * <p>
     * <p> Returns string argument "true", ignoring case, or "1" as true. Else false.
     * 
     * @param name
     * @return
     * @throws ApiException Either missing system_parameter.name or value related error
     * @throws SQLException
     */
    public static boolean getValueBool(String name) throws ApiException, SQLException {
    	reloadDbSetting(name);
    	String value = getValue(name).trim();
    	if("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
    		return Boolean.parseBoolean(value);
    	}
    	if(NumberUtils.isParsable(value)) {
    		return Integer.parseInt(value) == 1;	
    	}
    	logger.warn("WARNING. Expected boolean format but found value: {} at system para name: {}.", value, name);
    	return false;
	}
    
    /**
     * <p>Get hot reload string value from system_parameter.
     * 
     * @param name
     * @return
     * @throws ApiException Either missing system_parameter.name or value related error
     * @throws SQLException
     */
    public static String getValueStr(String name) throws ApiException, SQLException {
    	reloadDbSetting(name);
    	return getValue(name);
    }
    
    private static int getValueIntCached(String name) throws ApiException, SQLException {
    	return Integer.parseInt(getValueNumeric(name));
	}
    
    private static boolean getValueBoolCached(String name) throws ApiException, SQLException {
    	String value = getValue(name).trim();
    	if(!NumberUtils.isParsable(value)) {
    		return Boolean.parseBoolean(value);
    	}
    	return Integer.parseInt(value) == 1;
	}
    
	private static String getValue(String name) throws ApiException {
    	Optional<String> value = Optional.ofNullable(systemParaMap.get(name))
    		.filter(s -> !s.isEmpty());
    	if(value.isPresent()) {
    		return value.get();
    	} else {
    		logger.error("Missing system parameter name: {}", name);
    		throw new SystemParameterNotExistedException().set(ApiException.Metadata.NAME, name);
    	}
    }
    
	private static String getValueOrDefault(String name, String defaultValue) {
    	return Optional.ofNullable(systemParaMap.get(name))
        		.filter(s -> !s.isEmpty())
        		.orElse(defaultValue);
    }
	
	private static String getValueNumeric(String name) throws ApiException {
		String value = getValue(name).trim();
    	if(!NumberUtils.isParsable(value)) {
    		logger.error("System parameter name: {} should be numeric: {}", name, value);
        	throw new ValueInvalidException().set(ApiException.Metadata.VALUE, name);
        }
    	return value;
	}
	
    private static void reloadDbSetting(String name) throws SQLException {
    	Optional.ofNullable(coreDAO.getSystemParameterMapper().getByName(name)).ifPresent(s -> systemParaMap.put(name, s.getValue()));
    	logger.info("DB setting: {} reloaded. Value now: {}", name, systemParaMap.get(name));
    }
    
    private static void reloadDbSettings() throws SQLException {
    	coreDAO.getSystemParameterMapper().getAll(null, null).forEach(s -> systemParaMap.put(s.getName(), s.getValue()));
    	logger.info("DB settings reloaded");
    }
}
