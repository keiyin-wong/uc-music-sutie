package com.unified.report.subscriber;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class SubscriberSummaryProcessor implements ItemProcessor<SubscriberSummaryEntry, SubscriberSummaryEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public SubscriberSummaryEntry process(SubscriberSummaryEntry entry) throws Exception {
		logger.info("Processing entry: summaryDate={},serviceId={},serviceBundleId={},subType={},status={},subscriberCount={},recordCreateDate={},recordLastUpdate={} ", 
				entry.getSummaryDate(),entry.getServiceId(),entry.getServiceBundleId(),entry.getSubType(),entry.getStatus(),entry.getSubscriberCount(),entry.getRecordCreateDate(),entry.getRecordLastUpdate());
		return entry;
	}
}
