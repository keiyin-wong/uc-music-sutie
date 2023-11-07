package com.unified.music.core.dao.mapper;

import com.unified.music.entities.album.Album;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface AlbumGenreMapper {

    public int insertByAlbum(Album album) throws SQLException;

    public int deleteByAlbumId(@Param("albumId") long albumId) throws SQLException;

    public int deleteByGenreId(@Param("genreId") long genreId) throws SQLException;

}
