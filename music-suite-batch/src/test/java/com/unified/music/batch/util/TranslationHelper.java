package com.unified.music.batch.util;

import java.util.List;

import com.unified.music.entities.Translation;

public class TranslationHelper {
	
	public static String reduceTranslationList(long languageId, List<Translation> translationList) {
		for(Translation translation : translationList) {
			if(translation.getLanguage().getId().equals(languageId)) {
				return translation.getName();		
			}
		}
		return "no result";
	}
}
