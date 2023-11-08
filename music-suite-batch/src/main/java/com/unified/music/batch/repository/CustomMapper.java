package com.unified.music.batch.repository;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.content.ContentForDuplicateCheck;
import com.unified.music.entities.content.ContentPlayback;

@Mapper
public interface CustomMapper {
	
	public List<Long> getItemIdByBundleIdContentIdAndServiceId(
			@Param("bundleId") long bundleId,
			@Param("contentId") long contentId,
			@Param("serviceId") long serviceId) throws SQLException;
	
	public ContentPlayback getLatestContentPlaybackByContentId(@Param("contentId") long contentId) throws SQLException;
	
	public int updateEditedContent(@Param("editedContent") String editedContent, @Param("contentId") long contentId) throws SQLException;
	
	public ContentForDuplicateCheck getContentForDuplicateCheckByContentNameAndCpId(@Param("name") String name, 
			@Param("cpId") Long cpId) throws SQLException;
	
	public int getLatestUpdatableContentVersion(@Param("contentId") long contentId);
}
