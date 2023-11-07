package com.unified.music.security.dao.mapper;

import com.unified.music.entities.contentmanageraccess.ContentManagerAccess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentManagerAccessMapper {

    public ContentManagerAccess getByUsername(@Param("username") String username) throws SQLException;

    public int insert(ContentManagerAccess contentManagerAccess) throws SQLException;

    public int deleteByUsername(@Param("username") String username) throws SQLException;

}
