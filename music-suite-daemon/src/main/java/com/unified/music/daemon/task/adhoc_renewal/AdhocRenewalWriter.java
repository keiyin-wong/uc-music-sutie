package com.unified.music.daemon.task.adhoc_renewal;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import javax.annotation.PostConstruct;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.daemon.services.ApiServices;

public class AdhocRenewalWriter implements ItemWriter<AdhocContentRenewalRequest>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;
	
	@Value("${renewal.content.threads.count:}")
	private int threadCount = 5;
	
	private ExecutorService executor = null;
	
	@PostConstruct
	public void init(){
		executor = Executors.newFixedThreadPool(threadCount);
	}

	public void oldWrite(List<? extends HashMap<String,Object>> items) throws Exception {

		Long downloadedContentId = null;
		Long msisdn = null;

		if(!items.isEmpty()) {
			logger.info("Fetched required renewal content(s) of size: {} :{}, ", items.size(), items);
			List<Callable<Integer>> callableTransaction = new Vector<Callable<Integer>>();
			try {
				for (HashMap<String, Object> hashmap : items) {
					for (String fieldName : hashmap.keySet()) {
						switch(fieldName){
							case "downloadedContentId":
								downloadedContentId = (Long)hashmap.get(fieldName);
								break;
							case "msisdn":
								msisdn = (Long)hashmap.get(fieldName);
								break;
							default:
								break;
						}
					}
					String referenceId = UUID.randomUUID().toString();
					MDC.put("refId", referenceId);
					if(downloadedContentId != null && msisdn != null) {
						logger.info("Initiating item: downloadedContentId: {}, msisdn: {}", downloadedContentId, msisdn);
						
						final long finalMsisdn = msisdn;
						final long finalDownloadedContent = downloadedContentId;
						callableTransaction.add(new Callable<Integer>() {
							@Override
							public Integer call() throws Exception {
								int responseCode = apiServices.renewalContentWrite(referenceId, finalMsisdn, finalDownloadedContent);
//								logger.info("downloadedContentId: {}, msisdn: {} returned response code: {}", finalDownloadedContent, finalMsisdn, responseCode);
								return responseCode;
							}
						});
					}
				}
			}
			finally {
				MDC.clear();
			}
			List<Future<Integer>> futureResults = executor.invokeAll(callableTransaction);
			logger.info("Batch done. size = {}", futureResults.size());
		}
		
	}

	@Override
	public void write(List<? extends AdhocContentRenewalRequest> contentRenewalRequestList) throws Exception {
		
		try{		
			for (AdhocContentRenewalRequest adhocContentRenewalRequest : contentRenewalRequestList) {
				final Long msisdn = Long.valueOf( adhocContentRenewalRequest.getMsisdn() );
				logger.info("MSISDN = {}, contentIdList = {}, bundleIdList = {}", 
						msisdn, adhocContentRenewalRequest.getContentIdList(), adhocContentRenewalRequest.getBundleIdList());
				
				if(adhocContentRenewalRequest.getContentIdList() != null){
					for (final Long downloadedContentId : adhocContentRenewalRequest.getContentIdList()) {
						final String referenceId = UUID.randomUUID().toString();
						
						int responseCode = apiServices.renewalContentWrite(referenceId, msisdn, downloadedContentId);
						MDC.put("refId", referenceId);
						logger.info("downloadedContentId: {}, msisdn: {} returned response code: {}", downloadedContentId, msisdn, responseCode);
						
					}
				}
				
				
				if(adhocContentRenewalRequest.getBundleIdList() != null){
					for (final Long downloadedBundleId : adhocContentRenewalRequest.getBundleIdList()) {
						final String referenceId = UUID.randomUUID().toString();
											
						int responseCode = apiServices.renewalBundleWrite(referenceId, msisdn, downloadedBundleId);
						MDC.put("refId", referenceId);
						logger.info("downloadedBundleId: {}, msisdn: {} returned response code: {}", downloadedBundleId, msisdn, responseCode);
						
					}
				}
				
				if(adhocContentRenewalRequest.getGreetingIdList() != null){
					for (final Long greetingId : adhocContentRenewalRequest.getGreetingIdList()) {
						final String referenceId = UUID.randomUUID().toString();
											
						int responseCode = apiServices.renewalGreetingWrite(referenceId, msisdn, greetingId);
						MDC.put("refId", referenceId);
						logger.info("greetingId: {}, msisdn: {} returned response code: {}", greetingId, msisdn, responseCode);
						
					}
				}
			}
		}finally{
			MDC.clear();
		}
		
		
		
	}

}
