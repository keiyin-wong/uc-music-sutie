package com.unified.music.core.dao.mapper;

import com.unified.music.entities.bundle.Bundle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface BundleMapper {

    public long getNextId() throws SQLException;

    public List<Bundle> getAll(
    		@Param("contentProviderId") Integer contentProviderId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public List<Bundle> getByContentProviderId(
    		@Param("contentProviderId") long contentProviderId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Bundle> getFiltered(
    		@Param("approvalStatus") Bundle.ApprovalStatus approvalStatus,
    		@Param("keyword") String keyword,
    		@Param("publishedOnly") Boolean publishedOnly, 
    		@Param("bundleIdsToExclude") List<Long> bundleIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public int countAll(@Param("contentProviderId") Integer contentProviderId) throws SQLException;

    public int countByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;
    
    public int countFiltered(
    		@Param("approvalStatus") Bundle.ApprovalStatus approvalStatus, 
    		@Param("keyword") String keyword, 
    		@Param("publishedOnly") Boolean publishedOnly,
    		@Param("bundleIdsToExclude") List<Long> bundleIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId
    		) throws SQLException;

    public Bundle getById(@Param("id") long id) throws SQLException;
    
    public Bundle getAdditionalRecordLabelIdColumnById(@Param("id") long id) throws SQLException;

    public Bundle getByName(@Param("name") String name) throws SQLException;
    
    
    public List<Bundle> getByCuratedListId(
    		@Param("curatedListId") long curatedListId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public int countGetByCuratedListId(@Param("curatedListId") long curatedListId) throws SQLException;
    

    public int insert(Bundle bundle) throws SQLException;

    public int update(Bundle bundle) throws SQLException;

    public int reorder(Bundle bundle) throws SQLException;

    public int approve(Bundle bundle) throws SQLException;

    public int reject(Bundle bundle) throws SQLException;
    
    public int offShelf(@Param("id") long id, @Param("username") String username) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

    public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

}
