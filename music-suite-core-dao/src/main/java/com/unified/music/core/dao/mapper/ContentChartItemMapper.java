package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Chart;
import com.unified.music.entities.content.Content;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentChartItemMapper {

    public int insertByContentChart(Chart<Content> contentChart) throws SQLException;

    public int deleteByContentChartId(@Param("contentChartId") long contentChartId) throws SQLException;

}
