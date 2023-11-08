package com.unified.music.pricing.stepdown;

import java.sql.SQLException;

/**
 * Returns empty {@code UserStepdownDTO}.
 * @see UserStepdownDTO
 * 
 * @author ym_low
 *
 */
public class SkipStepdown implements Stepdownable {
	
	SkipStepdown(){
	}

	@Override
	public UserStepdownDTO execute() throws SQLException {
		return new UserStepdownDTO();
	}

}
