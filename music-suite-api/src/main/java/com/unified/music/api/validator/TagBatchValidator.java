package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.core.dao.mapper.TagMapper;
import com.unified.music.entities.tag.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class TagBatchValidator {

    @Autowired
    TagMapper tagMapper;

    public void validateIds(String tagIds){

        List<String> tagIdStringList = Arrays.asList(tagIds.split(","));

        tagIdStringList.stream().forEach((String strTagId) -> {

            try {

                long tagId;

                try {
                    tagId = Long.parseLong(strTagId);
                }
                catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName())
                            .set(ApiException.Metadata.ID, strTagId);
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                Tag tag = tagMapper.getById(tagId);

                if(tag == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName())
                            .set(ApiException.Metadata.ID, tagId);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }


    public void validateNames(String tagNames){

        List<String> tagNamesStringList = Arrays.asList(tagNames.split(","));

        tagNamesStringList.stream().forEach((String strTagName) -> {

            try {

                if(strTagName == null || strTagName.isEmpty()){
                    throw new NameInvalidException()
                            .set(ApiException.Metadata.VALUE, strTagName);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
