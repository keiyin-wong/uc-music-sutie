package com.unified.music.daemon.services;

import javax.annotation.PostConstruct;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.OkHttpClient;
import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.music.api_client.DownloadedBundleServicesApi;
import com.unified.music.api_client.DownloadedContentServicesApi;
import com.unified.music.api_client.GreetingServicesApi;
import com.unified.music.api_client.ProfileExtensionServicesApi;
import com.unified.music.api_client.model.ApiResponseBoolean;
import com.unified.music.daemon.constants.SmsConstants;

/**
 * Services for calling API operations
 * @author ym_low
 * 
 */
@Service
public class ApiServices {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${music-suite.api.url}")
	private String url;
	
	@Value("${api.global.channel.id:6}")
	private int channelId;
	
	@Value("${http.pool.connection.count:10}")
	private int httpConnectionCount;
	
	@Value("${http.pool.keep.alive.ms:300000}") // Default 5 minutes
	private long keepAliveHttpInMs;
	
	private static final String serviceCode = "rbt"; 
	
	
	private DownloadedContentServicesApi downloadedContentServicesApi = null;
	private DownloadedBundleServicesApi downloadedBundleServicesApi = null;
	private ProfileExtensionServicesApi profileExtensionServicesApi = null;
	private GreetingServicesApi greetingServiceApi = null;
	
	@PostConstruct
	public void init() {
		
		OkHttpClient client = new OkHttpClient();
		client.setConnectionPool(new ConnectionPool(httpConnectionCount, keepAliveHttpInMs));
		client.setRetryOnConnectionFailure(true);

		ApiClient apiClient = new ApiClient();
		apiClient.setBasePath(url);
		apiClient.setHttpClient(client);

		downloadedContentServicesApi = new DownloadedContentServicesApi(apiClient);
		downloadedBundleServicesApi = new DownloadedBundleServicesApi(apiClient);
		profileExtensionServicesApi = new ProfileExtensionServicesApi(apiClient);
		greetingServiceApi = new GreetingServicesApi(apiClient);
	}
	
	/**
	 * Renews selected downloaded content through API
	 * @param msisdn
	 * @param downloadedContentId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalContentWrite(String referenceId, Long msisdn, Long downloadedContentId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedContentServicesApi.insertRenewalByService(referenceId, serviceCode, 
					msisdn, downloadedContentId, channelId, null, null, null, null);
			responseCode = resp.getCode();
			
			logger.info("Renewal content downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
			
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Renews selected downloaded bundle through API
	 * @param msisdn
	 * @param downloadedBundleId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalBundleWrite(String referenceId, Long msisdn, Long downloadedBundleId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedBundleServicesApi.insertRenewal(referenceId, msisdn,
					downloadedBundleId, channelId, null, null, null, null);
			responseCode = resp.getCode();
			logger.info("Renewal bundle downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
			
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Renews selected greeting through API
	 * @param msisdn
	 * @param greetingId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalGreetingWrite(String referenceId, Long msisdn, Long greetingId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = greetingServiceApi.insertRenewalByService(referenceId, serviceCode, msisdn,
					greetingId, channelId, null, null, null, null);
			responseCode = resp.getCode();
			logger.info("Renewal greeting greetingId: {}, msisdn: {} returned response code: {}", greetingId, msisdn, responseCode);
			
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Sends SMS reminder request event trigger for selected content through API
	 * @param msisdn
	 * @param downloadedContentId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalReminderContentWrite(String referenceId, Long msisdn, Long downloadedContentId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedContentServicesApi.triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId, (long)channelId);
			responseCode = resp.getCode();
			logger.info("Renewal reminder content downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}

	}
	
	/**
	 * Sends SMS reminder request event trigger for selected bundle through API
	 * @param msisdn
	 * @param downloadedBundleId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalReminderBundleWrite(String referenceId, Long msisdn, Long downloadedBundleId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedBundleServicesApi.triggerUpsReminder(referenceId, msisdn, downloadedBundleId, (long)channelId);
			responseCode = resp.getCode();
			logger.info("Renewal reminder bundle downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Sends SMS reminder request event trigger for selected greeting through API
	 * @param msisdn
	 * @param greetingId
	 * @return responseCode. Default is -1
	 * @throws ApiException
	 */
	public int renewalReminderGreetingWrite(String referenceId, Long msisdn, Long greetingId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = greetingServiceApi.triggerUpsReminder(referenceId, serviceCode, msisdn, greetingId, (long)channelId);
			responseCode = resp.getCode();
			logger.info("Renewal reminder greeting greetingId: {}, msisdn: {} returned response code: {}", greetingId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Forces termination / delete of content in collection due renewal failed over a duration. 
	 * <br>Only can be triggered using channelId = 6 (MUSIC-SUITE-DAEMON)
	 * @param msisdn
	 * @param downloadedContentId
	 * @return
	 * @throws ApiException
	 */
	public int forceTerminateContent(String referenceId, Long msisdn, Long downloadedContentId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedContentServicesApi
					.forceTerminate(referenceId, serviceCode, msisdn, downloadedContentId, (long) channelId, SmsConstants.FORCE_TERMINATE_RENEWAL_FAILED_REASON);
			responseCode = resp.getCode();
			logger.info("Force terminate content downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Forces termination / delete of bundle in collection due renewal failed over a duration.
	 * <br>Only can be triggered using channelId = 6 (MUSIC-SUITE-DAEMON)
	 * @param msisdn
	 * @param downloadedBundleId
	 * @return
	 * @throws ApiException
	 */
	public int forceTerminateBundle(String referenceId, Long msisdn, Long downloadedBundleId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = downloadedBundleServicesApi
					.forceTerminate(referenceId, msisdn, downloadedBundleId, (long) channelId, SmsConstants.FORCE_TERMINATE_RENEWAL_FAILED_REASON);
			responseCode = resp.getCode();
			logger.info("Force terminate bundle downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Forces termination / delete of greeting in collection due renewal failed over a duration.
	 * <br>Only can be triggered using channelId = 6 (MUSIC-SUITE-DAEMON)
	 * @param msisdn
	 * @param greetingId
	 * @return
	 * @throws ApiException
	 */
	public int forceTerminateGreeting(String referenceId, Long msisdn, Long greetingId) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = greetingServiceApi
					.forceTerminate(referenceId, serviceCode, greetingId, msisdn, (long) channelId, SmsConstants.FORCE_TERMINATE_RENEWAL_FAILED_REASON);
			responseCode = resp.getCode();
			logger.info("Force terminate greeting greetingId: {}, msisdn: {} returned response code: {}", greetingId, msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
	
	/**
	 * Forces termination / delete of profile in collection due specified reason. 
	 * <br>Delete profile extension only at API, delete profile at UPS
	 * <br>Only can be triggered using channelId = 6 (MUSIC-SUITE-DAEMON)
	 * @param referenceId
	 * @param msisdn
	 * @return
	 * @throws ApiException
	 */
	public int forceTerminateProfile(String referenceId, Long msisdn) throws ApiException {
		try {
			MDC.put("refId", referenceId);
			int responseCode = -1;
			ApiResponseBoolean resp = profileExtensionServicesApi
					.forceTerminate(referenceId, serviceCode, msisdn, (long)channelId, SmsConstants.FORCE_TERMINATE_EMPTY_COLLECTION_REASON);
			responseCode = resp.getCode();
			logger.info("Force terminate profile msisdn: {} returned response code: {}", msisdn, responseCode);
			return responseCode;
		}
		finally {
			MDC.clear();
		}
	}
}