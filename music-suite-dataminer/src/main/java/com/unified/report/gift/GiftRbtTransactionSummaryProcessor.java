package com.unified.report.gift;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

public class GiftRbtTransactionSummaryProcessor implements ItemProcessor<GiftRbtTransactionSummaryEntry, GiftRbtTransactionSummaryEntry>{

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public GiftRbtTransactionSummaryEntry process(GiftRbtTransactionSummaryEntry entry) throws Exception {
		logger.info("Processing entry: summaryDate={},serviceId={},servicePackageId={},senderMsisdn={},gifteeMsisdn={},subType={},channel={},contentId={},contentName={},artistId={},artistName={},cpId={},cpName={},musicLabelId={},musicLabelName={},priceId={},priceAmount={},actionCode={},resultCode={},langId{},isOriginalPrice={},duration={},transactionCount={},recordCreateDate={},recordLastUpdate={} ", 
				entry.getSummaryDate(),entry.getServiceId(),entry.getServicePackageId(),entry.getSenderMsisdn(),entry.getGifteeMsisdn(),entry.getSubType(),entry.getChannel(),entry.getContentId(),entry.getContentName(),entry.getArtistId(),entry.getArtistName(),entry.getCpId(),entry.getCpName(),entry.getMusicLabelId(),entry.getMusicLabelName(),entry.getPriceId(),entry.getPriceAmount(),entry.getActionCode(),entry.getResultCode(),entry.getLangId(),entry.getIsOriginalPrice(),entry.getDuration(),entry.getTransactionCount(),entry.getRecordCreateDate(),entry.getRecordLastUpdate());
		return entry;
	}
}
