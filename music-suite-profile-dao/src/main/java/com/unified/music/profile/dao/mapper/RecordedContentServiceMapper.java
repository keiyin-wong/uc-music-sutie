package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.recordedcontent.RecordedContent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface RecordedContentServiceMapper {

    public int insertByRecordedContent(RecordedContent recordedContent) throws SQLException;

    public int deleteByRecordedContentId(@Param("recordedContentId") long recordedContentId) throws SQLException;

}
