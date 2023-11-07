package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface RecordedContentMapper {

    public List<RecordedContent> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public RecordedContent getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int insert(RecordedContent recordedContent) throws SQLException;

    public int update(RecordedContent recordedContent) throws SQLException;

    public int approve(RecordedContent recordedContent) throws SQLException;

    public int reject(RecordedContent recordedContent) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

}
