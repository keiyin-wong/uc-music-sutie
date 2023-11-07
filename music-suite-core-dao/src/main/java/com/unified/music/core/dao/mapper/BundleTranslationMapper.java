package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Translation;
import com.unified.music.entities.bundle.Bundle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface BundleTranslationMapper {

    public int insertByBundle(Bundle bundle) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByBundleId(@Param("bundleId") long bundleId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
