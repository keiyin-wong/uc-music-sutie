package com.unified.music.pricing.stepdown;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.pricing.ResponseCode;
import com.unified.music.pricing.common.AutowiredBeans;
import com.unified.music.pricing.common.ValueBeans;

/**
 * Query step down implementation when:
 * 
 * <p>system_parameter table: EXTERNAL_QUERY_BALANCE = true AND body parameter: smartChargeMode=percentage
 * 
 * <p>Also known as smart charge.
 * @author ym_low
 *
 */
public class PercentageQueryStepdown implements QueryStepdownable{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());

	private final String refId;

	private final Map<String, String> params;
	
	PercentageQueryStepdown(String refId, Map<String, String> params){
		this.refId = refId;
		this.params = params;
	}

	/**
	 * Determine step down from parameters: extendDayDuration and priceId <strong>with</strong> query user balance.
	 * 
	 * <p> Uses nearest maximum step down price value defined in price table within global minimum balance.
	 * 
	 * @see ${stepdown.user.balance.minimum} 
	 */
	@Override
	public UserStepdownDTO execute() throws SQLException {
		
		if(!"percentage".equals(params.get("smartChargeMode"))) {
			logger.warn("Not percentage stepdown mode but reached PercentageQueryStepdownMode. Skipping stepdown.");
			return new SkipStepdown().execute();
		}
		
		int actionCode = Integer.parseInt(params.get("actionCode"));
		int priceId = Integer.parseInt(params.get("priceId"));
		BigDecimal extendDayDuration = new BigDecimal(params.get("extendDayDuration"));
		long msisdn = Long.parseLong(params.get("msisdn"));
		
		// Validate price Id
		Price originalPrice = AutowiredBeans.getPriceMapper().getById(priceId);
		if(originalPrice == null) {
			logger.info("No price entity with price id: {} found in table", priceId);
			return new SkipStepdown().execute();
		}
		
		// Query balance
		UserStepdownRequest userStepdownRequest = new UserStepdownRequest();
		userStepdownRequest.setMsisdn(msisdn);
		OptionalLong response = OptionalLong.empty();
		try {
			response = AutowiredBeans.getQueryBalanceAdapter().queryUserBalance(refId, userStepdownRequest);
		} catch (JsonProcessingException e) {
			throw new IllegalStateException("Query user balance hit error: ", e);
		}
		if(!response.isPresent()) {
			logger.info("Balance not found");
			return new SkipStepdown().execute();
		}
		
		long balance = response.getAsLong();
		if(balance > originalPrice.getValue()) {
			logger.info("Balance sufficient for original price, skip stepdown.");
			return new SkipStepdown().execute();
		}
		
		// Filter match minimum price criteria and get maximum price value
		List<Price> stepdownWithActionCodePriceList = AutowiredBeans.getPriceMapper().getByStepdownAndActionCode(true, (long) actionCode);
		logger.info("priceList matching isStepdown and action code: {}", stepdownWithActionCodePriceList);
		Optional<Price> matchedStepdownPrice = stepdownWithActionCodePriceList.stream()
				.filter(p -> isPriceFitMinimumBalanceCriteria(p, balance))
				.filter(p -> originalPrice.getValue() > p.getValue())
				.max(Comparator.comparing(Price::getValue));
		logger.info("balance: {} - minimum balance: {} = remainder. Stepdown price value should fit remainder.",
				balance, ValueBeans.getMinimumBalance());
		logger.info("matchedStepdownPrice: {}", matchedStepdownPrice);
		if(!matchedStepdownPrice.isPresent()) {
			logger.info("No matched criteria for stepdown percentage with minimum balance");
			return new SkipStepdown().execute();
		}
		
		// Get maximum price value corresponding duration
		logger.info("originalPrice: {} / extendDayDuration: {} = priceValuePerDay", originalPrice.getValue(), extendDayDuration);
		// 10 decimals behind to get higher precision
		BigDecimal priceValuePerDay = BigDecimal.valueOf(originalPrice.getValue()).divide(extendDayDuration, 10, ValueBeans.getRoundingMode());
		BigDecimal stepdownPriceValue = BigDecimal.valueOf(matchedStepdownPrice.get().getValue());
		logger.info("stepdownPriceValue: {} / priceValuePerDay: {} = stepdownDuration", stepdownPriceValue, priceValuePerDay);
		BigDecimal stepdownDuration = stepdownPriceValue.divide(priceValuePerDay, 0, ValueBeans.getRoundingMode());
		logger.info("stepdownDuration: {}", stepdownDuration);
		
		if(stepdownDuration.compareTo(BigDecimal.ZERO.setScale(0)) <= 0) {
			logger.info("stepdownDuration is 0 after round down. Skipping step down.");
			return new SkipStepdown().execute();
		}
		
		// Set data into UserStepdownDTO
		StepdownChargingSetting stepdownChargingSetting = new StepdownChargingSetting();
		stepdownChargingSetting.setNextStepPriceId(matchedStepdownPrice.get().getId().intValue());
		stepdownChargingSetting.setNextStepDuration(stepdownDuration.intValue());
		UserStepdownDTO userStepdownDTO = new UserStepdownDTO();
		userStepdownDTO.setBalance(balance);
		userStepdownDTO.setStepdownChargingSetting(stepdownChargingSetting);
		userStepdownDTO.wrapResponseCode(ResponseCode.SUCCESS);
		return userStepdownDTO;
	}


}
