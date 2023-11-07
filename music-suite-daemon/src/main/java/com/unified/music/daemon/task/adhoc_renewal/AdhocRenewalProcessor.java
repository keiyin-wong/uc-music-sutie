package com.unified.music.daemon.task.adhoc_renewal;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

public class AdhocRenewalProcessor implements ItemProcessor<AdhocRenewalRequest, AdhocContentRenewalRequest>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	@Qualifier(value="adhocRenewalMapper")
	private AdhocRenewalMapper adhocRenewalMapper;
	
	@Value("${adhocRenewalFile.renewal.interval.day:30}")
	private int renewalDayInterval;
	
	@Value("${adhocRenewalFile.renewal.immediate.expiry:false}")
	private Boolean isAdhocRenewalImmediateExpiry;
	
	@Override
	public AdhocContentRenewalRequest process(AdhocRenewalRequest adhocRenewalRequest) throws Exception {
		
		AdhocContentRenewalRequest contentRequest = new AdhocContentRenewalRequest();
		
		contentRequest.setMsisdn(adhocRenewalRequest.getMsisdn());
		
		List<Long> contentIdList = 
				this.adhocRenewalMapper.getDownloadedContentIdForRenewalByMsisdn(
						Long.valueOf(adhocRenewalRequest.getMsisdn()), renewalDayInterval, isAdhocRenewalImmediateExpiry);		
		if(contentIdList != null && !contentIdList.isEmpty()){
			contentRequest.setContentIdList(contentIdList);
		}
		
		List<Long> bundleIdList = 
				this.adhocRenewalMapper.getDownloadedBundleIdForRenewalByMsisdn(
						Long.valueOf(adhocRenewalRequest.getMsisdn()), renewalDayInterval, isAdhocRenewalImmediateExpiry);		
		if(bundleIdList != null && !bundleIdList.isEmpty()){
			contentRequest.setBundleIdList(bundleIdList);
		}
		
		List<Long> greetingIdList = 
				this.adhocRenewalMapper.getGreetingIdForRenewalByMsisdn(
						Long.valueOf(adhocRenewalRequest.getMsisdn()), renewalDayInterval, isAdhocRenewalImmediateExpiry);		
		if(greetingIdList != null && !greetingIdList.isEmpty()){
			contentRequest.setGreetingIdList(greetingIdList);
		}
		
		if((contentIdList != null && !contentIdList.isEmpty()) 
				|| (bundleIdList != null && !bundleIdList.isEmpty()) 
				|| (greetingIdList != null && !greetingIdList.isEmpty())){
			return contentRequest;
		}else{
			logger.info("MSISDN without expired content: {}", adhocRenewalRequest.getMsisdn());
			return null;
		}
	}
	
}
