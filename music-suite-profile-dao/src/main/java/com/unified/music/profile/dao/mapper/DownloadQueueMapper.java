package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.downloadqueue.DownloadQueue;

@Mapper
public interface DownloadQueueMapper {

	public DownloadQueue getById(@Param("id") long id) throws SQLException;
	
	public List<DownloadQueue> getByMsisdn(@Param("msisdn") long msisdn) throws SQLException;
	
	public List<DownloadQueue> getByMsisdnReferenceIdAndRecordStatus(
			@Param("msisdn") long msisdn, 
			@Param("referenceId") String refererenceId, 
			@Param("recordStatus") int recordStatus) throws SQLException;
   
	public List<DownloadQueue> getByMsisdnContentIdAndRecordStatus(
			@Param("msisdn") long msisdn, 
			@Param("contentId") long contentId, 
			@Param("recordStatus") int recordStatus) throws SQLException;
	
	public List<DownloadQueue> getByMsisdnBundleIdAndRecordStatus(
			@Param("msisdn") long msisdn, 
			@Param("bundleId") long contentId, 
			@Param("recordStatus") int recordStatus) throws SQLException;
   
	
    public List<DownloadQueue> getDownloadQueueByMsisdnServiceCodeAndRecordStatus(
    		@Param("msisdn") long msisdn,
    		@Param("serviceCode") String serviceCode,
    		@Param("recordStatus") int recordStatus) throws SQLException;
    
    public int updateDownloadQueueStatusById(
    		@Param("id") long id, 
    		@Param("recordStatus") int recordStatus) throws SQLException; 
    
    public int insert(DownloadQueue downloadQueue) throws SQLException;
    
    public int updateReservedByMsisdn(DownloadQueue downloadQueue) throws SQLException;

}
