package com.unified.music.entities.servicefeatureblacklist;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class ServiceFeatureBlacklist {
	
	public static final int FEATURE_ALL = -1;
	public static final int FEATURE_LISTEN_PLAYBACK = 1;
	public static final int FEATURE_DOWNLOAD_AND_GIFT = 2;
	public static final int FEATURE_DEPOSIT_GREETING = 3;
	public static final int FEATURE_ADVANCE_COPY = 4;
	
	

	private int id;
	private int serviceId;
	private int featureId = FEATURE_ALL;
	private long msisdn;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	@ApiModelProperty(required = true)
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	@ApiModelProperty(required = true)
	public int getServiceId() {
		return serviceId;
	}
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	
	@ApiModelProperty(required = true, value="-1 : all features, 1 : listen playback, 2 : download & gift, 3 : deposit greeting")
	public int getFeatureId() {
		return featureId;
	}
	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}
	
	@ApiModelProperty(required = true)
	public long getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(long msisdn) {
		this.msisdn = msisdn;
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
