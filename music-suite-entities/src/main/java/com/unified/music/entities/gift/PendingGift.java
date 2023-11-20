package com.unified.music.entities.gift;

import com.unified.music.entities.Identifiable;
import com.unified.music.entities.price.Price;
import io.swagger.annotations.ApiModel;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class PendingGift implements Identifiable {
    private long id;
    private String giftCode; // i.e. shortcode user reply to in order to accept gift
    private long gifterMsisdn;
    private long gifteeMsisdn;
    private long contentId;
    private int serviceId;
    private int servicePackageId;
    private Price downloadPrice = new Price();
    private Price renewalPrice = new Price();
    private Date recordCreateDate;
    private Date recordLastUpdate;


    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public Long getId() {
        return this.id;
    }

    public String getGiftCode() {
        return giftCode;
    }

    public void setGiftCode(String giftCode) {
        this.giftCode = giftCode;
    }

    public long getGifterMsisdn() {
        return gifterMsisdn;
    }

    public void setGifterMsisdn(long gifterMsisdn) {
        this.gifterMsisdn = gifterMsisdn;
    }

    public long getGifteeMsisdn() {
        return gifteeMsisdn;
    }

    public void setGifteeMsisdn(long gifteeMsisdn) {
        this.gifteeMsisdn = gifteeMsisdn;
    }

    public long getContentId() {
        return contentId;
    }

    public void setContentId(long contentId) {
        this.contentId = contentId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getServicePackageId() {
        return servicePackageId;
    }

    public void setServicePackageId(int servicePackageId) {
        this.servicePackageId = servicePackageId;
    }

    public Price getDownloadPrice() {
        return downloadPrice;
    }

    public void setDownloadPrice(Price downloadPrice) {
        this.downloadPrice = downloadPrice;
    }

    public Price getRenewalPrice() {
        return renewalPrice;
    }

    public void setRenewalPrice(Price renewalPrice) {
        this.renewalPrice = renewalPrice;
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
