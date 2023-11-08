package com.unified.music.pricing.common;

import java.sql.SQLException;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommonMapper {
	
	public String getSystemParaValue(String systemParaName) throws SQLException;
	
}
