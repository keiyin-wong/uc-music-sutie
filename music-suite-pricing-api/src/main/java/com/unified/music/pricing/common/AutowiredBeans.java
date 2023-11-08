package com.unified.music.pricing.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.core.dao.mapper.StepdownChargingSettingMapper;
import com.unified.music.pricing.adapter.UpsSubqueryAdapter;

@Component
public class AutowiredBeans {
	
	private static UpsSubqueryAdapter queryBalanceAdapter;
	
	private static CommonMapper commonMapper;
	
	private static StepdownChargingSettingMapper stepdownChargingSettingMapper;
	
	private static PriceMapper priceMapper;
	
	@Autowired
	public void setCommonMapper(CommonMapper commonMapper) {
		AutowiredBeans.commonMapper = commonMapper;
	}

	public static CommonMapper getCommonMapper() {
		return AutowiredBeans.commonMapper;
	}

	public static StepdownChargingSettingMapper getStepdownChargingSettingMapper() {
		return stepdownChargingSettingMapper;
	}

	@Autowired
	public void setStepdownChargingSettingMapper(StepdownChargingSettingMapper stepdownChargingSettingMapper) {
		AutowiredBeans.stepdownChargingSettingMapper = stepdownChargingSettingMapper;
	}

	public static PriceMapper getPriceMapper() {
		return priceMapper;
	}

	@Autowired
	public void setPriceMapper(PriceMapper priceMapper) {
		AutowiredBeans.priceMapper = priceMapper;
	}

	public static UpsSubqueryAdapter getQueryBalanceAdapter() {
		return queryBalanceAdapter;
	}

	@Autowired
	public void setQueryBalanceAdapter(UpsSubqueryAdapter queryBalanceAdapter) {
		AutowiredBeans.queryBalanceAdapter = queryBalanceAdapter;
	}

}
