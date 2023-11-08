package com.unified.music.batch.constants;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum ResponseCodes {
	
	// Response codes (Negative means something has failed)

	// Success
	GENERIC_SUCCESS,
	
	// Initialize response code / other info
	INITIALIZE,
	
	// INSERT action
	ALREADY_EXISTED_IN_DB,
	
	// Validation related error
	VALIDATION_GENERIC_FAIL,
	
	EMPTY_ITEM_ID,
	EMPTY_RECORD_LABEL_NAME,
	EMPTY_RECORD_LABEL_NAME_OTHERS,
	EMPTY_CONTENT_NAME,
	EMPTY_CONTENT_NAME_OTHERS,
	EMPTY_ARTIST_NAME,
	EMPTY_ARTIST_NAME_OTHERS,
	EMPTY_ISRC_CODE,
	EMPTY_ALBUM_NAME,
	EMPTY_ALBUM_NAME_OTHERS,
	EMPTY_LANGUAGE_NAME,
	EMPTY_GENRE_NAME,
	EMPTY_CONTENT_SERVICE_PACKAGE_ID,
	EMPTY_CONTENT_FILE_NAME,
	EMPTY_CONTENT_PREVIEW_NAME,
	EMPTY_IVR_PREVIEW_NAME,
	EMPTY_ACTION_CODE,
	EMPTY_MUSIC_SUITE_ID,
	EMPTY_ALBUM_MAIN_ARTIST,
	EMPTY_ALBUM_MAIN_ARTIST_OTHERS,
	EMPTY_CP_NAME,
	
	INVALID_RECORD_LABEL_NAME,
	INVALID_RECORD_LABEL_NAME_OTHERS,
	INVALID_CONTENT_NAME,
	INVALID_CONTENT_NAME_OTHERS,
	INVALID_ARTIST_NAME,
	INVALID_ARTIST_NAME_OTHERS,
	INVALID_ISRC_CODE,
	INVALID_ALBUM_NAME,
	INVALID_ALBUM_NAME_OTHERS,
	INVALID_LANGUAGE_NAME,
	INVALID_GENRE_NAME,
	INVALID_CONTENT_SERVICE_PACKAGE_ID,
	INVALID_CONTENT_FILE_NAME,
	INVALID_CONTENT_PREVIEW_NAME,
	INVALID_UPC_CODE,
	INVALID_RELEASE_YEAR,
	INVALID_ALBUM_ARTIST_IMAGE_EXTENSION,
	INVALID_CONTENT_FILE_NAME_EXTENSION,
	INVALID_CONTENT_PREVIEW_NAME_EXTENSION,
	INVALID_ACTION_CODE,
	INVALID_MUSIC_SUITE_ID,
	INVALID_ALBUM_MAIN_ARTIST,
	INVALID_ALBUM_MAIN_ARTIST_OTHERS,
	INVALID_CP_NAME,
	
	// File not found related
	FILE_NOT_FOUND_CONTENT_FILE_NAME,
	FILE_NOT_FOUND_ALBUM_IMAGE,
	FILE_NOT_FOUND_ARTIST_IMAGE,
	FILE_NOT_FOUND_IVR_PREVIEW,
	FILE_NOT_FOUND_WEB_PREVIEW,
	
	// Configurable. Different from site to site.
	SAME_ARTIST_NAME_WITH_OTHER_CP,
	SAME_ALBUM_NAME_WITH_OTHER_CP,
	SAME_CONTENT_NAME_WITH_OTHER_CP,
	
	// API related error
	INSERT_GENRE_FAILED,
	INSERT_RECORDLABEL_FAILED,
	INSERT_ARTIST_FAILED,
	INSERT_ALBUM_FAILED,
	INSERT_CONTENT_FAILED,
	
	// UPDATE action
	UPDATE_FAILED_GENERIC,
	UPDATE_FAILED_CONTENT_NOT_EXISTED,
	
	UPDATE_FAILED_ENTITIES_CONTENT_ARTIST,
	UPDATE_FAILED_ENTITIES_ALBUM_MAIN_ARTIST,
	UPDATE_FAILED_ENTITIES_ALBUM,
	UPDATE_FAILED_ENTITIES_CONTENT_SERVICE_PACKAGE,
	UPDATE_FAILED_ENTITIES_CONTENT,
	
	UPDATE_FAILED_INVALID_APPROVAL_STATUS,
	
	;
	
	private static final String PATH = "/response_codes.properties";

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private Properties properties;
    
	private Integer code;
	private static Map<Integer, ResponseCodes> codeToEnumMap = new HashMap<>(); 
    
    private void init() {
        if (properties == null) {
        	properties = new Properties();
            try {
                properties.load(ResponseCodes.class.getResourceAsStream(PATH));
            }
            catch (Exception e) {
                logger.error("Unable to load " + PATH + " file from classpath.", e);
                System.exit(1);
            }
        }
        
        code = Integer.parseInt((String)properties.get(this.toString()));
        codeToEnumMap.put(code, this);
    }
	
	public int getCode() {
		if (code == null) {
            init();
        }
        return code;
	}
	
	/**
	 * <p> Get {@code ResponseCodes} from integer code. 
	 * 
	 * @param code
	 * @return
	 */
	public static Optional<ResponseCodes> getEnumFromCode(Integer code) {
		if(code == null) {
			return Optional.empty();
		}
		return Optional.ofNullable(codeToEnumMap.get(code));
	}
}
