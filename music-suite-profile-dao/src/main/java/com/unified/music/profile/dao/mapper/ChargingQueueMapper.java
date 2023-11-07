package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.chargingqueue.ChargingQueue;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ChargingQueueMapper {

    public ChargingQueue getByProfileMsisdnAndTransactionId(@Param("profileMsisdn") long profileMsisdn, @Param("transactionId") String transactionId) throws SQLException;

    public ChargingQueue getByProfileMsisdnActionCodeAndDownloadedId(@Param("profileMsisdn") long profileMsisdn, 
    		@Param("actionCode") int actionCode,  @Param("downloadedContentId") Long downloadedContentId,
    		@Param("downloadedBundleId") Long downloadedBundleId, @Param("greetingId") Long greetingId);
    
    public int insert(ChargingQueue chargingQueue) throws SQLException;
    
    public int updateReservedByMsisdn(ChargingQueue chargingQueue) throws SQLException;

    public int markAsSuccess(ChargingQueue chargingQueue) throws SQLException;

    public int markAsFailed(ChargingQueue chargingQueue) throws SQLException;

    public int deleteByProfileMsisdnAndTransactionId(@Param("profileMsisdn") long profileMsisdn, @Param("transactionId") String transactionId) throws SQLException;

    
    public int getCountByProfileMsisdnActionCodeAndDownloadedId(@Param("profileMsisdn") long profileMsisdn, 
    		@Param("actionCode") int actionCode, @Param("downloadedContentId") Long downloadedContentId, @Param("downloadedBundleId") Long downloadedBundleId);
    
}
