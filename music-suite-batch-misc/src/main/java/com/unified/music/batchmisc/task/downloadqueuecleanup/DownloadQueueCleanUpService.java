package com.unified.music.batchmisc.task.downloadqueuecleanup;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.batchmisc.repository.DownloadQueueCleanUpMapper;
import com.unified.music.batchmisc.service.ApiService;
import com.unified.music.batchmisc.service.ErrorCode;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.downloadqueue.DownloadQueue;

@Service
public class DownloadQueueCleanUpService {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	DownloadQueueCleanUpMapper mapper;
	
	@Autowired
	ApiService apiService;
	
	@Value("${downloadqueue.cleanup.purge.thread.count:5}")
	private int threadCount;
	
	private ExecutorService executor = null;
	
	@PostConstruct
	public void init(){
		executor = Executors.newFixedThreadPool(threadCount);
	}
	
	/**
	 * Batch deletes download queue records based on download_queue.id
	 * @param downloadQueues
	 * @throws SQLException
	 */
	protected void purgeDownloadQueues(List<? extends DownloadQueue> downloadQueues) throws SQLException {
		for (DownloadQueue downloadQueue : downloadQueues) {
			logger.info("Purging download queue id: {} of msisdn: {}, recordCreateDate: {}",
					downloadQueue.getId(), downloadQueue.getMsisdn(), downloadQueue.getCreatedDate());
			mapper.deleteDownloadQueueById((long)downloadQueue.getId());
		}
	}


	/**
	 * Simulates callback to music-suite-api after UPS failed at subscribe operation
	 * @param downloadQueues
	 * @return 0 for success. Returns -1 if any API response is not success and stops next pending operation
	 * @throws ApiException
	 * @throws SQLException
	 * @throws InterruptedException
	 * @throws ExecutionException
	 */
	protected ErrorCode simulateApiCallbacks(List<? extends DownloadQueue> downloadQueues) throws SQLException, InterruptedException, ExecutionException {
		List<Callable<Integer>> callableTransaction = new ArrayList<>();
		List<ChargingQueue> chargingQueues = new ArrayList<>();
		
		try {
			for (DownloadQueue downloadQueue : downloadQueues) {
				chargingQueues = mapper.getChargingQueueByProfileMsisdnAndContentId(downloadQueue.getMsisdn(), downloadQueue.getContentId());
				if(chargingQueues.isEmpty()) {
					logger.info("Simulating callback to music-suite-api failed due to no records in charging_queue for msisdn: {}", 
							downloadQueue.getMsisdn());
					break;
				}
			}
			

			chargingQueues.stream().forEach(chargingQueue -> {
				logger.info("chargingQueue: {}", chargingQueue);
				logger.info("Simulating callback to music-suite-api of msisdn: {}, transactionId: {}", 
						chargingQueue.getProfileMsisdn(), chargingQueue.getTransactionId());
				
				String referenceId = UUID.randomUUID().toString();
				MDC.put("refId", referenceId);
				callableTransaction.add(new Callable<Integer>() {
					@Override
					public Integer call() throws Exception {
						int result = apiService.chargingCallback(referenceId, chargingQueue.getProfileMsisdn(), 
								chargingQueue.getTransactionId(), chargingQueue.getExternalBillId(), 
								ErrorCode.CHARGING_SUBSCRIPTION_FAIL.getCode(),
								ErrorCode.CHARGING_SUBSCRIPTION_FAIL.getMessage());
						if(!ErrorCode.GENERIC_SUCCESS.getCode().equals(result)) {
							logger.info("Simulating callback to music-suite-api failed: msisdn: {}, transactionId: {}, resultCode: {}", 
									chargingQueue.getProfileMsisdn(), chargingQueue.getTransactionId(), result);
						}
						return result;
					}
				});
			});
		}
		finally {
			MDC.clear();
		}
		
		if(callableTransaction.isEmpty()) {
			logger.info("No API calls done.");
			return ErrorCode.GENERIC_FAIL;
		}
		
		List<Future<Integer>> futureResults = executor.invokeAll(callableTransaction);
		logger.info("Batch done. size = {}", futureResults.size());
		
		if(futureResults.isEmpty()) {
			logger.info("No API calls done.");
			return ErrorCode.GENERIC_FAIL;
		}
		
		for(Future<Integer> futureResult : futureResults) {
			if(futureResult.get().equals(ErrorCode.GENERIC_SUCCESS.getCode())) {
				logger.info("API calls have failures. API failed response code: {}", futureResult.get());
				return ErrorCode.GENERIC_FAIL;
			}
		}
		
		return ErrorCode.GENERIC_SUCCESS;
	}
	
	
}
