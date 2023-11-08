package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unified.music.entities.ActionCode;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.pricing.ResponseCode;
import com.unified.music.pricing.common.AutowiredBeans;

/**
 * Default step down mode when EXTERNAL_QUERY_BALANCE = false.
 * @author ym_low
 *
 */
public class DefaultStepdown implements Stepdownable{

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	private final Map<String, String> params;
	
	DefaultStepdown(Map<String, String> params){
		this.params = params;
	}
	
	/**
	 * Determine step down from stepdown_charging_settting table <strong>without</strong> query user balance.
	 *
	 */
	@Override
	public UserStepdownDTO execute() throws SQLException {
		
		Date expiryDate = null;
		try {
			expiryDate = DateUtils.parseDate(params.get("expiryDate"), "yyyy-MM-dd HH:mm:ss");
		} catch (ParseException e) {
			throw new IllegalArgumentException("Unable to parse expiryDate: " + expiryDate, e);
		}
		int actionCode = Integer.parseInt(params.get("actionCode"));
		int priceId = Integer.parseInt(params.get("priceId"));
		
		UserStepdownDTO userStepdownDTO = new UserStepdownDTO();
		int dayFromExpiry = Period.between(expiryDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), LocalDate.now()).getDays();
		
		String key = "STEPDOWN_MODE_" + ActionCode.getActionCode(actionCode);
		String value = Optional.ofNullable(AutowiredBeans.getCommonMapper().getSystemParaValue(key)).orElse(null);
		logger.info("System para: {}, value: {}", key, value);
		if("immediate".equals(value)) {
			dayFromExpiry = 0;
		}
		
		logger.info("Retrieving stepdownSetting, actionCode: {}, priceId = {}, dayFromExpiry: {}", 
				actionCode, priceId, dayFromExpiry);
		StepdownChargingSetting stepdownChargingSetting = AutowiredBeans.getStepdownChargingSettingMapper()
				.getClosestByActionCodePriceIdAndMaxThreshold(actionCode, priceId, dayFromExpiry);
		
		if(stepdownChargingSetting != null) {
			logger.info("Found stepdownSetting: {}", stepdownChargingSetting);
			userStepdownDTO.setStepdownChargingSetting(stepdownChargingSetting);
			userStepdownDTO.wrapResponseCode(ResponseCode.SUCCESS);
			return userStepdownDTO;
		}
		
		logger.info("No stepdown setting found");
		return new SkipStepdown().execute();
	}
	
}
