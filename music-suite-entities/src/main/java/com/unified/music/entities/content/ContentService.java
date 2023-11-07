package com.unified.music.entities.content;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class ContentService implements Identifiable {

    private Long id;
    private Service service;
    private boolean giftAllowed = true;
    private boolean charged = true;
    private boolean renewable = true;
    private Integer redemptionPoint;
    private Price downloadPrice;
    private Price renewalPrice;
    private Integer dayLifecycle;
    private Integer renewalDayLifecycle;
    private String dayLifecycleUnit;
    private String renewalDayLifecycleUnit;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public void setGiftAllowed(boolean giftAllowed) {
        this.giftAllowed = giftAllowed;
    }

    public void setCharged(boolean charged) {
        this.charged = charged;
    }

    public void setRenewable(boolean renewable) {
        this.renewable = renewable;
    }

    public void setRedemptionPoint(Integer redemptionPoint) {
        this.redemptionPoint = redemptionPoint;
    }

    public void setDownloadPrice(Price downloadPrice) {
        this.downloadPrice = downloadPrice;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

    public void setRenewalPrice(Price renewalPrice) {
        this.renewalPrice = renewalPrice;
    }
    
    public void setRenewalDayLifecycle(Integer renewalDayLifecycle) {
		this.renewalDayLifecycle = renewalDayLifecycle;
	}

	public void setDayLifecycleUnit(String dayLifecycleUnit) {
		this.dayLifecycleUnit = dayLifecycleUnit;
	}

	public void setRenewalDayLifecycleUnit(String renewalDayLifecycleUnit) {
		this.renewalDayLifecycleUnit = renewalDayLifecycleUnit;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }
	

	@Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public Service getService() {
        return service;
    }

    @ApiModelProperty(required = true)
    public boolean isGiftAllowed() {
        return giftAllowed;
    }

    @ApiModelProperty(required = true)
    public boolean isCharged() {
        return charged;
    }

    @ApiModelProperty(required = true)
    public boolean isRenewable() {
        return renewable;
    }

    @ApiModelProperty(required = false)
    public Integer getRedemptionPoint() {
        return redemptionPoint;
    }

    @ApiModelProperty(required = true)
    public Price getDownloadPrice() {
        return downloadPrice;
    }

    @ApiModelProperty(required = true)
    public Price getRenewalPrice() {
        return renewalPrice;
    }

    @ApiModelProperty(required = true)
    public Integer getDayLifecycle() {
        return dayLifecycle;
    }
    
    public Integer getRenewalDayLifecycle() {
		return renewalDayLifecycle;
	}
    
    public String getDayLifecycleUnit() {
		return dayLifecycleUnit;
	}
    
    public String getRenewalDayLifecycleUnit() {
		return renewalDayLifecycleUnit;
	}

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
