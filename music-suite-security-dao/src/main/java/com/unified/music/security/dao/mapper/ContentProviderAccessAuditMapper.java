package com.unified.music.security.dao.mapper;

import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentProviderAccessAuditMapper {

    public int insertByContentProviderAccess(ContentProviderAccess contentProviderAccess) throws SQLException;

    public int deleteByContentProviderAccessId(@Param("contentProviderAccessId") long contentProviderAccessId) throws SQLException;

}
