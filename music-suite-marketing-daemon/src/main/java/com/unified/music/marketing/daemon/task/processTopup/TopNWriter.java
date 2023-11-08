package com.unified.music.marketing.daemon.task.processTopup;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.unified.batch.file.writer.CustomFlatFileItemWriter;
import com.unified.music.marketing.daemon.DaemonUpsMapper;

public class TopNWriter extends CustomFlatFileItemWriter{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	@Qualifier(value="daemonUpsMapper")
	private DaemonUpsMapper daemonUpsMapper;
	
	@Value("${processValidTopup.output.filter.topN.entry.percentage:10}")
	private long topNEntryPercentage;
	
	

	@Override
	public String doWrite(List items) {
		long sizeToExtract = (long) Math.ceil(  items.size() / 100.0 * this.topNEntryPercentage ); 
		
		logger.info("List size: {}, top N to extract: {}", items.size(), sizeToExtract);
		
		List<TopupEntry> topupEntries = items;
		Set<Long> uniqueMsisdnSet = new HashSet<>();
		List<Map<String, String>> topNList = topupEntries.stream()
				.sorted(Comparator.comparingLong(TopupEntry::getTopupAmount).reversed())
				.filter(e -> uniqueMsisdnSet.add(e.getMsisdn())) // filter duplicate MSISDN
				.limit(sizeToExtract)
				.map(e -> this.mapToDsaa(e.getMsisdn()))
				.filter(e -> e != null)
				.collect(Collectors.toList());
		

		return super.doWrite(topNList);
	}


	private Map<String, String> mapToDsaa(long msisdn){
		// load DSAA profile from database
		
//		Celcom DSAA increment file:		     
//		billing_subscriber_id|msisdn|status|service_type|subscriber_type|pay_type|brand|product_id|product_name|customer_nationality|race|date_of_birth|gender|customer_city|customer_state|customer_postal|customer_id_type|citizenship|activation_date|activation_type|activation_mnp_operator|disconnection_date|disconnection_type|disconnection_reason|churn_mnp_operator
//		216583201025082365|0197448556|ACTIVE|PREPAID|CELCOM CUSTOMER|PREPAID|XPAX|225129|CELCOM XPAX|UNKNOWN|OTHERS|2000-08-10 00:00:00|NA|NA|UNKNOWN|83400|NEW NRIC|Citizen|2016-01-20 21:39:52|NEW|UNKNOWN|NULL|UNKNOWN|UNKNOWN|UNKNOWN
		Map<String, String> dsaaProfile = null;
		try {
			dsaaProfile = this.daemonUpsMapper.getDsaaProfileByMsisdn("" + msisdn);
		} catch (SQLException e) {
			logger.warn("failed to load DSAA profile: {}", msisdn, e);
		}
		
		logger.info("dsaaProfile extracted = {}", dsaaProfile );
		return dsaaProfile;
	}

	
	

}
