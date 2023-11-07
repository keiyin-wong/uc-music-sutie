package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.greeting.Greeting;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface GreetingMapper {

	public List<Greeting> getFiltered(
			@Param("approvalStatus") Greeting.ApprovalStatus approvalStatus,
			@Param("serviceId") Integer serviceId,
			@Param("keyword") String keyword,
			@Param("msisdn") Long msisdn,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate,
			@Param("sortByAscOrder") Boolean sortByAscOrder,
			@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
			) throws SQLException;
	
    public int countFiltered(
    		@Param("approvalStatus") Greeting.ApprovalStatus approvalStatus,
    		@Param("serviceId") Integer serviceId,
    		@Param("keyword") String keyword,
    		@Param("msisdn") Long msisdn,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate
    		) throws SQLException;
    
    public List<Greeting> getAllByProfileMsisdnServiceIdOrApprovalStatus(
    		@Param("profileMsisdn") Long profileMsisdn,
    		@Param("serviceId") Integer serviceId,
    		@Param("approvalStatus") Greeting.ApprovalStatus approvalStatus
    		) throws SQLException;
    
    public Greeting getLatestByProfileMsisdnServiceIdOrApprovalStatus(@Param("profileMsisdn") Long profileMsisdn,
    		@Param("serviceId") Integer serviceId, @Param("approvalStatus") Greeting.ApprovalStatus approvalStatus) throws SQLException;
    
    public Greeting getOldestByProfileMsisdnServiceIdOrApprovalStatus(@Param("profileMsisdn") Long profileMsisdn,
    		@Param("serviceId") Integer serviceId, @Param("approvalStatus") Greeting.ApprovalStatus approvalStatus) throws SQLException;
    
    public List<Greeting> getByProfileMsisdnServiceIdAndApprovalStatus(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("approvalStatus") int approvalStatus) throws SQLException;    
    
    public List<Greeting> getActiveOnlyByProfileMsisdnServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId) throws SQLException;
    
    public Greeting getByTransactionId(@Param("transactionId") String transactionId) throws SQLException;
    
    public Greeting getById(@Param("id") Long id) throws SQLException;
    
    public int countAll() throws SQLException;
    
    public int countFilteredForAPI(
    		@Param("profileMsisdn") Long profileMsisdn,
    		@Param("serviceId") Integer serviceId,
    		@Param("approvalStatus") Greeting.ApprovalStatus approvalStatus
    		) throws SQLException;

    public int insert(Greeting greeting) throws SQLException;

    public int approve(Greeting greeting) throws SQLException;

    public int reject(Greeting greeting) throws SQLException;
    
    public int updateMsisdn(Greeting greeting) throws SQLException;
    
    public int updateChargingFailedStatusById(@Param("id") Long id) throws SQLException;

    public int enableOrDisable(Greeting greeting) throws SQLException;
    
    public int deactivate(Greeting greeting) throws SQLException;
    
    public int activate(Greeting greeting) throws SQLException;
    
    public int suspend(Greeting greeting) throws SQLException;
    
    public int callbackUpdate(Greeting greeting) throws SQLException;
    
    public int refreshForStepdown(Greeting greeting) throws SQLException;
    
    public int updateRenewalInfoInGreeting(Greeting greeting) throws SQLException;
    
    public int deleteById(@Param("id") Long id) throws SQLException;
    
    public int deleteByProfileMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId) throws SQLException;

    // Archived operations here
    public int archive(Greeting greeting) throws SQLException;

}
