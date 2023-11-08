package com.unified.music.batch.task.globalScheduleDetails;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.entities.globalschedule.GlobalScheduleDetails;

public class GlobalScheduleDetailsProcessor implements ItemProcessor<GlobalScheduleDetailsRequest, GlobalScheduleDetails> {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private boolean enableEncryption = false;
	
	@Value("${globalScheduleDetails.globalScheduleId}")
	private long globalScheduleId;	

	@Override
	public GlobalScheduleDetails process(GlobalScheduleDetailsRequest item) throws Exception {
		log.info("Processing item from file: {}",
                StringUtils.join(Arrays.asList(
                		item.toString()
                ), ',')
        );
		
		Date startSchedule = concatenateDate(item.getDate(), item.getStartTime());
		Date endSchedule = concatenateDate(item.getDate(), item.getEndTime());
		
		GlobalScheduleDetails gsd = new GlobalScheduleDetails();
		gsd.setGlobalScheduleId(globalScheduleId);
		gsd.setContentId(Long.valueOf(item.getToneId()));
		gsd.setEnabled(true);
		gsd.setServiceId(1);
		gsd.setStartSchedule(startSchedule);
		gsd.setEndSchedule(endSchedule);
		gsd.setRecordCreateDate(new Date());	
		
		return gsd;
	}

	public boolean isEnableEncryption() {
		return enableEncryption;
	}

	public void setEnableEncryption(boolean enableEncryption) {
		this.enableEncryption = enableEncryption;
	}
	
	private Date concatenateDate(String date, String time) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String newDate = date + " " + time;
		Date result =  null;
		try {
			result = sdf.parse(newDate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return result;
	}
	
}
