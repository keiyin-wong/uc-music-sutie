package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang.BooleanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unified.music.entities.ActionCode;
import com.unified.music.pricing.common.AutowiredBeans;

/**
 * An object that determines step down based on parameters.
 * 
 * @author ym_low
 *
 */
public interface StepdownFlow {
	
	static final Logger logger = LoggerFactory.getLogger(QueryStepdownable.class);
	
	Stepdownable getStepdown(String refId, Map<String, String> params) throws SQLException;
	
	default String getStepdownModeFromSystemPara(int actionCode) throws SQLException {
		return Optional.ofNullable(AutowiredBeans.getCommonMapper().getSystemParaValue("STEPDOWN_MODE_" + ActionCode.getActionCode(actionCode))).orElse(null);
	}
	
	default boolean queryBalance() throws SQLException {
		boolean isQueryBalance = BooleanUtils.toBoolean(AutowiredBeans.getCommonMapper().getSystemParaValue("EXTERNAL_QUERY_BALANCE"));
		logger.info("EXTERNAL_QUERY_BALANCE: {}", isQueryBalance);
		return isQueryBalance;
	}
}
