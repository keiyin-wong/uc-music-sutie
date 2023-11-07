package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentStream;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentStreamMapper {

    public int insertByContent(Content content) throws SQLException;

    public int update(ContentStream contentStream) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
