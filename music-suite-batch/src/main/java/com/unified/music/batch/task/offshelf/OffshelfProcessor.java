package com.unified.music.batch.task.offshelf;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.api_client.model.ApiResponseBoolean;
import com.unified.music.batch.services.DummyApiService;

public class OffshelfProcessor implements ItemProcessor<OffshelfRequest, OffshelfResult>{

	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private DummyApiService apiService;
	
	private boolean enableEncryption = false;

	@Override
	public OffshelfResult process(OffshelfRequest req) throws Exception {
		log.info("Processing item from file: {}", req);
		ApiResponseBoolean resp = apiService.contentServicesApi.offShelf(req.getReferenceId(), req.getContentId());
		
		int responseCode = resp.getCode();
		
		OffshelfResult result = new OffshelfResult(req.getContentId(), responseCode);
		
		log.info("Processor result: {}", req);
		return result;
	}
	
	
	public boolean isEnableEncryption() {
		return enableEncryption;
	}

	public void setEnableEncryption(boolean enableEncryption) {
		this.enableEncryption = enableEncryption;
	}


	public DummyApiService getApiService() {
		return apiService;
	}


	public void setApiService(DummyApiService apiService) {
		this.apiService = apiService;
	}

	
}
