package com.unified.music.api.validator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.entities.artist.Artist;

public class ArtistApprovalValidator {
	
	private static Logger logger = LoggerFactory.getLogger(ContentApprovalValidator.class);

	public static boolean validateArtistApproval(Artist artist) {
		
		logger.info("Artist to be validated for approval: {}", artist);
		
		List<String> invalidCriteria = new ArrayList<>();
		
		if (artist.getTranslationList() == null || artist.getTranslationList().isEmpty()) {
			invalidCriteria.add("Translation List");
		} else {
        	Collection<String> contentLanguageCodeList = artist.getTranslationList().stream().map(l -> l.getLanguage().getLanguageCode()).collect(Collectors.toList());
	    	Collection<String> validationLanguageCodeList = new ArrayList<>(MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
	    	validationLanguageCodeList.removeAll(contentLanguageCodeList);
	    	if(!validationLanguageCodeList.isEmpty()) {
	    		invalidCriteria.add("Translation List");
	    	}
		}
		
		if (artist.getGenreList() == null || artist.getGenreList().isEmpty()) {
			invalidCriteria.add("Genre List");
		}
		
		logger.info("Artist is invalid for approval due to missing/invalid fields: [{}]", String.join(",", invalidCriteria));
		
		return invalidCriteria.isEmpty();
	}
}
