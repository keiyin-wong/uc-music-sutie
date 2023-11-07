package com.unified.music.core.dao.mapper;

import com.unified.music.entities.tag.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface TagMapper {

    public long getNextId() throws SQLException;

    public List<Tag> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;

    public Tag getById(@Param("id") long id) throws SQLException;

    public Tag getByName(@Param("name") String name) throws SQLException;

    public int insert(Tag tag) throws SQLException;

    public int update(Tag tag) throws SQLException;

    public int reorder(Tag tag) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
