package com.unified.music.api.utils.extractor;

import com.unified.music.entities.Translation;
import com.unified.music.entities.language.Language;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TranslationNamesBatchExtractor {

    public static Map<String, String> convertTranslationNamesStringToMap(String translationNames){

        Map<String, String> translationLanguageIdNameMap = new HashMap<>();

        // https://stackoverflow.com/questions/18893390/splitting-on-comma-outside-quotes
        List<String> translationNamesStringList = 
        		Arrays.asList(translationNames.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"));
        
		/* This regular expression allows commas within double quotes to be inserted into DB without being splitted
		 For example, input is: 
		 	ab, cd, "ef,gh",ij
		 result is: 
		 	a string array of 4 elements, the contents are: [ab, cd, "ef,gh", ij]
		 
		 ,           // Split on comma
			(?=         // Followed by
			   (?:      // Start a non-capture group
			     [^"]*  // 0 or more non-quote characters
			     "      // 1 quote
			     [^"]*  // 0 or more non-quote characters
			     "      // 1 quote
			   )*       // 0 or more repetition of non-capture group (multiple of 2 quotes will be even)
			   [^"]*    // Finally 0 or more non-quotes
			   $        // Till the end  (This is necessary, else every comma will satisfy the condition)
			)
		*/        
        	translationNamesStringList.stream().forEach((String strTranslationName) -> {
        		List<String> splittedTranslationName = Arrays.asList(strTranslationName.trim().split(":",2));

	            String strLanguageId = "";
	
	            try{
	                strLanguageId = splittedTranslationName.get(0).trim();
	            } catch(Exception e){}
	
	            String strName = "";
	
	            try{
	                strName = splittedTranslationName.get(1).trim();
	            	if(strName.startsWith("\"") && strName.endsWith("\"")) {
	            		// Remove the double quotes wrapping the name
	            		strName = strName.substring(1, strName.length() - 1);
	            	}
	            	
	            } catch(Exception e){}
	
	            translationLanguageIdNameMap.put(strLanguageId, strName);

        });

        return translationLanguageIdNameMap;

    }

    public static List<Translation> extractTranslationNames(String translationNames){

        if(translationNames == null || translationNames.isEmpty()){
            return null;
        }
        else {

            Map<String, String> translationLanguageIdNameMap = TranslationNamesBatchExtractor.convertTranslationNamesStringToMap(translationNames);

            return translationLanguageIdNameMap.entrySet().stream().map((Map.Entry<String, String> entry) -> {

                Translation translation = new Translation();

                Language language = new Language();
                language.setId(Long.parseLong(entry.getKey()));

                translation.setLanguage(language);
                translation.setName(entry.getValue());

                return translation;

            }).collect(Collectors.toList());

        }

    }

}
