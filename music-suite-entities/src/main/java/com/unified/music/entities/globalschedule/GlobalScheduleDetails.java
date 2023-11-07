package com.unified.music.entities.globalschedule;

import java.sql.Time;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;

import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class GlobalScheduleDetails {
	
//	CREATE TABLE `global_schedule_details` (
//	  `id` bigint(20) NOT NULL AUTO_INCREMENT,
//	  `global_schedule_id` bigint(20) NOT NULL COMMENT 'Global Schedule Id',
//	  `enabled` tinyint(4) NOT NULL DEFAULT 1 COMMENT '0 - false, 1 - true',
//	  `service_id` int(11) NOT NULL COMMENT 'Related service',
//	  `start_schedule` datetime NOT NULL DEFAULT current_timestamp(),
//	  `end_schedule` datetime NOT NULL DEFAULT '0000-00-00 00:00:00',
//	  `content_id` bigint(20) NOT NULL DEFAULT 1 COMMENT 'Content ID to be play',
//	  `record_create_date` datetime NOT NULL DEFAULT current_timestamp(),
//	  `record_last_update` datetime DEFAULT NULL,
//	  PRIMARY KEY (`id`),
//	  KEY `idx_schedule_start_end` (`global_schedule_id`,`start_schedule`,`end_schedule`)
//	) ENGINE=InnoDB DEFAULT CHARSET=latin1;

	
	
    private Long id;
    private Long globalScheduleId;
    private boolean enabled = true;
    private int serviceId;
    private Date startSchedule;
    private Date endSchedule;
    private Long contentId;
    private Date recordCreateDate;
    private Date recordLastUpdate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getGlobalScheduleId() {
		return globalScheduleId;
	}
	public void setGlobalScheduleId(Long globalScheduleId) {
		this.globalScheduleId = globalScheduleId;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public int getServiceId() {
		return serviceId;
	}
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	public Date getStartSchedule() {
		return startSchedule;
	}
	public void setStartSchedule(Date startSchedule) {
		this.startSchedule = startSchedule;
	}
	public Date getEndSchedule() {
		return endSchedule;
	}
	public void setEndSchedule(Date endSchedule) {
		this.endSchedule = endSchedule;
	}
	public Long getContentId() {
		return contentId;
	}
	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}
	@ApiModelProperty(hidden = true) @JsonIgnore
	public Date getRecordCreateDate() {
		return recordCreateDate;
	}
	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
	@ApiModelProperty(hidden = true) @JsonIgnore
	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}
	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}
    
    

}
