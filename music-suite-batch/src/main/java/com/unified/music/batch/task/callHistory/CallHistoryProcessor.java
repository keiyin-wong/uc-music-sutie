package com.unified.music.batch.task.callHistory;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

import com.unified.music.batch.services.DummyApiService;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.collection.Collection;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;

public class CallHistoryProcessor implements ItemProcessor<CallHistoryRequest, CallHistoryMapper> {

	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	private DummyApiService apiService;
	
	private boolean enableEncryption = false;
	
	private  AtomicInteger i = new AtomicInteger(0);
	

	@Override
	public CallHistoryMapper process(CallHistoryRequest item) throws Exception {
		
		Advertisement advertisement = new Advertisement();
		Collection collection = new Collection();
		advertisement.setId((long) -1);
		collection.setId((long) 1);
		Date startDate = null;
		Date endDate = null;
		int id = -1;
		Pattern pattern = Pattern.compile("\\d+");

		//read the parent file id and set it as host id
		File file = new File(item.getOriginateFilePath());
		String parent = file.getParent();
		Matcher m = pattern.matcher(parent);
		while(m.find()) {
			id = Integer.parseInt(m.group());
		}
		item.setHostId(id);
		
		CallHistory req = new CallHistory();
	
		//if date is 0, set it to current date
        if(item.getRbtPromptStartTime().contentEquals("0")) {
        	startDate = new Date();
		} else {
			startDate = new SimpleDateFormat("yyyyMMdd HHmmss").parse(item.getRbtPromptStartTime());
			endDate = new SimpleDateFormat("yyyyMMdd HHmmss").parse(item.getRbtPromptEndTime());
		}
        
		req.setReferenceId(item.getReferenceId());
		req.setCallerMsisdn(item.getCallerMsisdn());
		req.setCalleeMsisdn(item.getCalleeMsisdn());
		req.setServiceId(1);
		req.setResultCode(0);
		req.setAdvertisementId(advertisement.getId());
		req.setCollection(collection);
		req.setStartPlayDatetime(startDate);
		req.setEndPlayDatetime(endDate);
		req.setHostId(item.getHostId());
		
		log.info("Processing item from file: {}", req);
		
		apiService.callHistoryMapper.insert(req);
		
		i.addAndGet(1);
		
		log.info("path: {}",item.getOriginateFilePath());
		log.info("Inserted item from file: {}", req);
		

		log.info("total: {} ", i);
		return null; 
	}


	public DummyApiService getApiService() {
		return apiService;
	}

	public void setApiService(DummyApiService apiService) {
		this.apiService = apiService;
	}
	public boolean isEnableEncryption() {
		return enableEncryption;
	}

	public void setEnableEncryption(boolean enableEncryption) {
		this.enableEncryption = enableEncryption;
	}

}
