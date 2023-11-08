package com.unified.music.batchmisc.repository;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContentOnShelfMapper {
	public List<Long> getContentIdToOnShelf() throws SQLException;
}
