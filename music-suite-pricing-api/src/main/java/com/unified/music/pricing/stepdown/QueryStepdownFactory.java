package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;

import org.springframework.stereotype.Component;

/**
 * Factory method for step down with queries.
 * @author ym_low
 *
 */
@Component
public class QueryStepdownFactory{

	private QueryStepdownFactory() {
	}
	
	protected static Stepdownable getInstance(String refId, Map<String, String> params) throws SQLException {
		String stepdownMode = params.get("smartChargeMode");
		if("percentage".equals(stepdownMode)) {
			return new PercentageQueryStepdown(refId, params);
		}
		else {
			return new DefaultQueryStepdown(refId, params);
		}
	}

}
