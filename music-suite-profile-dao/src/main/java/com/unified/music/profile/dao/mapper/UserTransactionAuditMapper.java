package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;

@Mapper
public interface UserTransactionAuditMapper {
	
	public List<UserTransactionAudit> getFiltered(@Param("profileMsisdn") String profileMsisdn, @Param("startDate") String startDate, @Param("endDate") String endDate, @Param("sortByAscOrder") Boolean sortByAscOrder, @Param("limit") Integer limit, @Param("offset") Integer offset, @Param("keyword") String keyword) throws SQLException;
	
	public int countFiltered(@Param("profileMsisdn") String profileMsisdn, @Param("startDate") String startDate, @Param("endDate") String endDate, @Param("keyword") String keyword) throws SQLException;
	
	public long insert(UserTransactionAudit userTransactionAudit);
}
