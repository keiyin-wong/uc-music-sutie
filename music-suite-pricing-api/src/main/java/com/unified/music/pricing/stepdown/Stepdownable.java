package com.unified.music.pricing.stepdown;

import java.sql.SQLException;


/**
 * An object that describes step down.
 * @author ym_low
 *
 */
public interface Stepdownable {
	/**
	 * Executes step down based on step down mode.
	 * @param refId
	 * @param params
	 * @return
	 * @throws SQLException
	 */
	UserStepdownDTO execute() throws SQLException;
}
