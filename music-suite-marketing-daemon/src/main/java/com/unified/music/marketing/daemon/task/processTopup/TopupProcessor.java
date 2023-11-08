package com.unified.music.marketing.daemon.task.processTopup;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.marketing.daemon.DaemonCmsMapper;
import com.unified.music.marketing.daemon.DaemonMapper;
import com.unified.music.marketing.daemon.DaemonUpsMapper;


public class TopupProcessor implements ItemProcessor<TopupEntry, TopupEntry>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	@Qualifier(value="daemonMapper")
	private DaemonMapper daemonMapper;
	
	@Autowired
	@Qualifier(value="daemonCmsMapper")
	private DaemonCmsMapper daemonCmsMapper;
	
	@Autowired
	@Qualifier(value="daemonUpsMapper")
	private DaemonUpsMapper daemonUpsMapper;
	
	@Value("${processTopup.nonSubOnly:true}")
	private boolean nonSubOnly;
	
	@Value("${processTopup.filterCmsBlacklist:true}")
	private boolean filterCmsBlacklist;
	
	@Value("${processTopup.dsaaAvailableOnly:true}")
	private boolean dsaaAvailableOnly;
	
	@Value("${processTopup.packagesToExclude:NA}")
	private String packagesToExclude;
	
	@Value("${processTopup.terminated.user.cooldown:14}")
	private int terminatedUserCooldown;
	
	@Value("${processTopup.topup.min.amount:1000}")
	private long topupMinAmount;
	
	private List<String> packagesToExcludeList;
	
	@PostConstruct
	public void init(){
		if (packagesToExclude != null && !packagesToExclude.isEmpty()) {
			this.packagesToExcludeList = Arrays.asList( StringUtils.split(packagesToExclude.toLowerCase(), "|") );
		}
	}
	
	
	@Override
	public TopupEntry process(TopupEntry request) throws Exception {
		
		request.setTopupAmount(request.getTopupAmount() / 100); // VOU file topup amount have 2 extra zero
		
		// filter topup lower than certain amount		
		if(request.getTopupAmount() < this.topupMinAmount){
			logger.info("Topup amount is NULL or lower than {}, skip: {}", this.topupMinAmount, request);
			return null;
		}
		// filter existing sub
		
		if(nonSubOnly && daemonMapper.getSubscriptionCountByMsisdnAndServiceId(request.getMsisdn(), 1) > 0){
			logger.info("nonSubOnly = true, and msisdn is already subscriber, skip download: {}", request.getMsisdn());
			return null;
		}
		
		// filter cooldown
		if(nonSubOnly){
			Date lastArchived = daemonMapper.getLastestDownloadedArchivedDate(request.getMsisdn());
			Date lastTerminated = daemonUpsMapper.getLastTerminatedDateByMsisdn(request.getMsisdn());
			
			Calendar c = Calendar.getInstance();
			c.add(Calendar.DATE, -this.terminatedUserCooldown);
			
			Date cooldownThreshold = c.getTime();
			
			if((lastArchived != null && lastArchived.after(cooldownThreshold)) || 
					(lastTerminated != null && lastTerminated.after(cooldownThreshold))){
				logger.info("nonSubOnly = true, and msisdn still within cooldown: {}", request.getMsisdn());
				return null;
			}
		}		
		
		// blacklist filtering
		if(filterCmsBlacklist && this.daemonCmsMapper.getBlacklistCountByMsisdnAndServiceId(request.getMsisdn(), 20) > 0){
			logger.info("filterCmsBlacklist = true, and msisdn is blacklisted: {}", request.getMsisdn());
			return null;
		}
		
		// filter package that is not allowed
		if(dsaaAvailableOnly){
			String userPackage = this.daemonUpsMapper.getPackageByMsisdn("" + request.getMsisdn());
			
			if(userPackage == null){
				logger.info("dsaaAvailableOnly = true, and msisdn's package not found, msisdn: {}", 
						request.getMsisdn());
				return null;
			}else if( this.packagesToExcludeList.contains( userPackage.toLowerCase() )){
				logger.info("dsaaAvailableOnly = true, and msisdn's package, msisdn: {}, package: {}", 
						request.getMsisdn(), userPackage);
				return null;
			}
			
		}
	
		
		return request;
	}
	
	
}
