package com.unified.music.core.dao.mapper;

import com.unified.music.entities.Translation;
import com.unified.music.entities.recordlabel.RecordLabel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface RecordLabelTranslationMapper {

    public int insertByRecordLabel(RecordLabel recordLabel) throws SQLException;

    public int update(Translation translation) throws SQLException;

    public int deleteByRecordLabelId(@Param("recordLabelId") long recordLabelId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
