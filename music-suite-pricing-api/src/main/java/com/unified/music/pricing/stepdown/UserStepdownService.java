package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class UserStepdownService {

	public UserStepdownDTO getStepdownInfo(String refId, UserStepdownRequest userStepdownRequest,
			Map<String, String> params) throws SQLException {
		return StepdownFactory.of(refId, params).execute();
	}
}
