package com.unified.music.core.dao.mapper;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface AlbumArtistMapper {

    public int insertByAlbum(Album album) throws SQLException;

    public int deleteByAlbumId(@Param("albumId") long albumId) throws SQLException;

    public int deleteByArtistId(@Param("artistId") long artistId) throws SQLException;
    
    public List<AlbumArtist> getByAlbumId(@Param("albumId") Long albumId) throws SQLException;
    
    public List<AlbumArtist> getByArtistId(@Param("artistId") Long artistId) throws SQLException;
    
    public List<AlbumArtist> getByAlbumIdAndArtistId(@Param("albumId") Long albumId, @Param("artistId") Long artistId) throws SQLException;

}
