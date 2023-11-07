package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Prompt;
import com.unified.music.entities.Translation;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.FlatContentTranslation;
import com.unified.music.entities.language.Language;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentTranslationMapper {

    public int insertByContent(Content content) throws SQLException;
    
    public int insertByContentIndividually(
    		@Param("contentId") Long contentId,
    		@Param("language") Language language,
    		@Param("name") String name,
    		@Param("prompt") Prompt prompt
    		) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;
    
    public FlatContentTranslation getAvailableContentNameByContentId(@Param("id") long contentId) throws SQLException;

}
