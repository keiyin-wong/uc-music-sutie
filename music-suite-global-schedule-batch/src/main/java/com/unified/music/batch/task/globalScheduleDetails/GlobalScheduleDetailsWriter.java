package com.unified.music.batch.task.globalScheduleDetails;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.batch.repository.CustomMapper;
import com.unified.music.entities.globalschedule.GlobalScheduleDetails;

public class GlobalScheduleDetailsWriter implements ItemWriter<GlobalScheduleDetails> {
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private CustomMapper cm;

	@Override
	public void write(List<? extends GlobalScheduleDetails> items) throws Exception {
		
		for (GlobalScheduleDetails gsd : items) {
			cm.insertGlobalScheduleDetails(gsd);
			
			log.info("Inserted result: {}",
	                StringUtils.join(Arrays.asList(
	                		gsd.toString()
	                ), ',')
	        );
		}
		
		
	}

	

}
