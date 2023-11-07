package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentTagMapper {

    public int insertByContent(Content content) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteByTagId(@Param("tagId") long tagId) throws SQLException;

}
