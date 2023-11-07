package com.unified.report.provisioning;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class ProvisioningTransactionSummaryProcessor implements ItemProcessor<ProvisioningTransactionSummaryEntry, ProvisioningTransactionSummaryEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public ProvisioningTransactionSummaryEntry process(ProvisioningTransactionSummaryEntry entry) throws Exception {
		try {
			if(entry.getRemark1() != null && !entry.getRemark1().contains("-")) {
				entry.setPriceAmount(Long.valueOf(entry.getRemark1()));
			}
			else {
				entry.setPriceAmount(null);
			}
		} catch (Exception e) {
			logger.error("Error parsing remark1 to priceAmount. Msg: {}", e);
		}
		
		logger.info("Processing entry: summaryDate={},serviceId={},serviceBundleId={},subType={},channel={},priceId={},priceAmount={},actionCode={},resultCode={},remark1={},remark2={},remark3={},remark4={},remark5={},transactionCount={},recordCreateDate={},recordLastUpdate={} ", 
				entry.getSummaryDate(),entry.getServiceId(),entry.getServiceBundleId(),entry.getSubType(),entry.getChannel(),entry.getPriceId(),entry.getPriceAmount(),entry.getActionCode(),entry.getResultCode(),entry.getRemark1(),entry.getRemark2(),entry.getRemark3(),entry.getRemark4(),entry.getRemark5(),entry.getTransactionCount(),entry.getRecordCreateDate(),entry.getRecordLastUpdate());
		return entry;
	}
}
