package com.unified.music.batchmisc.task.onshelf;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.batchmisc.service.ApiService;

public class OnShelfWriter implements ItemWriter<Long>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	ApiService apiService;

	@Override
	public void write(List<? extends Long> items) throws Exception {
		
		logger.info("Fetched eligible onShelf content(s) of size: {}", items.size());
		logger.info("Eligible contentIds: {}", items);
		
		for (Long contentId : items) {
			String referenceId = UUID.randomUUID().toString();
			MDC.put("refId", referenceId);
			apiService.onShelf(referenceId, contentId);
		}
		
	}

	
}
