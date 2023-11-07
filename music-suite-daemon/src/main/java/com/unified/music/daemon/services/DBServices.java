package com.unified.music.daemon.services;

import java.time.LocalTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.daemon.utils.DBRepository;

/**
 * Services for calling DB directly to avoid unnecessary logging at API 
 * @author ym_low
 */
@Service
public class DBServices {
	
	@Autowired
	DBRepository dbRepository;
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	/**
	 * Returns time for start time or end time in system_parameter table, given {@code SmsConstants}
	 * @param smsStartOrEndTimeConstant the system parameter name, {@code smsStartTime} or {@code smsEndTime} 
	 * @return smsStartOrEndTime
	 * @throws ApiException
	 * @throws IllegalArgumentException
	 */
	public LocalTime getStartOrEndTimeByConstant(String smsStartOrEndTimeConstant){
		
		String strSystemParaTime = dbRepository.getSystemParaValue(smsStartOrEndTimeConstant);
		Assert.notNull(smsStartOrEndTimeConstant, "System parameter name not found"+smsStartOrEndTimeConstant);
		
		return LocalTime.parse(strSystemParaTime);
	}
}
