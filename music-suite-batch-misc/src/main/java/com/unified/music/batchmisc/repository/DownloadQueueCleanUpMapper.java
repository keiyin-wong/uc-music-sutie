package com.unified.music.batchmisc.repository;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.downloadqueue.DownloadQueue;

@Mapper
public interface DownloadQueueCleanUpMapper {
	public List<DownloadQueue> getDownloadQueueToBePurged(@Param("purgeRangeBeforeSeconds") Long purgeRangeBeforeSeconds) throws SQLException;
	
	public int deleteDownloadQueueById(@Param("id") Long id) throws SQLException;
	
	public List<ChargingQueue> getChargingQueueByProfileMsisdnAndContentId(@Param("profileMsisdn") Long profileMsisdn, @Param("contentId") Long contentId) throws SQLException;
}
