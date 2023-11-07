package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.Renewal;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface DownloadedBundleRenewalMapper {

    public int insertByDownloadedBundle(DownloadedBundle downloadedBundle) throws SQLException;

    public int callbackUpdate(Renewal renewal) throws SQLException;

    public int deleteByDownloadedBundleId(@Param("downloadedBundleId") long downloadedBundleId) throws SQLException;

}
