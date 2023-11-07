package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentGenre;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentGenreMapper {

    public int insertByContent(Content content) throws SQLException;

    public ContentGenre getByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteByGenreId(@Param("genreId") long genreId) throws SQLException;

}
