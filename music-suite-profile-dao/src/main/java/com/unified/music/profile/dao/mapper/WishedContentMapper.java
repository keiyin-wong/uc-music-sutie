package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.wishedcontent.WishedContent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface WishedContentMapper {

    public List<WishedContent> getByCallerMsisdn(@Param("callerMsisdn") long callerMsisdn) throws SQLException;

    public List<WishedContent> getByCallerMsisdnAndServiceId(@Param("callerMsisdn") long callerMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<WishedContent> getByOwnerProfileMsisdn(@Param("ownerProfileMsisdn") long ownerProfileMsisdn) throws SQLException;

    public List<WishedContent> getByOwnerProfileMsisdnAndServiceId(@Param("ownerProfileMsisdn") long ownerProfileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<WishedContent> getByContentId(@Param("contentId") long contentId) throws SQLException;

    public int insert(WishedContent wishedContent) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteBeforeIntervalInHour(@Param("intervalInHour") int intervalInHour) throws SQLException;

}
