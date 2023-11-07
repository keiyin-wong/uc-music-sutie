package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.systemconstants.SystemConstants;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface SystemConstantsMapper {

    public List<SystemConstants> getSystemConstantsByConstantName(
    		@Param("constantName") String constantName) throws SQLException;
    
    public List<SystemConstants> getSystemConstantsByConstantNameAndConstantKey(
    		@Param("constantName") String constantName, @Param("constantKey") String constantKey) throws SQLException;


}
