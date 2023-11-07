package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.recursiveschedule.RecursiveSchedulePart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;

@Mapper
public interface RecursiveSchedulePartMapper {

    public int insertByRecursiveSchedule(RecursiveSchedule recursiveSchedule) throws SQLException;

    public int deleteByRecursiveScheduleId(@Param("recursiveScheduleId") long recursiveScheduleId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
