package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface DownloadedBundleMapper {
	
	public List<DownloadedBundle> getFiltered(
			@Param("profileMsisdn") long profileMsisdn, 
			@Param("keyword") String keyword,
			@Param("sortByAscOrder") Boolean sortByAscOrder, 
			@Param("limit") Integer limit, 
			@Param("offset") Integer offset,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate
			) throws SQLException;
	
	public int countFiltered(
			@Param("profileMsisdn") long profileMsisdn, 
			@Param("keyword") String keyword,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate
			) throws SQLException;

    public List<DownloadedBundle> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public DownloadedBundle getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public DownloadedBundle getByProfileMsisdnAndBundleId(@Param("profileMsisdn") long profileMsisdn, @Param("bundleId") long bundleId) throws SQLException;

    public DownloadedBundle getByTransactionId(@Param("transactionId") String transactionId) throws SQLException;

    public List<DownloadedBundle> getByBundleId(@Param("bundleId") long bundleId) throws SQLException;

    public int insert(DownloadedBundle downloadedBundle) throws SQLException;

    public int update(DownloadedBundle downloadedBundle) throws SQLException;

    public int callbackUpdate(DownloadedBundle downloadedBundle) throws SQLException;

    public int deactivate(DownloadedBundle downloadedBundle) throws SQLException;

    public int activate(DownloadedBundle downloadedBundle) throws SQLException;

    public int suspend(DownloadedBundle downloadedBundle) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;
    
    public int deleteArchiveByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;
    
    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;    
    
    public int getArchiveCountByProfileMsisdnAndBundleId(@Param("profileMsisdn") long profileMsisdn, @Param("bundleId") long bundleId ) throws SQLException;

    public int getArchiveCountByProfileMsisdnBundleIdAndCooldown(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("bundleId") long bundleId,
    		@Param("cooldown") int cooldown) throws SQLException;
    
    public int archive(DownloadedBundle downloadedBundle) throws SQLException;

}
