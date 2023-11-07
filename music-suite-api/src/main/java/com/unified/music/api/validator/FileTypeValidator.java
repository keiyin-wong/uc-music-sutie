package com.unified.music.api.validator;

import java.util.List;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.FileTypeInvalidException;

public class FileTypeValidator {

    public static void validatePromptFile(String promptFileType) throws ApiException {
    	validateFileType(MusicSuiteConstants.PROMPT_FILE_TYPE_LIST, promptFileType);
    }

    public static void validatePictureType(String pictureFileType) throws ApiException {
    	validateFileType(MusicSuiteConstants.PICTURE_FILE_TYPE_LIST, pictureFileType);
    }

    public static void validateContentPlaybackFileType(String contentPlaybackFileType) throws ApiException {
    	validateFileType(MusicSuiteConstants.CONTENT_PLAYBACK_FILE_TYPE_LIST, contentPlaybackFileType);
    }

    public static void validateContentPreviewFileType(String contentPreviewFileType) throws ApiException {
    	validateFileType(MusicSuiteConstants.CONTENT_PREVIEW_FILE_TYPE_LIST, contentPreviewFileType);
    }


    public static void validateAdvertisementFileType(String advertisementFileType) throws ApiException {
    	validateFileType(MusicSuiteConstants.ADVERTISEMENT_FILE_TYPE_LIST, advertisementFileType);
    }


    public static void validateGreetingFileType(String greetingFileType) throws Exception {
    	validateFileType(MusicSuiteConstants.GREETING_FILE_TYPE_LIST, greetingFileType);
    }
    
	private static void validateFileType(List<String> validFileTypeList, String inputFileType) throws ApiException {
		if(inputFileType != null && !inputFileType.isEmpty()){
        	if(validFileTypeList.stream().noneMatch(fileType -> fileType.equalsIgnoreCase(inputFileType))) {
        		throw new FileTypeInvalidException()
                .set(ApiException.Metadata.VALUE, inputFileType)
                .set(ApiException.Metadata.VALID_VALUES, validFileTypeList);
        	}
        }
        else {
            throw new FileTypeInvalidException()
                    .set(ApiException.Metadata.VALUE, inputFileType)
                    .set(ApiException.Metadata.VALID_VALUES, validFileTypeList);
        }
	}
}
