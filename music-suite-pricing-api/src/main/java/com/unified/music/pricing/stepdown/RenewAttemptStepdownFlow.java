package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;

import javax.jms.JMSException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.unified.music.entities.ActionCode;

/**
 * immediate: <br>
 * If EXTERNAL_QUERY_BALANCE=false, NO step down. <br><br>
 * 
 * next_day: <br>
 * If EXTERNAL_QUERY_BALANCE=false, default step down.
 * 
 * @param refId
 * @param userStepdownRequest
 * @return
 * @throws SQLException
 * @throws JsonProcessingException
 * @throws JMSException
 */
@Component
public class RenewAttemptStepdownFlow implements StepdownFlow {
	
private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public Stepdownable getStepdown(String refId, Map<String, String> params)
			throws SQLException {
		int actionCode = Integer.parseInt(params.get("actionCode"));
		String stepdownMode = getStepdownModeFromSystemPara(actionCode);
		boolean queryBalance = queryBalance();
		
		if(StepdownMode.IMMEDIATE.value().equals(stepdownMode)) {
			if(queryBalance) {
				return QueryStepdownFactory.getInstance(refId, params);
			} else {
				logger.info("EXTERNAL_QUERY_BALANCE is false. No stepdown.");
			}
		} else if(StepdownMode.NEXT_DAY.value().equals(stepdownMode)) {
			if(queryBalance) {
				return QueryStepdownFactory.getInstance(refId, params);
			} else {
				return new DefaultStepdown(params);
			}
		}
		logger.info("Invalid mode implementation for STEPDOWN_MODE_{}. Using original price", ActionCode.getActionCode(actionCode));
		return new SkipStepdown();
	}

}
