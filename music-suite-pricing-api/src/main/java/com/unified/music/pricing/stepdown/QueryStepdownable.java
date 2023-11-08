package com.unified.music.pricing.stepdown;

import com.unified.music.entities.price.Price;
import com.unified.music.pricing.common.ValueBeans;


/**
 * An object that queries balance and describes step down mode.
 * @author ym_low
 *
 */
public interface QueryStepdownable extends Stepdownable{
	default boolean isPriceFitMinimumBalanceCriteria(Price stepdownPrice, Long balance) {
		if(balance != null) {
			Long maxStepdownPriceValue = balance - ValueBeans.getMinimumBalance();
			return maxStepdownPriceValue > 0 && stepdownPrice != null && maxStepdownPriceValue >= stepdownPrice.getValue() &&
					balance - stepdownPrice.getValue() >= ValueBeans.getMinimumBalance();
		}
		return false;
	}
}
