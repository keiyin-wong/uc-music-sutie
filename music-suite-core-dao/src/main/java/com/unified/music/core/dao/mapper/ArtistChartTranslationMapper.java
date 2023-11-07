package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Chart;
import com.unified.music.entities.artist.Artist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ArtistChartTranslationMapper {

    public int insertByArtistChart(Chart<Artist> artistChart) throws SQLException;

    public int deleteByArtistChartId(@Param("artistChartId") long artistChartId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
