package com.unified.music.security.dao.mapper;

import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentProviderAccessMapper {
	
	@Deprecated
	public ContentProviderAccess getObjectByUsername(@Param("username") String username) throws SQLException;

    public ContentProviderAccess getByUsername(@Param("username") String username) throws SQLException;

    public List<ContentProviderAccess> getByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;
    
    public List<ContentProviderAccess> getByContentProviderList() throws SQLException;

    public int insert(ContentProviderAccess contentProviderAccess) throws SQLException;

    public int deleteByUsername(@Param("username") String username) throws SQLException;

}
