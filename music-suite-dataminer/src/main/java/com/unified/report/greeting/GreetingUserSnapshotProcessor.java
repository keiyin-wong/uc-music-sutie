package com.unified.report.greeting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class GreetingUserSnapshotProcessor
		implements ItemProcessor<GreetingUserSnapshotEntry, GreetingUserSnapshotEntry> {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public GreetingUserSnapshotEntry process(GreetingUserSnapshotEntry entry) throws Exception {
		logger.info(
				"Processing entry: snapshotDate={},subType={},activationStatus={},totalUser={},isMonthly={},recordCreateDate={},recordLastUpdate={} ",
				entry.getSnapshotDate(), entry.getSubType(), entry.getActivationStatus(),
				entry.getTotalUser(), entry.getIsMonthly(), entry.getRecordCreateDate(),
				entry.getRecordLastUpdate());
		return entry;
	}
}
