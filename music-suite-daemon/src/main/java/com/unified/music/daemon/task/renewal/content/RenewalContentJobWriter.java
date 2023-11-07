package com.unified.music.daemon.task.renewal.content;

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

public class RenewalContentJobWriter implements ItemWriter<HashMap<String,Object>>{
	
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

	@Override
	public void write(List<? extends HashMap<String,Object>> items) throws Exception {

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

}
