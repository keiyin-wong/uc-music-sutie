package com.unified.music.daemon.common;

import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.daemon.constants.SmsConstants;
import com.unified.music.daemon.services.DBServices;

public class SmsTimeCheckProcessor implements ItemProcessor<HashMap<String,Object>, HashMap<String,Object>>{

	@Autowired
	DBServices dbServices;
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	/**
	 * <p> This processor is to remove possibility that item reader scan once and job is running very long.
	 * <p> Time now must be in between SMS start and end time to proceed to writer.
	 *
	 */
	@Override
	public HashMap<String, Object> process(HashMap<String, Object> item) throws Exception {
		
		
		LocalTime smsStartTime = dbServices.getStartOrEndTimeByConstant(SmsConstants.SYS_PARA_SMS_START_TIME);
		
		LocalTime smsEndTime = dbServices.getStartOrEndTimeByConstant(SmsConstants.SYS_PARA_SMS_END_TIME);
		
		LocalTime now = Instant.now().atZone(ZoneId.systemDefault()).toLocalTime();
		
		if(now.isAfter(smsStartTime) && now.isBefore(smsEndTime)) {
			return item;
		}
		else {
			return null;
		}
	}

}
