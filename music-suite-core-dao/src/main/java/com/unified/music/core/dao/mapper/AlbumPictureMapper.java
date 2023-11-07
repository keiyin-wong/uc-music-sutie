package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Picture;
import com.unified.music.entities.album.Album;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface AlbumPictureMapper {

    public int insertByAlbum(Album album) throws SQLException;
    
    public List<Picture> getByAlbumId(@Param("albumId") long albumId) throws SQLException;

    public int deleteByAlbumId(@Param("albumId") long albumId) throws SQLException;

    public int deleteByAlbumIdAndPictureType(@Param("albumId") long albumId, @Param("pictureType") Picture.PictureType pictureType) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
