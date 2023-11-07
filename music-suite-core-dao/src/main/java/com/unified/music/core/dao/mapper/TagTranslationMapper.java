package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Translation;
import com.unified.music.entities.tag.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface TagTranslationMapper {

    public int insertByTag(Tag tag) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByTagId(@Param("tagId") long tagId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
