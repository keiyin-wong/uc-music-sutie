package com.unified.music.batch.profile.services;

import javax.annotation.PostConstruct;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.api_client.invoker.ApiClient;
import com.unified.api_client.invoker.ApiException;
import com.unified.music.api_client.BundleServicesApi;
import com.unified.music.api_client.DownloadedBundleServicesApi;
import com.unified.music.api_client.DownloadedContentServicesApi;
import com.unified.music.api_client.model.ApiResponseBoolean;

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
	
	private static final String serviceCode = "rbt"; 
	
	private DownloadedBundleServicesApi downloadedBundleServicesApi = null;
	private DownloadedContentServicesApi downloadedContentServicesApi = null;
	
	@PostConstruct
	public void init() {
		ApiClient apiClient = new ApiClient();
		apiClient.setBasePath(url);
		
		downloadedBundleServicesApi = new DownloadedBundleServicesApi(apiClient);
		downloadedContentServicesApi = new DownloadedContentServicesApi(apiClient);
	}
	
	/**
	 * @param referenceId
	 * @param msisdn
	 * @param existingContentId
	 * @param newContentId
	 * @return
	 * @throws ApiException
	 */
	public int replaceContentInDownloadedBundle(String referenceId, long msisdn, long existingContentId, long newContentId) throws ApiException {
		int responseCode = -1;
		
		ApiResponseBoolean resp = downloadedBundleServicesApi.replaceContentSystem(referenceId, serviceCode, msisdn,
				existingContentId, newContentId);
		responseCode = resp.getCode();
		if(responseCode == 0) {
			logger.info("Success replace content in downloadedBundle of msisdn: {}, existingContentId: {}, newContentId: {}", 
					msisdn, existingContentId, newContentId);
		}
		else {
			logger.warn("Replace content in downloadedBundle failed, returned response code: {}, message: {}", 
					responseCode, resp.getMessage());
		}
		return responseCode;	
	}
	
	public int replaceContentInDownloadedContent(String referenceId, long msisdn, long existingContentId, long newContentId) throws ApiException {
		int responseCode = -1;
		
		ApiResponseBoolean resp = downloadedContentServicesApi.replaceContentSystem(referenceId, serviceCode, msisdn,
				existingContentId, newContentId);
		responseCode = resp.getCode();
		if(responseCode == 0) {
			logger.info("Success replace content in downloadedContent of msisdn: {}, existingContentId: {}, newContentId: {}", 
					msisdn, existingContentId, newContentId);
		}
		else {
			logger.warn("Replace content in downloadedContent failed, returned response code: {}, message: {}", 
					responseCode, resp.getMessage());
		}
		return responseCode;	
	}
}


