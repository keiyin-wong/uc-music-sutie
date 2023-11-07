package com.unified.music.api.utils.helper;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;

import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.ActionCode;
import com.unified.ups.common.MsidType;
import com.unified.ups.common.SubActionCodes;
import com.unified.ups.common.jms.model.EventResult;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.common.jms.model.Parameter;
import com.unified.ups.common.jms.model.RequestBody;
import com.unified.ups.common.jms.model.RequestHeader;

/**
 * 
 * Reuse {@code JsonRequest} common operations to reduce code length
 * 
 * @see {@link com.unified.ups.common.jms.model.JsonRequest}
 * @author ym_low
 *
 */
public class JsonRequestHelper {
	
	private JsonRequestHelper() {
	}

	/**
	 * Initializes {@code JsonRequest} with given parameters. Mainly to reduce cluttered code.
	 * <p> Note: Initialized body.params.serviceParams 
	 * @param referenceId
	 * @param msisdn
	 * @param actionCode
	 * @return initialized {@code JsonRequest}
	 */
	public static JsonRequest init(String referenceId, long msisdn, ActionCode actionCode) {
		JsonRequest request = new JsonRequest(new RequestHeader(), new RequestBody());
        request.getHeader().setMsid("" + msisdn);
        request.getHeader().setMsidType(MsidType.MSISDN.name());
        request.getHeader().setRefId(referenceId);
        request.getHeader().setAction(UpsMappingHelper.mapActionCode(actionCode.getCode()));
        request.getHeader().setSubAction(SubActionCodes.SEND_SMS.getCode());
        request.getHeader().setRequestId(UUID.randomUUID().toString());
        
        request.getBody().setParams(new Parameter());
        request.params().setChannel(-1);
        request.params().setEventResult(
        		new EventResult(
        				"-1", // to be overwrite later
        				UpsMappingHelper.mapActionCode(actionCode.getCode()),
        				SubActionCodes.END.getCode()
        				));
        request.params().setServiceParams(new HashMap<>());
        
        return request;
	}
	
	/**
	 * Changes action code after initialization if certain conditions are met. Mainly to reduce cluttered code.
	 * @param actionCode
	 * @param request
	 * @return operated {@code JsonRequest}
	 */
	public static JsonRequest changeActionCode(ActionCode actionCode, JsonRequest request) {
		request.getHeader().setAction(UpsMappingHelper.mapActionCode(actionCode.getCode()));
		request.params().getEventResult().setActionCode(UpsMappingHelper.mapActionCode(actionCode.getCode()));
		return request;
	}
	
	public static void setResult(JsonRequest request, ApiResponse<?> response) {
		if(request.params().getEventResult().getResultCode().equals("-1")) {
			request.params().getEventResult().setResultCode("" + response.getCode());	
		}
	}
}
