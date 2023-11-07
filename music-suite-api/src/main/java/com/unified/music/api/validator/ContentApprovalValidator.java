package com.unified.music.api.validator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataNotApprovedException;
import com.unified.music.entities.content.Content;

public class ContentApprovalValidator {
	
	private static Logger logger = LoggerFactory.getLogger(ContentApprovalValidator.class);
	
	public static void validateContentApprovalThrowException(Content content) throws Exception {
		
		List<String> invalidCriteriaDesc = validate(content);
		if (!invalidCriteriaDesc.isEmpty()) {
    		throw new DataNotApprovedException()
	    		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
	    		.set(ApiException.Metadata.ID, content.getId())
	    		.set(ApiException.Metadata.RELATED_ENTITIES, String.join(", ", invalidCriteriaDesc));	
        }
	}

	public static boolean validateContentApproval(Content content) {
		return validate(content).isEmpty();
    }
	
	private static List<String> validate(Content content){
        List<String> invalidCriteriaDesc = new ArrayList<>();
        
    	if (!IsrcCodeValidator.isValidIsrcCode(content.getIsrcCode())) {
        	invalidCriteriaDesc.add("ISRC");
        }

        if (content.getTranslationList() == null || content.getTranslationList().isEmpty()) {
        	invalidCriteriaDesc.add("Translation List");
        } else {
        	// If translation list is not empty, we also need to validate it to the constant: EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST
        	
        	Collection<String> contentLanguageCodeList = content.getTranslationList().stream()
        				.map(l -> l.getLanguage().getLanguageCode()).collect(Collectors.toList());
        	Collection<String> validationLanguageCodeList = new ArrayList<>(MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
        	validationLanguageCodeList.removeAll(contentLanguageCodeList);
        	if(!validationLanguageCodeList.isEmpty()) {
        		invalidCriteriaDesc.add("Translation List");
        	}
        }
        
        if (content.getLanguage() == null) {
        	invalidCriteriaDesc.add("Language");
        }
        
        if (content.getGenreList() == null || content.getGenreList().isEmpty()) {
        	invalidCriteriaDesc.add("Genre");
        }
        
        if (content.getReleaseDate() == null) {
        	invalidCriteriaDesc.add("Release Date");
        }
        
        if (content.getContentServiceList() == null || content.getContentServiceList().isEmpty()) {
        	invalidCriteriaDesc.add("Service List");
        }
        
        if (MusicSuiteConstants.REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG && (content.getContentPreviewList() == null || content.getContentPreviewList().isEmpty())) {
        	invalidCriteriaDesc.add("Preview List");
        }
        
        if (content.getContentPlaybackList() == null || content.getContentPlaybackList().isEmpty()) {
        	invalidCriteriaDesc.add("Playback List");
        }
        
        if (MusicSuiteConstants.REQUIRED_MUSIC_LABEL_SELECTION_FLAG == 1 && content.getRecordLabel() == null) {
        	invalidCriteriaDesc.add("Music Label");
        }
        return invalidCriteriaDesc;
		
	}
}
