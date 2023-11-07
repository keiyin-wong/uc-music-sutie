package com.unified.music.core.dao.mapper;

import com.unified.music.entities.language.Language;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface LanguageMapper {

    public long getNextId() throws SQLException;

    public List<Language> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;

    public Language getById(@Param("id") long id) throws SQLException;

    public Language getByLanguageCodeAndCountryCode(@Param("languageCode") String languageCode, @Param("countryCode") String countryCode) throws SQLException;

    public int insert(Language language) throws SQLException;

    public int update(Language language) throws SQLException;

}
