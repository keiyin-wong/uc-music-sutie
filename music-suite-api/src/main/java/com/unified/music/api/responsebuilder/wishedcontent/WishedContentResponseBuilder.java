package com.unified.music.api.responsebuilder.wishedcontent;

import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.wishedcontent.WishedContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WishedContentResponseBuilder {

    @Autowired
    ContentMapper contentMapper;

    public WishedContent build(WishedContent wishedContent) throws Exception {

        if(wishedContent != null){

            Content content = contentMapper.getById(wishedContent.getContentId());

            if(content != null){
                wishedContent.setContent(content);
            }

        }

        return wishedContent;

    }

}
