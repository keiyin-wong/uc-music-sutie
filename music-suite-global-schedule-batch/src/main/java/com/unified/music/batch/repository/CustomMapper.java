package com.unified.music.batch.repository;

import java.sql.SQLException;

import org.apache.ibatis.annotations.Mapper;

import com.unified.music.entities.globalschedule.GlobalScheduleDetails;

@Mapper
public interface CustomMapper {
	
	public int insertGlobalScheduleDetails(GlobalScheduleDetails gsd) throws SQLException;
}
