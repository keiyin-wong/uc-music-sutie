package com.unified.report.blacklist;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class BlacklistFeatureSnapshotProcessor implements ItemProcessor<BlacklistFeatureSnapshotEntry, BlacklistFeatureSnapshotEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public BlacklistFeatureSnapshotEntry process(BlacklistFeatureSnapshotEntry entry) throws Exception {
		logger.info("Processing entry: snapshotDate={},featureId={},userCount={} ", 
				entry.getSnapshotDate(),entry.getFeatureId(),entry.getUserCount());
		return entry;
	}
}
