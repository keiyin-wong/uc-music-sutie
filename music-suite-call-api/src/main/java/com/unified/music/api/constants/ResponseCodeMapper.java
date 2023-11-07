package com.unified.music.api.constants;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Component;

/**
 * Response codes to API client and auditing table
 *
 */
@Component
public class ResponseCodeMapper {
	
	// TODO make it an enum or something so that adding new codes will be easier

    public static final String PLAYBACK_STATUS_CALLER_BLACKLISTED = "_PLAYBACK_STATUS_CALLER_BLACKLISTED";
    public static final String PLAYBACK_STATUS_EMPTY_COLLECTION = "_PLAYBACK_STATUS_EMPTY_COLLECTION";
    public static final String PLAYBACK_STATUS_NOT_ACTIVE_SUB = "_PLAYBACK_STATUS_NOT_ACTIVE_SUB";
    
    public static final String CHANNEL_INVALID_CONTEXT = "_CHANEL_INVALID_CONTEXT";
    
    // UPS Charging related
    public static final String CHARGING_GENERIC_ERROR = "_CHARGING_GENERIC_ERROR";
    public static final String CHARGING_GATEWAY_ERROR = "_CHARGING_GATEWAY_ERROR";
    public static final String CHARGING_CHARGE_FAIL ="_CHARGING_FAILED";
    public static final String CHARGING_INVALID_USER_STATUS = "_CHARGING_INVALID_USER_STATUS";
    
    // TODO convert all exception.properties to here
    
	private static Map<String, ResponseProperties> responseCodeNameToResponsePropertiesMap = new HashMap<String, ResponseProperties>();
	
	@PostConstruct
	public void init() {
		responseCodeNameToResponsePropertiesMap.put(PLAYBACK_STATUS_CALLER_BLACKLISTED, new ResponseProperties(10500, "Caller Blacklisted"));
		responseCodeNameToResponsePropertiesMap.put(PLAYBACK_STATUS_EMPTY_COLLECTION, new ResponseProperties(10501, "Callee Collection Empty"));
		responseCodeNameToResponsePropertiesMap.put(PLAYBACK_STATUS_NOT_ACTIVE_SUB, new ResponseProperties(10502, "Not Active Subscriber"));
		responseCodeNameToResponsePropertiesMap.put(CHANNEL_INVALID_CONTEXT, new ResponseProperties(20500, "Invalid Channel used for this context"));
		responseCodeNameToResponsePropertiesMap.put(CHARGING_GENERIC_ERROR, new ResponseProperties(30600, "Unknown Charging Error"));
		responseCodeNameToResponsePropertiesMap.put(CHARGING_GATEWAY_ERROR, new ResponseProperties(30601, "Charging Gateway Error"));
		responseCodeNameToResponsePropertiesMap.put(CHARGING_CHARGE_FAIL, new ResponseProperties(30602, "Unable To Charge"));
		responseCodeNameToResponsePropertiesMap.put(CHARGING_INVALID_USER_STATUS, new ResponseProperties(30603, "Invalid User Status"));
		
		// TODO load from properties
	}
	
	public static ResponseProperties retrieveResponsePropertiesByName(String name) {
		return responseCodeNameToResponsePropertiesMap.get(name);
	}
	
	
	
	
	public class ResponseProperties {
		private final int code;
		private final String msg;	
		
		public ResponseProperties(int code, String msg) {
			super();
			this.code = code;
			this.msg = msg;
		}
		public int getCode() {
			return code;
		}

		public String getMsg() {
			return msg;
		}

	}

}
