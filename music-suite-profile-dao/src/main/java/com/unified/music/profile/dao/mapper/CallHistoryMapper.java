package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.callhistory.CallHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface CallHistoryMapper {

    public List<CallHistory> getByCallerMsisdn(@Param("callerMsisdn") long callerMsisdn) throws SQLException;

    public List<CallHistory> getByCallerMsisdnAndServiceId(@Param("callerMsisdn") long callerMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public CallHistory getLatestByCallerMsisdnAndServiceId(@Param("callerMsisdn") long callerMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<CallHistory> getByCalleeMsisdn(@Param("calleeMsisdn") long calleeMsisdn) throws SQLException;

    public List<CallHistory> getByCalleeMsisdnAndServiceId(@Param("calleeMsisdn") long calleeMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public CallHistory getLatestByCalleeMsisdnAndServiceId(@Param("calleeMsisdn") long calleeMsisdn, @Param("serviceId") int serviceId) throws SQLException;
    
    public CallHistory getLatestByReferenceId(@Param("referenceId") String referenceId) throws SQLException;

    public List<CallHistory> getByServiceId(@Param("serviceId") int serviceId) throws SQLException;

    public List<CallHistory> getByAdvertisementId(@Param("advertisementId") long advertisementId) throws SQLException;

    public List<CallHistory> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public CallHistory getById(@Param("id") long id) throws SQLException;

    public int insert(CallHistory callHistory) throws SQLException;

    public int update(CallHistory callHistory) throws SQLException;

    public int deleteBeforeIntervalInHour(@Param("intervalInHour") int intervalInHour) throws SQLException;


}
