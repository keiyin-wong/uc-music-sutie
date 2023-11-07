package com.unified.music.core.dao.mapper;

import java.sql.SQLException;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.FlatAlbumTranslation;

@Mapper
public interface AlbumTranslationMapper {

    public int insertByAlbum(Album album) throws SQLException;

    public int update(Translation translation) throws SQLException;
    
    public int resetDisplayOrderByLanguageId(@Param("languageId") long languageId) throws SQLException;
    
    public int reorderByLanguageId(@Param("albumId") long albumId, @Param("languageId") long languageId, @Param("displayOrder") long displayOrder) throws SQLException;

    public int deleteByAlbumId(@Param("albumId") long albumId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;
    
    public FlatAlbumTranslation getAvailableAlbumNameByAlbumId(@Param("id") long albumId) throws SQLException;

}
