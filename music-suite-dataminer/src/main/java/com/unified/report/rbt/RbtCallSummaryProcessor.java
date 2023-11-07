package com.unified.report.rbt;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class RbtCallSummaryProcessor implements ItemProcessor<RbtCallSummaryEntry, RbtCallSummaryEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public RbtCallSummaryEntry process(RbtCallSummaryEntry entry) throws Exception {
		logger.info("Processing entry: summaryDate={},subType={},durationInSeconds={},rbtDurationInSeconds={},nonRbtDurationInSeconds={},resultCode={},transactionCount={},hostId={},recordCreateDate={},recordLastUpdate={} ", 
				entry.getSummaryDate(),entry.getSubType(),entry.getDurationInSeconds(),entry.getRbtDurationInSeconds(),entry.getNonRbtDurationInSeconds(),entry.getResultCode(),entry.getTransactionCount(),entry.getHostId(),entry.getRecordCreateDate(),entry.getRecordLastUpdate());
		return entry;
	}
}
