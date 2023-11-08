package com.unified.music.batchmisc.service;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.music.api_client.ChargingCallbackServicesApi;
import com.unified.music.api_client.ContentServicesApi;
import com.unified.music.api_client.model.ApiResponseBoolean;

/**
 * @author ym_low
 *
 */
@Service
public class ApiService {
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${music-suite.api.url}")
	private String url;
	
	private ChargingCallbackServicesApi chargingCallbackServicesApi = null;
	private ContentServicesApi contentServicesApi = null;
	
	@PostConstruct
	public void init() {
		ApiClient apiClient = new ApiClient();
		apiClient.setBasePath(url);

		chargingCallbackServicesApi = new ChargingCallbackServicesApi(apiClient);
		contentServicesApi = new ContentServicesApi(apiClient); 
	}
	
	
	/**
	 * Charing callback to music-suite-api
	 * @param referenceId
	 * @param msisdn
	 * @param transactionId
	 * @param billId
	 * @param errorCode
	 * @param errorDescription
	 * @return Returns response code of music-suite-api. Success is 0. 
	 * @throws ApiException
	 */
	public int chargingCallback(String referenceId, Long msisdn, String transactionId, String billId, 
			Integer errorCode, String errorDescription) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = ErrorCode.GENERIC_FAIL.getCode();
			ApiResponseBoolean resp = chargingCallbackServicesApi.insert(referenceId, msisdn, transactionId,
					billId, errorCode, errorDescription);
			if(resp != null) {
				responseCode = resp.getCode();	
			}
			
			logger.info("Charging callback msisdn: {}, transactionId: {}, returned response code: {}", msisdn, transactionId, responseCode);
			
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Invokes content onShelf method, causing content to have show=1, deactivation_date = NULL and release_date = NOW() 
	 * 
	 * @param referenceId
	 * @param contentId
	 * @return Returns response code of music-suite-api. Success is 0.
	 * @throws ApiException
	 */
	public int onShelf(String referenceId, Long contentId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = ErrorCode.GENERIC_FAIL.getCode();
			ApiResponseBoolean resp = contentServicesApi.onShelf(referenceId, contentId);
			if(resp != null) {
				responseCode = resp.getCode();	
			}
			
			logger.info("onShelf contentId: {}, returned response code: {}", contentId, responseCode);
			
			return responseCode;
		} finally {
			MDC.clear();
		}
	}
	
	
}
