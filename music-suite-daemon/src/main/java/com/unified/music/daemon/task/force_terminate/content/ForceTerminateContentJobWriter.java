package com.unified.music.daemon.task.force_terminate.content;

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

public class ForceTerminateContentJobWriter implements ItemWriter<HashMap<String,Object>>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;

	@Override
	public void write(List<? extends HashMap<String,Object>> items) throws Exception {
			
		if(items.isEmpty()) {
			return;
		}
		
		logger.info("Fetched required force terminate content(s) due renewal failed of size: {} :{}, ", items.size(), items);
		try {
			for (HashMap<String, Object> hashmap : items) {
				final Long downloadedContentId = (Long) hashmap.get("downloadedContentId");
				final Long msisdn = (Long) hashmap.get("msisdn");
				final String referenceId = UUID.randomUUID().toString();
				MDC.put("refId", referenceId);
				if(downloadedContentId != null && msisdn != null) {
					logger.info("Initiating item: downloadedContentId: {}, msisdn: {}", downloadedContentId, msisdn);
					apiServices.forceTerminateContent(referenceId, msisdn, downloadedContentId);	
				}
			}
		}
		finally {
			MDC.clear();
		}
	}

}
