package com.unified.music.core.dao.mapper;

import java.sql.SQLException;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.Translation;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.artist.FlatArtistTranslation;

@Mapper
public interface ArtistTranslationMapper {

	public int insertByArtist(Artist artist) throws SQLException;

	public int update(Translation translation) throws SQLException;

	public int resetDisplayOrderByLanguageId(@Param("languageId") long languageId) throws SQLException;

	public int reorderByLanguageId(@Param("artistId") long artistId, @Param("languageId") long languageId,
			@Param("displayOrder") long displayOrder) throws SQLException;

	public int deleteByArtistId(@Param("artistId") long artistId) throws SQLException;

	public int deleteById(@Param("id") long id) throws SQLException;

	public FlatArtistTranslation getAvailableArtistNameByArtistId(@Param("id") long artistId) throws SQLException;

}
