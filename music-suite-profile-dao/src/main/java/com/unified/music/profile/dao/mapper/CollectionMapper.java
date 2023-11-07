package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.collection.CollectionForPlayback;
import com.unified.music.entities.collection.FlatCollection;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface CollectionMapper {

    public List<Collection> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<Collection> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;
    
    public List<Collection> getFilteredCollection(
    		@Param("profileMsisdn") String profileMsisdn, 
    		@Param("serviceId") int serviceId, 
    		@Param("keyword") String keyword,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset, 
    		@Param("sortByAscOrder") Boolean sortByAscOrder,
    		@Param("startDate") String startDate,
			@Param("endDate") String endDate
    		) throws SQLException;
    
    public int countFilteredCollection(
    		@Param("profileMsisdn") String profileMsisdn, 
    		@Param("serviceId") int serviceId, 
    		@Param("keyword") String keyword,
    		@Param("startDate") String startDate,
			@Param("endDate") String endDate
    		) throws SQLException;
    
    public List<Collection> getByProfileMsisdnServiceIdAndServicePackageId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("servicePackageId") int servicePackageId) throws SQLException; 
    
    public List<CollectionForPlayback> getActiveCollectionOnlyByProfileMsisdnServiceIdAndServicePackageId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId, 
    		@Param("servicePackageId") int servicePackageId,
    		@Param("excludeGlobalSchedule") boolean excludeGlobalSchedule) throws SQLException;
    
    public List<CollectionForPlayback> getActiveCollectionOnlyByProfileMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("excludeGlobalSchedule") boolean excludeGlobalSchedule) throws SQLException;
    
    public List<Collection> getBundleOrNonBundleByProfileMsisdnServiceIdAndServicePackageId(
    		@Param("profileMsisdn") long profileMsisdn,
    		@Param("serviceId") int serviceId,
    		@Param("servicePackageId") int servicePackageId,
    		@Param("bundleOnly") boolean bundleOnly,
    		@Param("bundleId") Long bundleId) throws  SQLException;

    public Collection getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public Collection getByDownloadedContentId(@Param("downloadedContentId") long downloadedContentId) throws SQLException;

    public List<Collection> getByRecordedContentId(@Param("recordedContentId") long recordedContentId) throws SQLException;

    public List<FlatCollection> getFlattenCollectionByServiceIdAndProfileMsisdn(
    		@Param("serviceId") int serviceId, 
    		@Param("profileMsisdn") long profileMsisdn) throws SQLException;
    
    public List<FlatCollection> getCollectionEntryByProfileDownloadedBundleId(
    		@Param("downloadedBundleId") long downloadedBundleId) throws SQLException;
    
    
    public int insert(Collection collection) throws SQLException;

    public int update(Collection collection) throws SQLException;
    
    public int updateIfNotNull(Collection collection) throws SQLException;

    public int enableOrDisable(Collection collection) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int deleteByDownloadedContentId(@Param("downloadedContentId") long downloadedContentId) throws SQLException;

    public int deleteByRecordedContentId(@Param("recordedContentId") long recordedContentId) throws SQLException;

}
