package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.TranslationDefaultLanguageException;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.entities.language.Language;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TranslationNamesValidator {

    @Autowired
    LanguageMapper languageMapper;

    public void validateTranslationNames(String translationNames){

       Map<String, String> translationLanguageIdNameMap = TranslationNamesBatchExtractor.convertTranslationNamesStringToMap(translationNames);

        translationLanguageIdNameMap.entrySet().stream().forEach(entry -> {

            try {


                long languageId;

                try {
                    languageId = Long.parseLong(entry.getKey());
                } catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                            .set(ApiException.Metadata.ID, entry.getKey());
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                Language language = languageMapper.getById(languageId);

                if(language == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                            .set(ApiException.Metadata.ID, languageId);
                }

//                if(language.getId() == MusicSuiteConstants.DEFAULT_LANGUAGE.getId()){
//                    throw new TranslationDefaultLanguageException()
//                            .set(ApiException.Metadata.ID, language.getId());
//                }

                  // Commented to allow record label translation names to have empty string,
                  // so that it can be deleted
//                if(entry.getValue() == null || entry.getValue().isEmpty()){
//                    throw new NameInvalidException()
//                            .set(ApiException.Metadata.VALUE, entry.getValue());
//                }


            }
            catch(Exception e){
                throw new RuntimeException(e);
            }

        });

    }

}
