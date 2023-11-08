package com.unified.music.marketing.daemon;

import java.sql.SQLException;
import java.util.Date;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

public interface DaemonUpsMapper {
	
	public String getPackageByMsisdn(@Param("msisdn") String msisdn) throws SQLException;
	
	public Map<String, String> getDsaaProfileByMsisdn(@Param("msisdn") String msisdn) throws SQLException;
	
	public Date getLastTerminatedDateByMsisdn(@Param("msisdn") Long msisdn) throws SQLException;

}
