package com.unified.music.core.dao.mapper;

import com.unified.music.entities.systemparameter.SystemParameter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface SystemParameterMapper {

    public List<SystemParameter> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<SystemParameter> getFiltered(
    		@Param("keyword") String keyword, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public int countAll() throws SQLException;
    
    public int countFiltered(@Param("keyword") String keyword) throws SQLException;

    public SystemParameter getById(@Param("id") int id) throws SQLException;

    public SystemParameter getByName(@Param("name") String name) throws SQLException;
    
    public SystemParameter getByNameWithCache(@Param("name") String name) throws SQLException;

    public int update(SystemParameter systemParameter) throws SQLException;
}
