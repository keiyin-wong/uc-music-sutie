package com.unified.music.core.dao.mapper;

import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface BundleItemMapper {

    public List<BundleItem> getByContentIdAndServiceId(@Param("contentId") long contentId, @Param("serviceId") int serviceId) throws SQLException;

    public List<BundleItem> getByContentId(@Param("contentId") long contentId) throws SQLException;

    public List<BundleItem> getByServiceId(@Param("serviceId") long serviceId) throws SQLException;
    
    public List<BundleItem> getByContentIdBundleIdAndServiceId(@Param("contentId") Long contentId, @Param("bundleId") Long bundleId, @Param("serviceIds") List<Long> serviceIds, @Param("orderByDisplayPosition") Boolean orderByDisplayPosition) throws SQLException;

    public BundleItem getById(@Param("id") long id) throws SQLException;

    public int insertByBundle(Bundle bundle) throws SQLException;

    public int update(BundleItem bundleItem) throws SQLException;
    
    public int resetDisplayPositionAll(@Param("bundleId") long bundleId) throws SQLException;
    
    public int reorder(BundleItem bundleItem) throws SQLException;

    public int deleteByBundleId(@Param("bundleId") long bundleId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;
    
    public int deleteByBundleIdAndNullDisplayPosition(@Param("bundleId") long bundleId) throws SQLException;

}
