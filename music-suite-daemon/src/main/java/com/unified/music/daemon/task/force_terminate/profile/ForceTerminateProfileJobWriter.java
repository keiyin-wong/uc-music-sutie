package com.unified.music.daemon.task.force_terminate.profile;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.daemon.constants.SmsConstants;
import com.unified.music.daemon.services.ApiServices;

public class ForceTerminateProfileJobWriter implements ItemWriter<HashMap<String,Object>>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;

	@Override
	public void write(List<? extends HashMap<String,Object>> items) throws Exception {
		if(items.isEmpty()) {
			return;
		}
		logger.info("Fetched required force terminate profile(s) due empty collection of size: {} :{}, ", items.size(), items);
		try {
			for (HashMap<String, Object> hashmap : items) {
				final Long msisdn = (Long) hashmap.get("msisdn");
				final String referenceId = UUID.randomUUID().toString();
				MDC.put("refId", referenceId);
				if(msisdn != null) {
					logger.info("Initiating item: msisdn: {}", msisdn);
					apiServices.forceTerminateProfile(referenceId, msisdn);	
				}
			}
		}
		finally {
			MDC.clear();
		}
		
	}

}
