package com.unified.music.core.dao.mapper;

import com.unified.music.entities.service.Service;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ServiceMapper {

    public List<Service> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Service> getByParentServiceId(@Param("parentServiceId") int parentServiceId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;

    public int countByParentServiceId(@Param("parentServiceId") int parentServiceId) throws SQLException;

    public Service getById(@Param("id") int id) throws SQLException;

    public Service getByCode(@Param("code") String code) throws SQLException;

    public int insert(Service service) throws SQLException;

}
