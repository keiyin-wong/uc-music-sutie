package com.unified.music.marketing.daemon.task.downloadContent;

import java.util.List;
import java.util.UUID;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.daemon.services.ApiServices;

public class DownloadRequestWriter implements ItemWriter<DownloadRequest>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;

	@Override
	public void write(List<? extends DownloadRequest> downloadRequestList) throws Exception {
		
		for (DownloadRequest downloadRequest : downloadRequestList) {
			final String referenceId = UUID.randomUUID().toString();
			MDC.put("refId", referenceId);
			MDC.put("msisdn", downloadRequest.getMsisdn());
			int responseCode = apiServices.downloadRbtContentWrite(
					referenceId, downloadRequest.getMsisdn(), downloadRequest.getContentId(), 
					downloadRequest.getChannelId(), downloadRequest.getServicePackageId(),	downloadRequest.getExpiry());
			
			logger.info("Batch download of contentId: {}, msisdn: {}, returned response code: {}", 
					downloadRequest.getContentId(), downloadRequest.getMsisdn(), responseCode);
			MDC.clear();
		}
		
	}

}
