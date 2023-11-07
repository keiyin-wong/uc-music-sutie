package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.Renewal;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface DownloadedContentRenewalMapper {

    public int insertByDownloadedContent(DownloadedContent downloadedContent) throws SQLException;

    public int callbackUpdate(Renewal renewal) throws SQLException;

    public int deleteByDownloadedContentId(@Param("downloadedContentId") long downloadedContentId) throws SQLException;

    public int getCountByDownloadedContentIdAndTransactionId(@Param("downloadedContentId") long downloadedContentId, @Param("transactionId") String transactionId ) throws SQLException;
    
    public int getCountByDownloadedContentIdAndNullErrorCode(@Param("downloadedContentId") long downloadedContentId ) throws SQLException;
    
    public Renewal getLatestByDownloadedContentId(@Param("downloadedContentId") long downloadedContentId) throws SQLException;
    
    public Renewal getLatestByDownloadedContentIdAndId(@Param("downloadedContentId") long downloadedContentId, @Param("id") long id ) throws SQLException;
    
}
