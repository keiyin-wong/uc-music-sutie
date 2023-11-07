package com.unified.music.core.dao.mapper;

import com.unified.music.entities.advertisement.Advertisement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface AdvertisementServiceMapper {

    public int insertByAdvertisement(Advertisement advertisement) throws SQLException;

    public int deleteByAdvertisementId(@Param("advertisementId") long advertisementId) throws SQLException;

}
