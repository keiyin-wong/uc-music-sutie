package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Chart;
import com.unified.music.entities.album.Album;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface AlbumChartTranslationMapper {

    public int insertByAlbumChart(Chart<Album> albumChart) throws SQLException;

    public int deleteByAlbumChartId(@Param("albumChartId") long albumChartId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
