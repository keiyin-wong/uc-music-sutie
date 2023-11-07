package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Chart;
import com.unified.music.entities.content.Content;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentChartMapper {

    public long getNextId() throws SQLException;

    public List<Chart<Content>> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;

    public Chart<Content> getById(@Param("id") long id) throws SQLException;

    public int insert(Chart<Content> contentChart) throws SQLException;

    public int update(Chart<Content> contentChart) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
