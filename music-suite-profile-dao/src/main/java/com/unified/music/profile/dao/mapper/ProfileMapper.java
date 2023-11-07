package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.profile.Profile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ProfileMapper {

    public List<Profile> getByLanguageId(@Param("languageId") int languageId) throws SQLException;

    public Profile getByMsisdn(@Param("msisdn") long msisdn) throws SQLException;
    
    public Profile getById(@Param("id") long id) throws SQLException;

    public int insert(Profile profile) throws SQLException;

    public int update(Profile profile) throws SQLException;

    public int deleteByMsisdn(@Param("msisdn") long msisdn) throws SQLException;

    public int archive(Profile profile) throws SQLException;

}
