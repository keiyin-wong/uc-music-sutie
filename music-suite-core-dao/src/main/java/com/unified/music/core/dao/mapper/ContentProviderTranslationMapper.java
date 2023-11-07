package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Translation;
import com.unified.music.entities.contentprovider.ContentProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface ContentProviderTranslationMapper {

    public int insertByContentProvider(ContentProvider contentProvider) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
