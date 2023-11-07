package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentService;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentServiceMapper {

	public List<ContentService> getByContentId(@Param("contentId") Long contentId) throws SQLException;
	
    public int insertByContent(Content content) throws SQLException;

    public int update(ContentService contentService) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
