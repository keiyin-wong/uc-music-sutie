package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Chart;
import com.unified.music.entities.content.Content;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentChartTranslationMapper {

    public int insertByContentChart(Chart<Content> contentChart) throws SQLException;

    public int deleteByContentChartId(@Param("contentChartId") long contentChartId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
