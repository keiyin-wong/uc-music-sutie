package com.unified.music.pricing.common;

import java.math.RoundingMode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ValueBeans {
	
	private static Logger logger = LoggerFactory.getLogger(ValueBeans.class);
	
	private static long minimumBalance;
	
	private static RoundingMode roundingMode;

	public static long getMinimumBalance() {
		return minimumBalance;
	}
	
	public static RoundingMode getRoundingMode() {
		return roundingMode;
	}

	@Value("${stepdown.user.balance.minimum:0}")
	public void setMinimumBalance(long minimumBalance) {
		ValueBeans.minimumBalance = minimumBalance;
	}
	
	@Value("${stepdown.duration.round.mode:CEILING}")
	public void setRoundMode(RoundingMode roundingMode) {
		logger.info("Rounding mode configured: {}", roundingMode);
		ValueBeans.roundingMode = roundingMode;
	}
	
}
