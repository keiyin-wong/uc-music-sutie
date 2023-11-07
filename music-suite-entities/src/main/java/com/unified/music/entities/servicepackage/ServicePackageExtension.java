package com.unified.music.entities.servicepackage;

import java.util.Date;

import lombok.ToString;

/**
 * This class is meant for module internal usage, not meant for response as JSON 
 * @author tt_oon
 *
 */
@ToString
public class ServicePackageExtension {
	
	/*
	 	id                  int(11)       (NULL)           NO      PRI     (NULL)   auto_increment  select,insert,update,references  Auto number                                                                                       
		service_package_id  int(11)       (NULL)           NO      MUL     (NULL)                   select,insert,update,references  package id                                                                                        
		property            varchar(50)   utf8_general_ci  NO              (NULL)                   select,insert,update,references  Extension Property. Shall start with service code. i.e. rbt.collection.size, rbt.callerlist.size  
		value1              varchar(100)  utf8_general_ci  NO              (NULL)                   select,insert,update,references  Value1                                                                                            
		value2              varchar(100)  utf8_general_ci  YES             (NULL)                   select,insert,update,references  Value2                                                                                            
		value3              varchar(100)  utf8_general_ci  YES             (NULL)                   select,insert,update,references  Value3                                                                                            
		value4              varchar(100)  utf8_general_ci  YES             (NULL)                   select,insert,update,references  Value4                                                                                            
		value5              varchar(100)  utf8_general_ci  YES             (NULL)                   select,insert,update,references  Value5                                                                                            
		record_create_date  datetime      (NULL)           YES             (NULL)                   select,insert,update,references  Record created date                                                                               
		record_last_update  datetime      (NULL)           YES             (NULL)                   select,insert,update,references  Record updated date                                                                               

	  
	 */
	
	private int id;
	private int servicePackageId;
	private String property;
	private String value1;
	private String value2;
	private String value3;
	private String value4;
	private String value5;
	
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	public int getId() {
		return id;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public String getProperty() {
		return property;
	}
	public String getValue1() {
		return value1;
	}
	public String getValue2() {
		return value2;
	}
	public String getValue3() {
		return value3;
	}
	public String getValue4() {
		return value4;
	}
	public String getValue5() {
		return value5;
	}
	public Date getRecordCreateDate() {
		return recordCreateDate;
	}
	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public void setProperty(String property) {
		this.property = property;
	}
	public void setValue1(String value1) {
		this.value1 = value1;
	}
	public void setValue2(String value2) {
		this.value2 = value2;
	}
	public void setValue3(String value3) {
		this.value3 = value3;
	}
	public void setValue4(String value4) {
		this.value4 = value4;
	}
	public void setValue5(String value5) {
		this.value5 = value5;
	}
	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}
	
	
	
}
