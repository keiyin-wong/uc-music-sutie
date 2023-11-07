package com.unified.music.entities.callhistory;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.collection.Collection;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class CallHistory {

    private long id;
    private String referenceId;
    private long callerMsisdn;
    private Long calleeMsisdn;
    private int resultCode;
    private int serviceId;
    private Long advertisementId;
    private Advertisement advertisement;
    private Collection collection;
    private Date startPlayDatetime;
    private Date endPlayDatetime;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private int hostId;
    private Date iamTimestamp;
    private Date acmTimestamp;
    private Date anmTimestamp;
    private Date relTimestamp;
    private Integer callDuration;

    public void setId(long id) {
        this.id = id;
    }
    
    public void setReferenceId(String referenceId){
    	this.referenceId = referenceId;
    }

    public void setCallerMsisdn(long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public void setCalleeMsisdn(Long calleeMsisdn) {
        this.calleeMsisdn = calleeMsisdn;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setAdvertisementId(Long advertisementId) {
        this.advertisementId = advertisementId;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
        this.advertisementId = advertisement.getId();
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setStartPlayDatetime(Date startPlayDatetime) {
        this.startPlayDatetime = startPlayDatetime;
    }

    public void setEndPlayDatetime(Date endPlayDatetime) {
        this.endPlayDatetime = endPlayDatetime;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setHostId(int hostId) {
		this.hostId = hostId;
	}

	@ApiModelProperty(hidden = true) @JsonIgnore
    public long getId() {
        return id;
    }
    
    @ApiModelProperty(required = true)
    public String getReferenceId() {
        return referenceId;
    }

    @ApiModelProperty(required = true)
    public long getCallerMsisdn() {
        return callerMsisdn;
    }

    @ApiModelProperty(required = false)
    public Long getCalleeMsisdn() {
        return calleeMsisdn;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Long getAdvertisementId() {
        return advertisementId;
    }

    @ApiModelProperty(required = false)
    public Advertisement getAdvertisement() {
        return advertisement;
    }

    @ApiModelProperty(required = true)
    public Collection getCollection() {
        return collection;
    }

    @ApiModelProperty(required = true)
    public Date getStartPlayDatetime() {
        return startPlayDatetime;
    }

    @ApiModelProperty(required = false)
    public Date getEndPlayDatetime() {
        return endPlayDatetime;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(required = true)
	public int getResultCode() {
		return resultCode;
	}

	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}

	@ApiModelProperty(required = true)
	public int getHostId() {
		return hostId;
	}

	@ApiModelProperty(required = false)
	public Date getIamTimestamp() {
		return iamTimestamp;
	}

	public void setIamTimestamp(Date iamTimestamp) {
		this.iamTimestamp = iamTimestamp;
	}

	@ApiModelProperty(required = false)
	public Date getAcmTimestamp() {
		return acmTimestamp;
	}

	public void setAcmTimestamp(Date acmTimestamp) {
		this.acmTimestamp = acmTimestamp;
	}

	@ApiModelProperty(required = false)
	public Date getAnmTimestamp() {
		return anmTimestamp;
	}

	public void setAnmTimestamp(Date anmTimestamp) {
		this.anmTimestamp = anmTimestamp;
	}

	@ApiModelProperty(required = false)
	public Date getRelTimestamp() {
		return relTimestamp;
	}

	public void setRelTimestamp(Date relTimestamp) {
		this.relTimestamp = relTimestamp;
	}

	@ApiModelProperty(required = false)
	public Integer getCallDuration() {
		return callDuration;
	}

	public void setCallDuration(Integer callDuration) {
		this.callDuration = callDuration;
	}
	
}
