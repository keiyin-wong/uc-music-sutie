package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;

/**
 * No further action done.
 * 
 * @see SkipStepdown
 * 
 * @author ym_low
 *
 */
public class SkipStepdownFlow implements StepdownFlow {

	@Override
	public Stepdownable getStepdown(String refId, Map<String, String> params) throws SQLException {
		return new SkipStepdown();
	}

}
