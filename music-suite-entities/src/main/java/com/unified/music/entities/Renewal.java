package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.price.Price;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.UUID;

@ApiModel
@ToString
public class Renewal implements Errorable {

    private long id;
    private String transactionId = UUID.randomUUID().toString();
    private Date renewalDate;
    private String renewalChannel;
    private Price renewalPrice = new Price();
    private String renewalPriceDescription;
    private int renewalPriceValue;
    private ErrorCode errorCode;
    private String errorDescription;

    public void setId(long id) {
        this.id = id;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setRenewalDate(Date renewalDate) {
        this.renewalDate = renewalDate;
    }

    public void setRenewalChannel(String renewalChannel) {
        this.renewalChannel = renewalChannel;
    }

    public void setRenewalPrice(Price renewalPrice) {
        this.renewalPrice = renewalPrice;
    }

    public void setRenewalPriceDescription(String renewalPriceDescription) {
        this.renewalPriceDescription = renewalPriceDescription;
    }

    public void setRenewalPriceValue(int renewalPriceValue) {
        this.renewalPriceValue = renewalPriceValue;
    }

    @Override
    public void setErrorCode(Integer errorCode) {
        this.errorCode = ErrorCode.getErrorCodeFromInt(errorCode);
    }

    @Override
    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    @ApiModelProperty(required = true)
    public long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getTransactionId() {
        return transactionId;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public Date getRenewalDate() {
        return renewalDate;
    }

    @ApiModelProperty(required = true)
    public String getRenewalChannel() {
        return renewalChannel;
    }

    @ApiModelProperty(required = true)
    public Price getRenewalPrice() {
        return renewalPrice;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public String getRenewalPriceDescription() {
        return renewalPriceDescription;
    }

    @ApiModelProperty(required = true)
    public int getRenewalPriceValue() {
        return renewalPriceValue;
    }

    @Override
    public Integer getErrorCode() {
    	return errorCode == null ? null : errorCode.getValue();
    }

    @Override
    public String getErrorDescription() {
        return errorDescription;
    }
}
