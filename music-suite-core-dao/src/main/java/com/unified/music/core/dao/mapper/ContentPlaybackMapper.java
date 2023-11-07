package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentPlayback;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentPlaybackMapper {

    public int insertByContent(Content content) throws SQLException;
    
    public ContentPlayback getByContentId(@Param("contentId") long contentId) throws SQLException;

    public int update(ContentPlayback contentPlayback) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
