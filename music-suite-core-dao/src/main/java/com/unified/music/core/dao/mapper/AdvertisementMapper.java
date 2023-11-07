package com.unified.music.core.dao.mapper;

import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface AdvertisementMapper {

    public long getNextId() throws SQLException;

    public List<Advertisement> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public Advertisement getRandomValidAds(@Param("offset") Integer offset) throws SQLException;

    public List<Advertisement> getByContentProviderId(@Param("contentProviderId") long contentProviderId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Advertisement> getByLinkedBundleId(@Param("linkedBundleId") long linkedBundleId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Advertisement> getByLinkedContentId(@Param("linkedContentId") long linkedContentId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Advertisement> getByLinkedBundleIdAndLinkedContentId(@Param("linkedBundleId") long linkedBundleId, @Param("linkedContentId") long linkedContentId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Advertisement> getByTargetLanguageId(@Param("targetLanguageId") int targetLanguageId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;
    
    public int countAllValid() throws SQLException;

    public int countByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

    public int countByLinkedBundleId(@Param("linkedBundleId") long linkedBundleId) throws SQLException;

    public int countByLinkedContentId(@Param("linkedContentId") long linkedContentId) throws SQLException;

    public int countByLinkedBundleIdAndLinkedContentId(@Param("linkedBundleId") long linkedBundleId, @Param("linkedContentId") long linkedContentId) throws SQLException;

    public int countByTargetLanguageId(@Param("targetLanguageId") int targetLanguageId) throws SQLException;

    public Advertisement getById(@Param("id") long id) throws SQLException;

    public int insert(Advertisement advertisement) throws SQLException;

    public int update(Advertisement advertisement) throws SQLException;

    public int unassignBundle(Bundle bundle) throws SQLException;

    public int unassignContent(Content content) throws SQLException;

    public int approve(Advertisement advertisement) throws SQLException;

    public int reject(Advertisement advertisement) throws SQLException;

    public int enableOrDisable(Advertisement advertisement) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

    public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

}
