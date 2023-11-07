package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Translation;
import com.unified.music.entities.genre.Genre;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface GenreTranslationMapper {
	
	public int insert(@Param("genreId") Long genreId, @Param("languageId") long languageId, @Param("name") String name, @Param("promptFile") String promptFile) throws SQLException;

    public int insertByGenre(Genre genre) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByGenreId(@Param("genreId") long genreId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
