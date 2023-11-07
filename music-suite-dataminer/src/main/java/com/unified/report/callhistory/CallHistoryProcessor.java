package com.unified.report.callhistory;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.collection.Collection;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;

@Component
public class CallHistoryProcessor implements ItemProcessor<CallHistoryRequest, CallHistoryRequest> {

	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	private  AtomicInteger i = new AtomicInteger(0);
	
	@Autowired
	private CallHistoryMapper callHistoryMapper;
	

	@Override
	public CallHistoryRequest process(CallHistoryRequest item) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HHmmss");
		
		Advertisement advertisement = new Advertisement();
		Collection collection = new Collection();
		collection.setId(Long.parseLong(item.getRbtPromptContentId()));
		advertisement.setId((long) -1);
		Date startDate = null;
		Date endDate = null;
		Date iamTimestamp = null;
		Date acmTimestamp = null;
		Date anmTimestamp = null;
		Date relTimestamp = null;
		Integer callDuration = null;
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
	
        if(item.getRbtPromptStartTime().contentEquals("0")) {
        	startDate = sdf.parse(item.getIamTimestamp());
		} else {
			
		}
        
        if(item.getRbtPromptEndTime().contentEquals("0")) {
        	endDate = sdf.parse(item.getIamTimestamp());
		} else {
			
		}
        
        try {
        	if(!item.getRbtPromptStartTime().equals("0")) {
        		startDate = sdf.parse(item.getRbtPromptStartTime());
        	}
        	if(!item.getRbtPromptEndTime().equals("0")) {
        		endDate = sdf.parse(item.getRbtPromptEndTime());
        	}
        	if(!item.getIamTimestamp().equals("0")) {
        		iamTimestamp = sdf.parse(item.getIamTimestamp());
        	}
        	if(!item.getAcmTimestamp().equals("0")) {
        		acmTimestamp = sdf.parse(item.getAcmTimestamp());
        	}
        	if(!item.getAnmTimestamp().equals("0")) {
        		anmTimestamp = sdf.parse(item.getAnmTimestamp());
        	}
        	if(!item.getRelTimestamp().equals("0")) {
        		relTimestamp = sdf.parse(item.getRelTimestamp());
        	}
			
		} catch (Exception e) {
			log.error("Error when parsing timestamp. Msg: {}", e);
		}
        
		req.setReferenceId(item.getReferenceId());
		req.setCallerMsisdn(item.getCallerMsisdn());
		req.setCalleeMsisdn(item.getCalleeMsisdn());
		req.setServiceId(1);
		req.setResultCode(item.getRbtApiCode());
		req.setAdvertisementId(advertisement.getId());
		req.setCollection(collection);
		req.setStartPlayDatetime(startDate);
		req.setEndPlayDatetime(endDate);
		req.setHostId(item.getHostId());
		req.setIamTimestamp(iamTimestamp);
		req.setAcmTimestamp(acmTimestamp);
		req.setAnmTimestamp(anmTimestamp);
		req.setRelTimestamp(relTimestamp);
		req.setCallDuration(item.getCallDuration());
		
		log.info("Processing item from file: {}", Arrays.asList(req.toString()),',');
		
		callHistoryMapper.insert(req);
		
		i.addAndGet(1);
		
		log.info("path: {}",item.getOriginateFilePath());
		log.info("Inserted item from file: {}", Arrays.asList(req.toString()),',');
		

		log.info("total: {} ", i);
		return null; 
	}
}
