package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.profile.ProfilePasswordHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ProfilePasswordHistoryMapper {

    public int insert(ProfilePasswordHistory profilePasswordHistory) throws SQLException;

    public List<ProfilePasswordHistory> getByMsisdn(@Param("msisdn") long msisdn) throws SQLException;
}
