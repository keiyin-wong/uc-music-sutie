/*
 * Copyright 2012-2015 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *	  https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.unified.album.miner;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.unified.album.miner.dao.core.ContentAlbumDao;
import com.unified.album.miner.dao.report.ContentTransactionSummaryFlatDao;
import com.unified.album.miner.dao.report.MiningConfigDao;
import com.unified.album.miner.model.core.ContentAlbum;
import com.unified.album.miner.model.report.MiningConfig;
import com.unified.album.miner.model.report.MiningResult;

@Component
public class ScheduledTasks {

	private static final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);

	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	
	@Autowired
	MiningConfigDao miningConfigDao;
	
	@Autowired
	ContentTransactionSummaryFlatDao contentTransactionSummaryFlatDao;
	
	@Autowired
	ContentAlbumDao contentAlbumDao;

	@Scheduled(cron = "${cron.expression}")
	public void reportCurrentTime() {
		
		List<MiningConfig> miningConfigList = getMiningConfigList();
		for(MiningConfig miningConfig : miningConfigList) {
			Integer genreId = miningConfig.getGenreId();
			Integer granularity = miningConfig.getGranularity();
			Integer threshold = miningConfig.getThreshold();
			Integer targetAlbumId = miningConfig.getTargetAlbumId();
			
			Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
			int day = calendar.get(Calendar.DATE);
			int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
			
			log.info("genreId = {}, granularity = {}, threshold = {}, targetAlbumId = {}", genreId, granularity, threshold, targetAlbumId);
			
			if(granularity == 1) {
				//daily
				log.info("Proceed daily mining");
				
				List<MiningResult> miningResultList = contentTransactionSummaryFlatDao.getMiningResultList(threshold, 1);
				if(!miningResultList.isEmpty()) {
					deleteContentAlbum(targetAlbumId);
					saveContentAlbum(miningResultList, targetAlbumId);
				}
				else {
					log.info("Daily mining returns empty records");
				}
			}
			else if(granularity == 2) {
				//weekly
		        if(dayOfWeek == Calendar.SUNDAY) {
		        	log.info("Current date is the last day of week. Proceed weekly mining");
		        	
		        	List<MiningResult> miningResultList = contentTransactionSummaryFlatDao.getMiningResultList(threshold, 7);
		        	if(!miningResultList.isEmpty()) {
						deleteContentAlbum(targetAlbumId);
						saveContentAlbum(miningResultList, targetAlbumId);
					}
		        	else {
		        		log.info("Weekly mining returns empty records");
		        	}
		        }
		        else {
		        	log.info("Current date is not the last day of week. No weekly mining");
		        }
			}
			else if(granularity == 3) {
				//monthly
				if(day == 1) {
					log.info("Current date is the first day of the month. Proceed mining for previous month");
					
		        	List<MiningResult> miningResultList = contentTransactionSummaryFlatDao.getMonthlyMiningResultList(threshold);
		        	if(!miningResultList.isEmpty()) {
						deleteContentAlbum(targetAlbumId);
						saveContentAlbum(miningResultList, targetAlbumId);
					}
		        	else {
		        		log.info("Monthly mining returns empty records");
		        	}
				}
				else {
					log.info("Current date is not the first day of the month. No monthly mining");
				}
			}
		}
		
		
	}
	
	private List<MiningConfig> getMiningConfigList(){
		return miningConfigDao.findAll();
	}
	
	private void deleteContentAlbum(Integer albumId) {
		log.info("Delete record in content albums for id:{}", albumId);
		contentAlbumDao.deleteByAlbumId(albumId);
	}
	
	private void saveContentAlbum(List<MiningResult> miningResultList, Integer targetAlbumId) {
		List<ContentAlbum> contentAlbumList = new ArrayList<>();
		for(MiningResult miningResult : miningResultList) {
			ContentAlbum contentAlbum = new ContentAlbum(miningResult.getContentId(), targetAlbumId, miningResult.getDisplayPosition());
			contentAlbumList.add(contentAlbum);
		}
		
		contentAlbumDao.saveAll(contentAlbumList);
		log.info("Done save records to content albums");
	}
	
}
