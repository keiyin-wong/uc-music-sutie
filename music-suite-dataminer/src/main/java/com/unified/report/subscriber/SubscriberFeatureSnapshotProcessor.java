package com.unified.report.subscriber;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class SubscriberFeatureSnapshotProcessor implements ItemProcessor<SubscriberFeatureSnapshotEntry, SubscriberFeatureSnapshotEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public SubscriberFeatureSnapshotEntry process(SubscriberFeatureSnapshotEntry entry) throws Exception {
		logger.info("Processing entry: snapshotDate={},callerListUserCount={},callerListTotal={},callerGroupUserCount={},callerGroupTotal={},greetingUserCount={},"
				+ "greetingAsDefaultUserCount={},greetingApprovedTotal={},greetingActiveTotal={},globalScheduleUserCount={},globalScheduleTotal={},globalScheduleActiveTotal={} ", 
				entry.getSnapshotDate(),entry.getCallerListUserCount(),entry.getCallerListTotal(),entry.getCallerGroupUserCount(),entry.getCallerGroupTotal(),entry.getGreetingUserCount(),
				entry.getGreetingAsDefaultUserCount(),entry.getGreetingApprovedTotal(),entry.getGreetingActiveTotal(),entry.getGlobalScheduleUserCount(),entry.getGlobalScheduleTotal(),entry.getGlobalScheduleActiveTotal());
		return entry;
	}
}
