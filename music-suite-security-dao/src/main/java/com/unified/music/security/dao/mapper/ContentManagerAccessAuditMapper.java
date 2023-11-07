package com.unified.music.security.dao.mapper;

import com.unified.music.entities.contentmanageraccess.ContentManagerAccess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentManagerAccessAuditMapper {

    public int insertByContentManagerAccess(ContentManagerAccess contentManagerAccess) throws SQLException;

    public int deleteByContentManagerAccessId(@Param("contentManagerAccessId") long contentManagerAccessId) throws SQLException;

}
