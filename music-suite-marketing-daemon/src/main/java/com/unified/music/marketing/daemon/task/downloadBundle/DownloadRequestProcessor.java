package com.unified.music.marketing.daemon.task.downloadBundle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.marketing.daemon.DaemonMapper;

public class DownloadRequestProcessor implements ItemProcessor<DownloadRequest, DownloadRequest> {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${batchDownloadBundle.nonSubOnly:true}")
	private boolean nonSubOnly;
	
	@Autowired
	@Qualifier(value="daemonMapper")
	private DaemonMapper daemonMapper;

	@Override
	public DownloadRequest process(DownloadRequest request) throws Exception {
		
		if(nonSubOnly && daemonMapper.getSubscriptionCountByMsisdnAndServiceId(request.getMsisdn(), 1) > 0){
			logger.warn("nonSubOnly = true, and msisdn is already subscriber, skip download: {}", request.getMsisdn());
			return null;
		}else{
			return request;
		}
		
	}

}
