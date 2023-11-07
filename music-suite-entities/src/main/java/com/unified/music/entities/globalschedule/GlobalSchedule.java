package com.unified.music.entities.globalschedule;

import java.util.Date;

import lombok.ToString;

@ToString
public class GlobalSchedule {
	
//	CREATE TABLE `global_schedule` (
//	  `id` bigint(20) NOT NULL AUTO_INCREMENT,
//	  `name` varchar(100) NOT NULL,
//	  `album_id` bigint(20) NOT NULL COMMENT 'Related Album Id',
//	  `content_id` bigint(20) NOT NULL COMMENT 'Related Content Id - for charging details',
//	  `record_create_date` datetime NOT NULL DEFAULT current_timestamp(),
//	  `record_last_update` datetime DEFAULT NULL,
//	  PRIMARY KEY (`id`),
//	  KEY `idx_content_id` (`content_id`)
//	) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1
	
	private long id;
	private String name;
	private long albumid;
	private long contentId;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getAlbumid() {
		return albumid;
	}
	public void setAlbumid(long albumid) {
		this.albumid = albumid;
	}
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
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
