package com.unified.music.entities.stepdownchargingsetting;

import java.util.Date;


import lombok.ToString;

/**
 * This class is meant for module internal usage, not meant for response as JSON 
 * @author tt_oon
 *
 */
@ToString
public class StepdownChargingSetting {
	
	/*
	CREATE TABLE `stepdown_charging_setting` (
	  `id` bigint(20) NOT NULL AUTO_INCREMENT,
	  `price_id` int(11) NOT NULL,
	  `action_code` int(11) DEFAULT NULL,
	  `next_step_threshold` int(11) DEFAULT NULL COMMENT 'By day. For renewal, day from expiry. For download, 0 for immediate stepdown.',
	  `next_step_sequence` int(11) DEFAULT NULL COMMENT 'Sort by sequence when threshold is same',
	  `next_step_price_id` int(11) DEFAULT NULL,
	  `next_step_duration` int(11) DEFAULT NULL,
	  `next_step_duration_unit` varchar(10) DEFAULT 'DAY' COMMENT 'DAY, WEEK, MONTH, YEAR',
	  `record_create_date` datetime DEFAULT NULL,
	  `record_last_update` datetime DEFAULT NULL,
	  PRIMARY KEY (`id`),
	  KEY `idx_action_code_price_id` (`action_code`,`price_id`)
	) ENGINE=InnoDB;	
	*/
	
	private int id;
	private int priceId;
	private int actionCode;
	private int nextStepThreshold;
	private int nextStepSequence;
	private int nextStepPriceId;
	private int nextStepDuration;
	private String nextStepDurationUnit;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPriceId() {
		return priceId;
	}
	public void setPriceId(int priceId) {
		this.priceId = priceId;
	}
	public int getActionCode() {
		return actionCode;
	}
	public void setActionCode(int actionCode) {
		this.actionCode = actionCode;
	}
	public int getNextStepThreshold() {
		return nextStepThreshold;
	}
	public void setNextStepThreshold(int nextStepThreshold) {
		this.nextStepThreshold = nextStepThreshold;
	}
	public int getNextStepSequence() {
		return nextStepSequence;
	}
	public void setNextStepSequence(int nextStepSequence) {
		this.nextStepSequence = nextStepSequence;
	}
	public int getNextStepPriceId() {
		return nextStepPriceId;
	}
	public void setNextStepPriceId(int nextStepPriceId) {
		this.nextStepPriceId = nextStepPriceId;
	}
	public int getNextStepDuration() {
		return nextStepDuration;
	}
	public void setNextStepDuration(int nextStepDuration) {
		this.nextStepDuration = nextStepDuration;
	}
	public String getNextStepDurationUnit() {
		return nextStepDurationUnit;
	}
	public void setNextStepDurationUnit(String nextStepDurationUnit) {
		this.nextStepDurationUnit = nextStepDurationUnit;
	}
	public Date getRecordCreateDate() {
		return recordCreateDate;
	}
	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}
	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}

	
	
}
