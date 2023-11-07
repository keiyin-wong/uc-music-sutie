package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.callerblacklist.CallerBlacklist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface CallerBlacklistMapper {

    public List<CallerBlacklist> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<CallerBlacklist> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;
    
    public List<CallerBlacklist> getByProfileMsisdnCallerMsisdnServiceIdAndEnabled(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("callerMsisdn") long callerMsisdn,
    		@Param("serviceId") int serviceId) 
    				throws SQLException;

    public CallerBlacklist getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int insert(CallerBlacklist callerBlacklist) throws SQLException;

    public int update(CallerBlacklist callerBlacklist) throws SQLException;

    public int enableOrDisable(CallerBlacklist callerBlacklist) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;


}
