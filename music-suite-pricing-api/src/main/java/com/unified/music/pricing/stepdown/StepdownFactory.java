package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unified.music.entities.ActionCode;

/**
 * Factory method for step down blueprint.
 * @author ym_low
 *
 */
public class StepdownFactory {
	private StepdownFactory() {
	}
	
	private static Logger logger = LoggerFactory.getLogger(StepdownFactory.class);
	
	protected static Stepdownable of(String refId, Map<String, String> params) throws SQLException {
		
		ActionCode actionCode = ActionCode.getActionCode(Integer.parseInt(params.getOrDefault("actionCode", "-1")));
		
		switch(actionCode) {
			case DOWNLOAD_CONTENT_ATTEMPT:
			case DOWNLOAD_BUNDLE_ATTEMPT:
			case APPROVE_GREETING:
				logger.info("Entering download attempt step down flow: {}.", actionCode);
				return new DownloadAttemptStepdownFlow().getStepdown(refId, params);
			case DOWNLOAD_CONTENT:
			case DOWNLOAD_BUNDLE:
			case PROVISION_GREETING:
				logger.info("Entering download callback step down flow: {}.", actionCode);
				return new DownloadCallbackStepdownFlow().getStepdown(refId, params);
			case RENEW_CONTENT_ATTEMPT:
			case RENEW_CONTENT_BUNDLE_ATTEMPT:
			case RENEW_GREETING_ATTEMPT: 
				logger.info("Entering renew attempt step down flow: {}.", actionCode);
				return new RenewAttemptStepdownFlow().getStepdown(refId, params);
			case RENEW_CONTENT:
			case RENEW_CONTENT_BUNDLE:
			case RENEW_GREETING:
				logger.info("Entering renew callback step down flow: {}.", actionCode);
				return new RenewCallbackStepdownFlow().getStepdown(refId, params);
			default:
				break;
		}
		logger.info("Invalid action code: {}. Skipping step down.", actionCode);
		return new SkipStepdown();
	}
}
