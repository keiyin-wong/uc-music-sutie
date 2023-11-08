package com.unified.music.pricing;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.unified.music.entities.ActionCode;
import com.unified.music.pricing.stepdown.UserStepdownRequest;

public class RequestBuilder {
	
	private static final String msisdn = "60120000004";
	private static final String contentId = "54100";
	
	private UserStepdownRequest userStepdownRequest = new UserStepdownRequest();
	private Map<String, String> params = new HashMap<>();
	private MultiValueMap<String, String> multiValParams = new LinkedMultiValueMap<>();
	
	public RequestBuilder withActionCode(ActionCode actionCode) {
		userStepdownRequest.setActionCode(actionCode.getCode());
		params.put("actionCode", String.valueOf(actionCode.getCode()));
		multiValParams.add("actionCode", String.valueOf(actionCode.getCode()));
		
		return this;
	}
	
	public RequestBuilder withActionCode(String actionCode) {
		userStepdownRequest.setActionCode(Integer.parseInt(actionCode));
		params.put("actionCode", actionCode);
		multiValParams.add("actionCode", actionCode);
		
		return this;
	}
	
	public RequestBuilder withExtendDayDuration(int extendDayDuration) {
		userStepdownRequest.setExtendDayDuration(extendDayDuration);
		params.put("extendDayDuration", String.valueOf(extendDayDuration));
		multiValParams.add("extendDayDuration", String.valueOf(extendDayDuration));
		return this;
	}
	
	public RequestBuilder withExpiryDate(Date expiryDate) {
		userStepdownRequest.setExpiryDate(expiryDate);
		params.put("expiryDate", DateFormatUtils.format(expiryDate, "yyyy-MM-dd HH:mm:ss"));
		multiValParams.add("expiryDate", DateFormatUtils.format(expiryDate, "yyyy-MM-dd HH:mm:ss"));
		return this;
	}
	
	public RequestBuilder withPriceId(int priceId) {
		userStepdownRequest.setPriceId(priceId);
		params.put("priceId", String.valueOf(priceId));
		multiValParams.add("priceId", String.valueOf(priceId));
		return this;
	}
	
	private RequestBuilder build() {
		userStepdownRequest.setContentId(Long.parseLong(contentId));
		userStepdownRequest.setMsisdn(Long.parseLong(msisdn));
		params.put("contentId", contentId);
		params.put("msisdn", msisdn);
		multiValParams.add("contentId", contentId);
		multiValParams.add("msisdn", msisdn);
		return this;
	}
	
	public UserStepdownRequest buildUserStepdownRequest() {
		return build().userStepdownRequest;
	}
	
	public Map<String, String> buildMapParams() {
		return build().params;
	}
	
	public MultiValueMap<String, String> buildMultiValueMap() {
		return build().multiValParams;
	}

	public static String getMsisdn() {
		return msisdn;
	}

	public static String getContentid() {
		return contentId;
	}
	
	
}
