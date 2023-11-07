package com.unified.music.core.dao.mapper;

import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.recordlabel.RecordLabel;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentProviderMapper {

    public long getNextId() throws SQLException;

    public List<ContentProvider> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<ContentProvider> getFiltered(
    		@Param("keyword") String keyword, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public int countAll() throws SQLException;
    
    public int countFiltered(@Param("keyword") String keyword) throws SQLException;

    public ContentProvider getById(@Param("id") long id) throws SQLException;

    public ContentProvider getByName(@Param("name") String name) throws SQLException;

    public int insert(ContentProvider contentProvider) throws SQLException;

    public int update(ContentProvider contentProvider) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
