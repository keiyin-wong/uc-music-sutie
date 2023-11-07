package com.unified.music.core.dao.mapper;

import com.unified.music.entities.artist.Artist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ArtistGenreMapper {

    public int insertByArtist(Artist artist) throws SQLException;

    public int deleteByArtistId(@Param("artistId") long artistId) throws SQLException;

    public int deleteByGenreId(@Param("genreId") long genreId) throws SQLException;

}
