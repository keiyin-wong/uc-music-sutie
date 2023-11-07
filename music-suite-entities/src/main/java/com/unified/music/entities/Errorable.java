package com.unified.music.entities;

import java.util.HashMap;
import java.util.Map;

import io.swagger.annotations.ApiModelProperty;

public interface Errorable {

    public enum ErrorCode {

        SUCCESS(0),
        
        // UPS Charging related errors
        
        // ResultCode.CHR_GENERIC_FAILURE
        CHARGING_GENERIC_ERROR(1500),
        // ResultCode.CHR_LOW_BALANCE_FAILURE
        CHARGING_LOW_BALANCE(1575),
        // ResultCode.CHR_INVALID_USER_STATUS
        CHARGING_INVALID_USER_STATUS(1594),
        // ResultCode.CHR_CHARGE_FAIL
        CHARGING_CHARGE_FAIL(1595),
        // ResultCode.CHR_CHARGING_GATEWAY_ERROR
    	CHARGING_GATEWAY_ERROR(1599),
    	
    	// Music suite batch misc
    	CHARGING_SUBSCRIPTION_FAIL(12001),
    	
    	// Music suite pricing API
        PRICING_API_REQUEST_VALIDATION_FAIL(20001),
        PRICING_API_RESPONSE_EMPTY(25001),
        PRICING_API_USER_LOW_BALANCE(26001);
        

        private int value;
        
        private static final Map<Integer, ErrorCode> codeToEnum = new HashMap<>();
        static{
        	for (ErrorCode errorCode : ErrorCode.values()) {
    			codeToEnum.put(errorCode.value, errorCode);
    		}
        }
        

        ErrorCode(int value) {
            this.value = value;
        }

        public int getValue(){
            return value;
        }

        public static ErrorCode getErrorCodeFromInt(Integer iErrorCode){
            return codeToEnum.get(iErrorCode);
        }

    }

    public void setErrorCode(Integer errorCodeValue);

    public void setErrorDescription(String errorDescription);

    @ApiModelProperty(required = true)
    public Integer getErrorCode();

    @ApiModelProperty(required = false)
    public String getErrorDescription();

}
