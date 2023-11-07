package com.unified.music.daemon.task.adhoc_renewal;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AdhocRenewalMapper {
	
	public List<Long> getDownloadedContentIdForRenewalByMsisdn(
			@Param("profileMsisdn") long profileMsisdn, 
			@Param("renewalContentRetryDurationDay") int renewalRetryInterval,
			@Param("isAdhocRenewalImmediateExpiry") Boolean isAdhocRenewalImmediateExpiry) throws SQLException;
	
	public List<Long> getDownloadedBundleIdForRenewalByMsisdn(
			@Param("profileMsisdn") long profileMsisdn, 
			@Param("renewalBundleRetryDurationDay") int renewalRetryInterval,
			@Param("isAdhocRenewalImmediateExpiry") Boolean isAdhocRenewalImmediateExpiry) throws SQLException;
	
	public List<Long> getGreetingIdForRenewalByMsisdn(
			@Param("profileMsisdn") long profileMsisdn, 
			@Param("renewalGreetingRetryDurationDay") int renewalRetryInterval,
			@Param("isAdhocRenewalImmediateExpiry") Boolean isAdhocRenewalImmediateExpiry) throws SQLException;

}
