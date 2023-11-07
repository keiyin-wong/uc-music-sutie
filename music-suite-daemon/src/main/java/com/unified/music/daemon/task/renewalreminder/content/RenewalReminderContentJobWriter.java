package com.unified.music.daemon.task.renewalreminder.content;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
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

public class RenewalReminderContentJobWriter implements ItemWriter<HashMap<String,Object>>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;
	
	@Value("${renewal.reminder.content.threads.count:}")
	private int threadCount = 5;
	
	private ExecutorService executor = null;
	
	@PostConstruct
	public void init() {
		executor = Executors.newFixedThreadPool(threadCount);
	}

	@Override
	public void write(List<? extends HashMap<String,Object>> items) throws Exception {
		
		if(items.isEmpty()) {
			return;
		}

		logger.info("Fetched required reminder content(s) of size: {} :{}, ", items.size(), items);
		List<Callable<Integer>> callableTransaction = new ArrayList<>();
		try {
			for (HashMap<String, Object> hashmap : items) {
				final Long downloadedContentId = (Long) hashmap.get("downloadedContentId");
				final Long msisdn = (Long) hashmap.get("msisdn");

				final String referenceId = UUID.randomUUID().toString();
				MDC.put("refId", referenceId);
				if(downloadedContentId != null && msisdn != null) {
					logger.info("Initiating item: downloadedContentId: {}, msisdn: {}", downloadedContentId, msisdn);
					callableTransaction.add(new Callable<Integer>() {

						@Override
						public Integer call() throws Exception {
							return apiServices.renewalReminderContentWrite(referenceId, msisdn, downloadedContentId);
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
