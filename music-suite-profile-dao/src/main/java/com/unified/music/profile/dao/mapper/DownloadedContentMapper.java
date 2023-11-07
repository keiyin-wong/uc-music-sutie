package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.downloadedcontent.FlatDownloadedContent;

@Mapper
public interface DownloadedContentMapper {

    public List<DownloadedContent> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<DownloadedContent> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<DownloadedContent> getByProfileMsisdnAndServiceIdOnly(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;
    
    public List<DownloadedContent> getGlobalScheduleByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;
    
    public DownloadedContent getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;
    
    public DownloadedContent getByTransactionId(@Param("transactionId") String transactionId) throws SQLException;

    public DownloadedContent getByProfileMsisdnContentIdServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("contentId") long contentId, @Param("serviceId") int serviceId) throws SQLException;

    public List<DownloadedContent> getByContentIdAndServiceId(@Param("contentId") long contentId, @Param("serviceId") int serviceId) throws SQLException;

    public List<DownloadedContent> getByContentIdBundleIdServiceId(@Param("contentId") long contentId, @Param("bundleId") long bundleId, @Param("serviceId") int serviceId) throws SQLException;

    public List<DownloadedContent> getByContentId(@Param("contentId") long contentId) throws SQLException;

    public List<DownloadedContent> getByBundleId(@Param("bundleId") long bundleId) throws SQLException;

    public List<DownloadedContent> getByServiceId(@Param("serviceId") int serviceId) throws SQLException;

    public List<DownloadedContent> getByProfileMsisdnAndBundleId(@Param("profileMsisdn") long profileMsisdn, @Param("bundleId") long bundleId) throws SQLException;
    
    public List<Integer> getDistinctServiceIdByProfileMsisdnAndBundleId(@Param("profileMsisdn") long profileMsisdn, @Param("bundleId") long bundleId) throws SQLException;
    
    public int getArchiveCountByProfileMsisdnAndContentId(@Param("profileMsisdn") long profileMsisdn, @Param("contentId") long contentId ) throws SQLException;
    
    public int getArchiveCountByProfileMsisdnContentIdAndCooldown(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("contentId") long contentId,
    		@Param("cooldown") int cooldown) throws SQLException;

    public int insert(DownloadedContent downloadedContent) throws SQLException;

    public int insertBatch(List<DownloadedContent> downloadedContentList) throws SQLException;

    public int update(DownloadedContent downloadedContent) throws SQLException;

    public int callbackUpdate(DownloadedContent downloadedContent) throws SQLException;

    public int deactivate(DownloadedContent downloadedContent) throws SQLException;

    public int activate(DownloadedContent downloadedContent) throws SQLException;

    public int suspend(DownloadedContent downloadedContent) throws SQLException;
    
    public int updateIfNotNull(DownloadedContent downloadedContent) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int deleteByProfileMsisdnAndBundleId(@Param("profileMsisdn") long profileMsisdn, @Param("bundleId") long bundleId) throws SQLException;

    public int deleteByProfileMsisdnAndContentId(@Param("profileMsisdn") long profileMsisdn, @Param("contentId") long contentId) throws SQLException;
    
    public int deleteArchiveByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;
    
    public int archive(DownloadedContent downloadedContent) throws SQLException;
    
    public List<FlatDownloadedContent> getFlattenDownloadedContentByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId, @Param("includePrayRbt") boolean includePrayRbt) throws SQLException;

}
