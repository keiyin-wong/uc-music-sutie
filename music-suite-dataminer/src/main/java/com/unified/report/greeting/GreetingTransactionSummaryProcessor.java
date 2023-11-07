package com.unified.report.greeting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class GreetingTransactionSummaryProcessor implements ItemProcessor<GreetingTransactionSummaryEntry, GreetingTransactionSummaryEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public GreetingTransactionSummaryEntry process(GreetingTransactionSummaryEntry entry) throws Exception {
		logger.info("Processing entry: summaryDate={},serviceId={},servicePackageId={},subType={},channel={},priceId={},priceAmount={},actionCode={},resultCode={},isOriginalPrice={},duration={},transactionCount={},recordCreateDate={},recordLastUpdate={} ", 
				entry.getSummaryDate(),entry.getServiceId(),entry.getServicePackageId(),entry.getSubType(),entry.getChannel(),entry.getPriceId(),entry.getPriceAmount(),entry.getActionCode(),entry.getResultCode(),entry.getIsOriginalPrice(),entry.getDuration(),entry.getTransactionCount(),entry.getRecordCreateDate(),entry.getRecordLastUpdate());
		return entry;
	}
}
