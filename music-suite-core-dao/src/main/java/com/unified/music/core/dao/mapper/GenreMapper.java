package com.unified.music.core.dao.mapper;

import com.unified.music.entities.genre.Genre;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface GenreMapper {

    public long getNextId() throws SQLException;

    public List<Genre> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<Genre> getAllByLanguageId(@Param("languageId") Long languageId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Genre> getByParentGenreId(@Param("parentGenreId") long parentGenreId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;
    
    public int countAllByLanguageId(@Param("languageId") Long languageId) throws SQLException;
    
    public int countByParentGenreId(@Param("parentGenreId") long parentGenreId) throws SQLException;

    public Genre getById(@Param("id") long id) throws SQLException;

    public Genre getByName(@Param("name") String name) throws SQLException;

    public int insert(Genre genre) throws SQLException;

    public int update(Genre genre) throws SQLException;

    public int reorder(Genre genre) throws SQLException;

    public int unassignParentGenre(Genre parentGenre) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;

    public int resetParentGenreIdAll() throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
