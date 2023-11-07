package com.unified.album.miner.dao.report;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.unified.album.miner.model.report.MiningConfig;
import com.unified.album.miner.model.report.MiningResult;

/**
*/
@Repository
@Transactional("reportTransactionManager")
public interface MiningConfigDao extends JpaRepository<MiningConfig, Long>, JpaSpecificationExecutor<MiningConfig> {
	
	
}
