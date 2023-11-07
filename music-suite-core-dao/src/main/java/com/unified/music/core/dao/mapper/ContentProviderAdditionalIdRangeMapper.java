package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.contentprovider.ContentProviderAdditionalIdRange;

@Mapper
public interface ContentProviderAdditionalIdRangeMapper {
	
	public List<ContentProviderAdditionalIdRange> getAll() throws SQLException;
	
	public int insertByContentProvider(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange) throws SQLException;

	public List<ContentProviderAdditionalIdRange> getByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

	public int countExistingIdRange(@Param("contentProviderId") long contentProviderId, @Param("contentIdMin") long contentIdMin, @Param("contentIdMax") long contentIdMax) throws SQLException;
	
	public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;
}
