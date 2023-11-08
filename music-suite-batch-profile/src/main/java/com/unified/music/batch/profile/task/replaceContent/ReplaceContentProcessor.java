package com.unified.music.batch.profile.task.replaceContent;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.batch.profile.CustomMapper;
import com.unified.music.batch.profile.services.ApiServices;
import com.unified.music.batch.profile.task.replaceContent.ReplaceContentRequest;

public class ReplaceContentProcessor implements ItemProcessor<ReplaceContentRequest, ReplaceContentRequest>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private CustomMapper mapper;
	
	@Autowired
	private ApiServices apiServices;

	@Override
	public ReplaceContentRequest process(ReplaceContentRequest item) throws Exception {
		int responseCode = sendApiReplaceContentRequest(item);
		if(responseCode == 0) {
			return item;
		}
		else {
			return null;
		}
	}
	
	private int sendApiReplaceContentRequest(ReplaceContentRequest request) throws ApiException, SQLException {
		
		List<Long> msisdnList = getMsisdnList(request);
		logger.info("Matched msisdn: {}", msisdnList);
		
		int responseCode = -1;
		for(Long msisdn : msisdnList) {
			final String referenceId = UUID.randomUUID().toString();
			MDC.put("refId", referenceId);
			MDC.put("msisdn", msisdn);
			responseCode = apiServices.replaceContentInDownloadedContent(referenceId, msisdn, request.getExistingContentId(),
					request.getNewContentId());
			MDC.clear();
		}
		
		
		return responseCode;
	}
	
	private List<Long> getMsisdnList(ReplaceContentRequest request) throws SQLException{
		return mapper.getMsisdnByBundleIdContentIdAndServiceId(null, request.getExistingContentId(), 1L);
	}

}
