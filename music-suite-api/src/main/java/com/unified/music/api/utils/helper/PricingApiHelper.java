package com.unified.music.api.utils.helper;

import java.sql.SQLException;
import java.util.Date;
import java.util.Optional;

import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.core.MediaType;

import org.glassfish.jersey.client.ClientConfig;
import org.glassfish.jersey.client.ClientProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.profile.dao.mapper.ProfileDAO;

@Service
public class PricingApiHelper {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${pricing-api.url}")
	private String pricingApiUrl;
	
	@Value("${pricing-api.connect.timeout:5000}")
	private int defaultConnectTimeout;
	@Value("${pricing-api.read.timeout:10000}")
	private int defaultReadTimeout;
	
	@Autowired
	private ProfileDAO profileDAO;
	
	@Autowired
	private CommonServices commonServices;
	
	private static final String INTEGRATION_PRICING_API = "INTEGRATION_PRICING_API";
	private static final String SMART_CHARGE_MODE = "SMART_CHARGE_MODE";
	private static final String ENABLE_QUERY_PRICING_POSTPAID = "ENABLE_QUERY_PRICING_POSTPAID";

	private enum SubType {
		PREPAID(0), POSTPAID(1);
		
		int code;
		SubType(int code) {
			this.code = code;
		}
		public int getCode() {
			return this.code;
		}
	}
	
	public Optional<PricingStepdownDTO> checkAndCallPricingApiStepdown(String referenceId, long msisdn, ActionCode actionCode, 
			long priceId, Date expiryDate, int extendDayDuration, Long contentId) throws SQLException, ApiException {
		boolean queryPricingApiEnabled = MusicSuiteConstants.getValueBool(INTEGRATION_PRICING_API);
		if(!queryPricingApiEnabled) {
			logger.info("INTEGRATION_PRICING_API disabled. Skipping call to pricing API.");
			return Optional.empty();
    	}
		logger.info("INTEGRATION_PRICING_API enabled.");
		int subType = Optional.ofNullable(profileDAO.getProfileMapper().getByMsisdn(msisdn))
				.map(Profile::getSubType).orElseThrow(() -> new IdNotExistedException()
							.set(ApiException.Metadata.ENTITY_NAME, SubType.class.getSimpleName())
							.set(ApiException.Metadata.ID, msisdn));
		if(!toQueryPricingBySubtype(subType)) {
			logger.info("ENABLE_QUERY_PRICING_POSTPAID disabled and user is postpaid. Skipping call to pricing API.");
			return Optional.empty();
		}
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = 
				callPricingApiStepdown(referenceId, msisdn, actionCode, priceId, expiryDate, extendDayDuration, contentId);
		if(!pricingApiResponse.isPresent()) {
			logger.info("Pricing API response is null. Use original price.");
			return Optional.empty();
		}
		return pricingApiResponse;
	}
	
	private Optional<PricingStepdownDTO> callPricingApiStepdown(String referenceId, long msisdn, ActionCode actionCode,
			long priceId, Date expiryDate, int extendDayDuration, Long contentId) throws SQLException, ApiException {
		String smartChargeMode = MusicSuiteConstants.getValueStr(SMART_CHARGE_MODE);
		logger.info("Querying pricing API with referenceId: {}, actionCode: {}, priceId: {}, expiryDate: {}, extendDayDuration: {}, "
				+ "contentId: {}, smartChargeMode: {}",
				referenceId, actionCode.getCode(), priceId, expiryDate, extendDayDuration, contentId, smartChargeMode);

		try {
			ClientConfig configuration = new ClientConfig();
			configuration.property(ClientProperties.CONNECT_TIMEOUT, this.defaultConnectTimeout);
			configuration.property(ClientProperties.READ_TIMEOUT, this.defaultReadTimeout);
			PricingStepdownDTO response = ClientBuilder.newClient(configuration).target(pricingApiUrl)
					.path("stepdown")
					.queryParam("actionCode", actionCode.getCode())
					.queryParam("priceId", priceId)
					.queryParam("extendDayDuration", extendDayDuration)
					.queryParam("smartChargeMode", smartChargeMode)
					.queryParam("expiryDate", DateConverter.convertDateToStringWithDatetimeFormat(expiryDate))
					.queryParam("msisdn", msisdn)
					// Optional, for future use
					.queryParam("contentId", contentId)
					.request(MediaType.APPLICATION_JSON)
	                .header("refId", referenceId)
	                .get(PricingStepdownDTO.class);
			logger.info("Response from Pricing API: {}", response);
			return Optional.ofNullable(response);
		} catch (Exception e ){
			logger.error("Call to Pricing API hit error. Continue.", e);
			return Optional.empty();
		} 
	}
	
	private boolean toQueryPricingBySubtype(int subType) throws SQLException, ApiException {
		boolean queryPricingForPostpaidEnabled = MusicSuiteConstants.getValueBool(ENABLE_QUERY_PRICING_POSTPAID);
		return subType == SubType.PREPAID.getCode() || subType == SubType.POSTPAID.getCode() && queryPricingForPostpaidEnabled; 
	}

	/**
	 * 
	 * Corresponds to UserStepdownDTO in music-suite-pricing-api
	 * @author ym_low
	 *
	 */
	public static class PricingStepdownDTO{
		private StepdownChargingSetting stepdownChargingSetting;
		private int resultCode;
		private String message;
		private long balance;
		
		public StepdownChargingSetting getStepdownChargingSetting() {
			return stepdownChargingSetting;
		}
		public void setStepdownChargingSetting(StepdownChargingSetting stepdownChargingSetting) {
			this.stepdownChargingSetting = stepdownChargingSetting;
		}
		public int getResultCode() {
			return resultCode;
		}
		public void setResultCode(int resultCode) {
			this.resultCode = resultCode;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public String getMessage() {
			return message;
		}
		public long getBalance() {
			return balance;
		}
		public void setBalance(long balance) {
			this.balance = balance;
		}
		@Override
		public String toString() {
			return "PricingStepdownDTO [stepdownChargingSetting=" + stepdownChargingSetting + ", resultCode="
					+ resultCode + ", message=" + message + ", balance=" + balance + "]";
		}
	}
}
