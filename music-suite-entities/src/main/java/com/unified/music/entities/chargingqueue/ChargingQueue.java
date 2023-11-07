package com.unified.music.entities.chargingqueue;

import com.unified.music.entities.Deliverable;

import lombok.ToString;

@ToString
public class ChargingQueue implements Deliverable {

    private long profileMsisdn;
    private String transactionId;
    private String externalBillId;
    private int actionCode;
    private Long downloadedBundleId;
    private Long downloadedContentId;
    private Long greetingId;
    private Long renewalId;
    private Long priceId;
    private String priceDescription;
    private int priceValue;
    private String channel;
    private DeliveryStatus deliveryStatus = DeliveryStatus.PENDING;
    private int deliveryAttemptCounter = 0;
    private long campaignId;
    private String reserved1;
    private String reserved2;
    private String reserved3;
    private String reserved4;
    private String reserved5;

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setExternalBillId(String externalBillId) {
        this.externalBillId = externalBillId;
    }
    
    public void setActionCode(int actionCode) {
    	this.actionCode = actionCode;
    }

	public Long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(Long greetingId) {
		this.greetingId = greetingId;
	}
    public void setDownloadedBundleId(Long downloadedBundleId) {
        this.downloadedBundleId = downloadedBundleId;
    }

    public void setDownloadedContentId(Long downloadedContentId) {
        this.downloadedContentId = downloadedContentId;
    }

    public void setRenewalId(Long renewalId) {
        this.renewalId = renewalId;
    }

    public void setPriceId(Long priceId) {
        this.priceId = priceId;
    }

    public void setPriceDescription(String priceDescription) {
        this.priceDescription = priceDescription;
    }

    public void setPriceValue(int priceValue) {
        this.priceValue = priceValue;
    }

    @Override
    public void setDeliveryStatus(DeliveryStatus deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void setDeliveryAttemptCounter(int deliveryAttemptCounter) {
        this.deliveryAttemptCounter = deliveryAttemptCounter;
    }


    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getExternalBillId() {
        return externalBillId;
    }
    
    public int getActionCode() {
    	return actionCode;
    }

    public Long getDownloadedBundleId() {
        return downloadedBundleId;
    }

    public Long getDownloadedContentId() {
        return downloadedContentId;
    }

    public Long getRenewalId() {
        return renewalId;
    }

    public Long getPriceId() {
        return priceId;
    }

    public String getPriceDescription() {
        return priceDescription;
    }

    public int getPriceValue() {
        return priceValue;
    }

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

    @Override
    public DeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public int getDeliveryAttemptCounter() {
        return deliveryAttemptCounter;
    }

	public long getCampaignId() {
		return campaignId;
	}

	public String getReserved1() {
		return reserved1;
	}

	public String getReserved2() {
		return reserved2;
	}

	public String getReserved3() {
		return reserved3;
	}

	public String getReserved4() {
		return reserved4;
	}

	public String getReserved5() {
		return reserved5;
	}

	public void setCampaignId(long campaignId) {
		this.campaignId = campaignId;
	}

	public void setReserved1(String reserved1) {
		this.reserved1 = reserved1;
	}

	public void setReserved2(String reserved2) {
		this.reserved2 = reserved2;
	}

	public void setReserved3(String reserved3) {
		this.reserved3 = reserved3;
	}

	public void setReserved4(String reserved4) {
		this.reserved4 = reserved4;
	}

	public void setReserved5(String reserved5) {
		this.reserved5 = reserved5;
	}

  
}
