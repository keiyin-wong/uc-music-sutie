package com.unified.report.greeting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class PendingApprovePgSnapshotProcessor implements ItemProcessor<PendingApprovePgSnapshotEntry, PendingApprovePgSnapshotEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public PendingApprovePgSnapshotEntry process(PendingApprovePgSnapshotEntry entry) throws Exception {
		logger.info("Processing entry: snapshotDate={},subType={},pendingApprovePgCount={} ", 
				entry.getSnapshotDate(),entry.getSubType(),entry.getPendingApprovePgCount());
		return entry;
	}
}
