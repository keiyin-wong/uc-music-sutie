package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.stream.Collectors;

import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.pricing.ResponseCode;
import com.unified.music.pricing.common.AutowiredBeans;

/**
 * Default query step down when EXTERNAL_QUERY_BALANCE = true.
 * @author ym_low
 *
 */
public class DefaultQueryStepdown implements QueryStepdownable{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	private final String refId;

	private final Map<String, String> params;
	
	DefaultQueryStepdown(String refId, Map<String, String> params){
		this.refId = refId;
		this.params = params;
	}

	/**
	 * Determine step down from stepdown_charging_settting table <strong>with</strong> query user balance.
	 * 
	 * <p> Uses nearest maximum step down price value defined in price table within global minimum balance.
	 * 
	 * @see ${stepdown.user.balance.minimum} 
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
//		int extendDayDuration = Integer.parseInt(params.get("extendDayDuration"));
		long msisdn = Long.parseLong(params.get("msisdn"));
		
		// Validate price Id
		Price originalPrice = AutowiredBeans.getPriceMapper().getById(priceId);
		if(originalPrice == null) {
			logger.info("No price entity with price id: {} found in table", priceId);
			return new SkipStepdown().execute();
		}
		
		int dayFromExpiry = Period.between(expiryDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), LocalDate.now()).getDays();
		String key = "STEPDOWN_MODE_" + ActionCode.getActionCode(actionCode);
		String value = Optional.ofNullable(AutowiredBeans.getCommonMapper().getSystemParaValue(key)).orElse(null);
		logger.info("System para: {}, value: {}", key, value);
		if("immediate".equals(value)) {
			dayFromExpiry = 0;
		}
		
		logger.info("Retrieving stepdownSetting, actionCode: {}, priceId = {}, dayFromExpiry: {}", 
				actionCode, priceId, dayFromExpiry);
		List<StepdownChargingSetting> stepdownSettingList = AutowiredBeans.getStepdownChargingSettingMapper().getAllByActionCodePriceIdAndMaxThreshold(
				actionCode, priceId, dayFromExpiry);
		if(stepdownSettingList.isEmpty()) {
			logger.info("No stepdown setting found");
			return new SkipStepdown().execute();
		}
		logger.info("Matched stepdownSetting: {}", stepdownSettingList);
		
		UserStepdownDTO userStepdownDTO = new UserStepdownDTO();
		UserStepdownRequest userStepdownRequest = new UserStepdownRequest();
		userStepdownRequest.setMsisdn(msisdn);
		OptionalLong response = OptionalLong.empty();
		try {
			response = AutowiredBeans.getQueryBalanceAdapter().queryUserBalance(refId, userStepdownRequest);
		} catch (JsonProcessingException e) {
			throw new IllegalStateException("Query user balance hit error: ", e);
		}
		if(!response.isPresent()) {
			logger.info("Response is null when query user balance.");
			return new SkipStepdown().execute();
		}
		
		Long balance = response.getAsLong();
		if(balance > originalPrice.getValue()) {
			logger.info("Balance sufficient for original price, skip stepdown.");
			return new SkipStepdown().execute();
		}
		
		List<Price> priceList = AutowiredBeans.getPriceMapper().getByStepdownAndActionCode(true, (long) actionCode);
		logger.info("priceList matching isStepdown and action code: {}", priceList);
		
		List<StepdownChargingSetting> matchedStepdownPriceList = stepdownSettingList.stream().filter(s -> 
			priceList.stream().anyMatch(p -> p.getId().equals((long)s.getNextStepPriceId()))).collect(Collectors.toList());
		
		if(matchedStepdownPriceList.isEmpty()) {
			logger.info("Stepdown charging setting next step price ID no match in priceList ID. Skip stepdown.");
			return new SkipStepdown().execute();
		}
		
		// threshold > sequence > price
		for (StepdownChargingSetting stepdownSetting : stepdownSettingList) {
			
			Price price = AutowiredBeans.getPriceMapper().getById(stepdownSetting.getNextStepPriceId());
			
			if(priceList.stream().anyMatch(p -> p.getId().equals(price.getId())) && isPriceFitMinimumBalanceCriteria(price, balance)) {
				logger.info("Matched minimum balance: {}", price);
				userStepdownDTO.setBalance(balance);
				userStepdownDTO.setStepdownChargingSetting(stepdownSetting);
				userStepdownDTO.wrapResponseCode(ResponseCode.SUCCESS);
				return userStepdownDTO;
			}
		}
		
		
		logger.info("User balance is lower than all eligible stepdown settings. Returning low balance error code.");
		userStepdownDTO.wrapResponseCode(ResponseCode.USER_LOW_BALANCE);
		return userStepdownDTO;
	}
	
}
