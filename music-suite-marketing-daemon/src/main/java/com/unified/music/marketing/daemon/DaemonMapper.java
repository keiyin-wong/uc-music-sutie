package com.unified.music.marketing.daemon;

import java.sql.SQLException;
import java.util.Date;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DaemonMapper {
	
	public String getSystemParaValue(@Param("name") String paramKey) throws SQLException;
	
	public int getSubscriptionCountByMsisdnAndServiceId( 
			@Param("msisdn") long msisdn, @Param("serviceId") int serviceId
		) throws SQLException;
	
	public Date getLastestDownloadedArchivedDate( @Param("msisdn") long msisdn ) throws SQLException;
	

}
