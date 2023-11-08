package com.unified.music.batch.profile;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CustomMapper {
	
	public List<Long> getMsisdnByBundleIdContentIdAndServiceId(
			@Param("bundleId") Long bundleId,
			@Param("contentId") Long contentId, 
			@Param("serviceId") Long serviceId
			) throws SQLException;

}
