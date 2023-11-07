package com.unified.music.entities.servicepackage;

import java.util.Date;


import lombok.ToString;

/**
 * This class is meant for module internal usage, not meant for response as JSON 
 * @author tt_oon
 *
 */
@ToString
public class ServicePackage {
	
	/*
		id                  int(11) unsigned  (NULL)           NO      PRI     (NULL)   auto_increment  select,insert,update,references  Package ID               
		service_id          int(11) unsigned  (NULL)           NO              (NULL)                   select,insert,update,references  Service ID               
		name                varchar(100)      utf8_general_ci  NO              (NULL)                   select,insert,update,references  Package Name             
		desc                text              utf8_general_ci  YES             (NULL)                   select,insert,update,references  Package Description      
		enabled             int(11)           (NULL)           NO              1                        select,insert,update,references  0 disabled, 1 - enabled  
		record_create_date  datetime          (NULL)           YES             (NULL)                   select,insert,update,references  Record created date      
		record_last_update  datetime          (NULL)           YES             (NULL)                   select,insert,update,references  Record updated date      
	 */
	
	private int id;
	private int serviceId;
	private String name;
	private String desc;
	private int enabled;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getServiceId() {
		return serviceId;
	}
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public int getEnabled() {
		return enabled;
	}
	public void setEnabled(int enabled) {
		this.enabled = enabled;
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
