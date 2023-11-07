package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Picture;
import com.unified.music.entities.artist.Artist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ArtistPictureMapper {

    public int insertByArtist(Artist artist) throws SQLException;
    
    public List<Picture> getByArtistId(@Param("artistId") long artistId) throws SQLException;

    public int deleteByArtistId(@Param("artistId") long artistId) throws SQLException;

    public int deleteByArtistIdAndPictureType(@Param("artistId") long artistId, @Param("pictureType") Picture.PictureType pictureType) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
