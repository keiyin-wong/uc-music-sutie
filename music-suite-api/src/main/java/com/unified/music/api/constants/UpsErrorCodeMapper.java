package com.unified.music.api.constants;

import java.util.HashMap;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Component;

import com.unified.music.entities.Errorable;
import com.unified.ups.common.ResultCode;

/**
 * Maps UPS error codes to response codes at {@link ResponseCodeMapper} 
 * <br> NOTE: UPS error codes always occur at columns with suffix 'error_code' in database  
 *
 */
@Component
public class UpsErrorCodeMapper {
	
	private static HashMap<Integer, String> upsCodeToResponseCodeNameMapper = new HashMap<>();
	
	@PostConstruct
	private void init() {
		// 1500
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_GENERIC_ERROR.getValue(), ResponseCodeMapper.CHARGING_GENERIC_ERROR);
		// 1575
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_LOW_BALANCE.getValue(), ResponseCodeMapper.CHARGING_LOW_BALANCE);
		// 1594
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_INVALID_USER_STATUS.getValue(), ResponseCodeMapper.CHARGING_INVALID_USER_STATUS);
		// 1595
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_CHARGE_FAIL.getValue(), ResponseCodeMapper.CHARGING_CHARGE_FAIL);
		// 1599
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_GATEWAY_ERROR.getValue(), ResponseCodeMapper.CHARGING_GATEWAY_ERROR);
		// 12001
		upsCodeToResponseCodeNameMapper.put(Errorable.ErrorCode.CHARGING_SUBSCRIPTION_FAIL.getValue(), ResponseCodeMapper.CHARGING_SUBSCRIPTION_FAIL);
	}
	
	protected static String getResponseCodeNameByUpsCode(int upsCode) {
		return upsCodeToResponseCodeNameMapper.getOrDefault(upsCode, ResponseCodeMapper.DEFAULT_FALLBACK);
	}
	
}
