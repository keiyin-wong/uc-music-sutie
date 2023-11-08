package com.unified.music.marketing.daemon.task.downloadInvitation;

import java.util.Calendar;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.marketing.daemon.DaemonMapper;

public class DownloadInvitationProcessor implements ItemProcessor<DownloadInvitation, DownloadInvitation> {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${batchInvitation.nonSubOnly:true}")
	private boolean nonSubOnly;
	
	@Autowired
	@Qualifier(value="daemonMapper")
	private DaemonMapper daemonMapper;
	
	@Value("${batchInvitation.terminated.user.cooldown:14}")
	private int terminatedUserCooldown;

	@Override
	public DownloadInvitation process(DownloadInvitation request) throws Exception {
		
		if(nonSubOnly && daemonMapper.getSubscriptionCountByMsisdnAndServiceId(request.getMsisdn(), 1) > 0){
			logger.warn("nonSubOnly = true, and msisdn is already subscriber, skip download: {}", request.getMsisdn());
			return null;
		}else if(nonSubOnly){
			Date lastArchived = daemonMapper.getLastestDownloadedArchivedDate(request.getMsisdn());
			
			Calendar c = Calendar.getInstance();
			c.add(Calendar.DATE, -this.terminatedUserCooldown);
			
			Date cooldownThreshold = c.getTime();
			
			if(lastArchived != null && lastArchived.after(cooldownThreshold)){
				logger.warn("nonSubOnly = true, and msisdn still within cooldown: {}", request.getMsisdn());
				return null;
			}else{
				return request;
			}			
		}else{
			return request;
		}
		
	}

}
