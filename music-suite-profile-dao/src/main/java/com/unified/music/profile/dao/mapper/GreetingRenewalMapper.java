package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.Renewal;
import com.unified.music.entities.greeting.Greeting;

@Mapper
public interface GreetingRenewalMapper {
	
    public int insertByGreeting(Greeting greeting) throws SQLException;

    public int callbackUpdate(Renewal renewal) throws SQLException;

    public int deleteByGreetingId(@Param("greetingId") long greetingId) throws SQLException;
    
    public List<Renewal> getByGreetingId(@Param("greetingId") Long greetingId) throws SQLException;

}
