package com.unified.album.miner.dao.report;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.unified.album.miner.model.report.ContentTransactionSummaryFlat;
import com.unified.album.miner.model.report.MiningResult;

/**
*/
@Repository
@Transactional("reportTransactionManager")
public interface ContentTransactionSummaryFlatDao extends JpaRepository<ContentTransactionSummaryFlat, Long>, JpaSpecificationExecutor<ContentTransactionSummaryFlat> {
	
	@Query(value = "SELECT DATE(NOW() + INTERVAL (6 - WEEKDAY(NOW())) DAY)", nativeQuery = true)
	Date findLastDayOfWeek();
	
	@Query(value = "SELECT content_id as contentId, " + 
	"ROW_NUMBER() OVER (ORDER BY tot_transaction DESC) AS displayPosition " + 
	"FROM " + 
	"(SELECT content_id, SUM(transaction_count) AS tot_transaction " + 
	"FROM content_transaction_summary_flat ctsf WHERE action_code IN (51) " + 
	"AND summary_date < CONCAT(CURDATE(), ' 00:00:00') " + 
	"AND summary_date >= CONCAT(DATE(DATE_SUB(NOW(), INTERVAL :interval DAY)), ' 00:00:00') " + 
	"GROUP BY content_id " + 
	") main " + 
	"LIMIT :threshold", nativeQuery = true)
	List<MiningResult> getMiningResultList(@Param("threshold") Integer threshold, @Param("interval") Integer interval);
	
	
	@Query(value = "SELECT content_id as contentId, " + 
			"ROW_NUMBER() OVER (ORDER BY tot_transaction DESC) AS displayPosition " + 
			"FROM " + 
			"(SELECT content_id, SUM(transaction_count) AS tot_transaction " + 
			"FROM content_transaction_summary_flat ctsf WHERE action_code IN (51) " + 
			"AND summary_date < CONCAT(CURDATE(), ' 00:00:00') " + 
			"AND summary_date >= CONCAT(DATE_FORMAT(SUBDATE(CURDATE(), 1) ,'%Y-%m-01'), ' 00:00:00') " + 
			"GROUP BY content_id " + 
			") main " + 
			"LIMIT :threshold", nativeQuery = true)
	List<MiningResult> getMonthlyMiningResultList(@Param("threshold") Integer threshold);
}
