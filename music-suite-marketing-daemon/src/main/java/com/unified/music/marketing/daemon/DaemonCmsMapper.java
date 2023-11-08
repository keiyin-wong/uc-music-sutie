package com.unified.music.marketing.daemon;

import java.sql.SQLException;

import org.apache.ibatis.annotations.Param;

public interface DaemonCmsMapper {
	
	public int getBlacklistCountByMsisdnAndServiceId( 
			@Param("msisdn") long msisdn, @Param("serviceId") int serviceId
		) throws SQLException;

}
