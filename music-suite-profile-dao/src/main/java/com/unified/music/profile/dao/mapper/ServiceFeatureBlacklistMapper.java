package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;

@Mapper
public interface ServiceFeatureBlacklistMapper {
	
	/**
	 * 
	 * regardless of featureId given, the count will include feature ID -1 (all features)
	 * 
	 * @param msisdn
	 * @param serviceId
	 * @param featureId
	 * @return
	 * @throws SQLException
	 */
	public int getBlacklistCountByMsisdnServiceIdAndFeatureId(
			@Param("msisdn") Long msisdn,
			@Param("serviceId") Integer serviceId,
			@Param("featureId") Integer featureId) throws SQLException;
	
	public List<ServiceFeatureBlacklist> getByMsisdnServiceIdAndFeatureId(
			@Param("msisdn") Long msisdn,
			@Param("serviceId") Integer serviceId,
			@Param("featureId") Integer featureId) throws SQLException;
	
	public List<ServiceFeatureBlacklist> getByMsisdn(@Param("msisdn") Long msisdn) throws SQLException;
	
	public int insert(ServiceFeatureBlacklist serviceFeatureBlacklist) throws SQLException;
	
	public int update(ServiceFeatureBlacklist serviceFeatureBlacklist) throws SQLException;
	
	public int delete(ServiceFeatureBlacklist serviceFeatureBlacklist) throws SQLException;
	
	public int deleteByServiceIdAndMsisdn(
			@Param("serviceId") Integer serviceId, 
			@Param("msisdn") Long msisdn
			) throws SQLException;

}
