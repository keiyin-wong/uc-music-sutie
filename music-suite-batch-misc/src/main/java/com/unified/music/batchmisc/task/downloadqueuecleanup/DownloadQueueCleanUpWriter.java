package com.unified.music.batchmisc.task.downloadqueuecleanup;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.batchmisc.service.ErrorCode;
import com.unified.music.entities.downloadqueue.DownloadQueue;

public class DownloadQueueCleanUpWriter implements ItemWriter<DownloadQueue>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	DownloadQueueCleanUpService downloadQueueCleanUpService;


	@Override
	public void write(List<? extends DownloadQueue> items) throws Exception {
		
		logger.info("Fetched required clean up download queue(s) of size: {}", items.size());
		logger.info("downloadQueues: {}", items);
		logger.info("Attempt to simulate charging callback with errorCode: {}, errorDescription: {}",
				ErrorCode.CHARGING_SUBSCRIPTION_FAIL.getCode(), ErrorCode.CHARGING_SUBSCRIPTION_FAIL.getMessage());
		if(downloadQueueCleanUpService.simulateApiCallbacks(items) != ErrorCode.GENERIC_SUCCESS) {
			logger.info("Simulate charging callback attempt failed. Purging manually via SQL.");
			downloadQueueCleanUpService.purgeDownloadQueues(items);	
		}
		
	}
	
}
