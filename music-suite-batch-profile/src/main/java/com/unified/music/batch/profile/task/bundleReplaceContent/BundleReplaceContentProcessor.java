package com.unified.music.batch.profile.task.bundleReplaceContent;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.batch.profile.CustomMapper;
import com.unified.music.batch.profile.services.ApiServices;

public class BundleReplaceContentProcessor implements ItemProcessor<BundleReplaceContentRequest, BundleReplaceContentRequest>{

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private CustomMapper mapper;
	
	@Autowired
	private ApiServices apiServices;
	
	@Value("${bundleReplaceContent.processor.replaceCore}")
	private Boolean isReplaceCore;

	@Override
	public BundleReplaceContentRequest process(BundleReplaceContentRequest item) throws Exception {
		int responseCode = sendApiReplaceContentRequest(item);
		
//		Bundle requests must generate input file to music-suite-batch if flag is set, requested by engineers
		if(isReplaceCore) {
			if(responseCode != 0) {
				logger.warn("Proceeding generate output despite hit validation error responseCode: {} for item: {}", responseCode, item.toString());
			}
			return item;
		}
		else {
			return null;
		}
	}
	
	private int sendApiReplaceContentRequest(BundleReplaceContentRequest request) throws ApiException, SQLException {
		
		List<Long> msisdnList = getMsisdnList(request);
		logger.info("Matched msisdn: {}", msisdnList);
		
		int responseCode = -1;
		for(Long msisdn : msisdnList) {
			final String referenceId = UUID.randomUUID().toString();
			MDC.put("refId", referenceId);
			MDC.put("msisdn", msisdn);
			responseCode = apiServices.replaceContentInDownloadedBundle(referenceId, msisdn, request.getExistingContentId(),
					request.getNewContentId());
			MDC.clear();
		}
		
		
		return responseCode;
	}
	
	private List<Long> getMsisdnList(BundleReplaceContentRequest request) throws SQLException{
		return mapper.getMsisdnByBundleIdContentIdAndServiceId(request.getBundleId(), request.getExistingContentId(), 1L);
	}
	
}
