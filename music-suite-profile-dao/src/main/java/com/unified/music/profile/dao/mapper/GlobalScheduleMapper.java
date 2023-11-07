package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.globalschedule.GlobalSchedule;

@Mapper
public interface GlobalScheduleMapper {
	
	public List<GlobalSchedule> getAll() throws SQLException;
	
	public List<Long> getAllContentIds() throws SQLException;

	public List<Long> getActiveOnlyGlobalScheduleContent(@Param("profileMsisdn") long profileMsisdn) throws SQLException;
	
	public GlobalSchedule getGlobalScheduleByContentId(@Param("contentId") long contentId) throws SQLException;

	public GlobalSchedule getGlobalScheduleById(@Param("id") long id) throws SQLException;
	
}
