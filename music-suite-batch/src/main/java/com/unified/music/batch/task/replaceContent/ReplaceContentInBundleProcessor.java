package com.unified.music.batch.task.replaceContent;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.batch.repository.CustomMapper;
import com.unified.music.batch.services.DummyApiService;

@Component
public class ReplaceContentInBundleProcessor implements ItemProcessor<ReplaceContentInBundleRequest, ReplaceContentInBundleResult>{

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private DummyApiService apiService;
	
	@Autowired
	private CustomMapper mapper;
	
	@Override
	public ReplaceContentInBundleResult process(ReplaceContentInBundleRequest item) throws Exception {
		int responseCode = sendApiReplaceContentRequest(item);
		
		ReplaceContentInBundleResult result = new ReplaceContentInBundleResult();
		result.setBundleId(item.getBundleId());
		result.setExistingContentId(item.getExistingContentId());
		result.setNewContentId(item.getNewContentId());
		result.setResultCode(responseCode);
		return result;
	}
	
	private int sendApiReplaceContentRequest(ReplaceContentInBundleRequest request) throws ApiException, SQLException {
		List<Long> itemIdList = getItemIdList(request);
		logger.info("Matched itemId: {}", itemIdList);
		
		int responseCode = -1;
		for(long itemId : itemIdList){
			final String referenceId = UUID.randomUUID().toString();
			responseCode = apiService.replaceContentInBundle(referenceId, request.getBundleId(), itemId, 
					request.getExistingContentId(), request.getNewContentId());		
		}
		return responseCode;
	}
	
	private List<Long> getItemIdList(ReplaceContentInBundleRequest request) throws SQLException {
		return mapper.getItemIdByBundleIdContentIdAndServiceId(request.getBundleId(), request.getExistingContentId(), 1L);
	}

}
