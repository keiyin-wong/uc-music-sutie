package com.unified.music.api.utils.helper;

import com.unified.music.api.constants.MusicSuiteConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.Form;
import javax.ws.rs.core.MediaType;

public class ChargingHelper {
	
    private static Logger logger = LoggerFactory.getLogger(ChargingHelper.class);

	private final String referenceId;
	private final String requestId;
	private final long msisdn;
	private final int actionCode;
	private final int priceId;
	private final int priceValue;
	private final String priceDescription;
	private final String billId;
	private final String itemId;
	private final String itemDesc;
	private final String dayAfterExpiry;
	private final String additionalData1;
	private final String additionalData2;
	private final String additionalData3;
	private final String additionalData4;
	private final String additionalData5;
	private final String additionalData6;
	private final String additionalData7;
	private final String additionalData8;
	private final String additionalData9;
	private final String additionalData10;
    
	private ChargingHelper(ChargingHelper.Builder builder) {
		referenceId = builder.referenceId;
		requestId = builder.requestId;
		msisdn = builder.msisdn;
		actionCode = builder.actionCode;
		priceId = builder.priceId;
		priceValue = builder.priceValue;
		priceDescription = builder.priceDescription;
		billId = builder.billId;
		itemId = builder.itemId;
		itemDesc = builder.itemDesc;
		dayAfterExpiry = builder.dayAfterExpiry;
		additionalData1 = builder.additionalData1;
		additionalData2 = builder.additionalData2;
		additionalData3 = builder.additionalData3;
		additionalData4 = builder.additionalData4;
		additionalData5 = builder.additionalData5;
		additionalData6 = builder.additionalData6;
		additionalData7 = builder.additionalData7;
		additionalData8 = builder.additionalData8;
		additionalData9 = builder.additionalData9;
		additionalData10 = builder.additionalData10;
	}

    public static boolean forwardForCharging(ChargingHelper chargingHelper)
    {
    	// TODO optimise this with connection pool
        Client client = ClientBuilder.newClient();

        Form form = new Form();
        form.param("requestId", chargingHelper.requestId);
        form.param("msisdn", Long.toString(chargingHelper.msisdn));
        form.param("actionCode", Integer.toString(chargingHelper.actionCode));
        form.param("price", Integer.toString(chargingHelper.priceValue));
        form.param("priceDescription", chargingHelper.priceDescription);
        form.param("billId", chargingHelper.billId);
        form.param("itemId", chargingHelper.itemId);
        form.param("itemDesc", chargingHelper.itemDesc);
        form.param("additionalData1", chargingHelper.additionalData1);
        form.param("additionalData2", chargingHelper.additionalData2);
        form.param("additionalData3", chargingHelper.additionalData3);
        form.param("additionalData4", chargingHelper.additionalData4);
        form.param("additionalData5", chargingHelper.additionalData5);
        form.param("additionalData6", chargingHelper.additionalData6);
        form.param("additionalData7", chargingHelper.additionalData7);
        form.param("additionalData8", chargingHelper.additionalData8);
        form.param("additionalData9", chargingHelper.additionalData9);
        form.param("additionalData10", chargingHelper.additionalData10);

        logger.info("Sending request to: {}, with param: {}", MusicSuiteConstants.CHARGING_URL, form.asMap());

        boolean isSuccess = false;

        try {
            Boolean result = client.target(MusicSuiteConstants.CHARGING_URL)
                    .request(MediaType.APPLICATION_JSON_TYPE)
                    .header("refId", chargingHelper.referenceId)
                    .post(Entity.entity(form, MediaType.APPLICATION_FORM_URLENCODED_TYPE), Boolean.class);
            
            if(result != null){
            	isSuccess = result.booleanValue();
            }
        } catch(Exception e){
            logger.error("Exception in sending request to: {}, with param: {}. [{}]", MusicSuiteConstants.CHARGING_URL, form.asMap(), e.getMessage(), e);
        }

        return isSuccess;

    }

    public static class Builder {    	
		
		private String referenceId;
    	private String requestId;
    	private long msisdn;
    	private int actionCode;
    	public int priceId;
    	private int priceValue;
    	private String priceDescription;
    	private String billId;
    	private String itemId;
    	private String itemDesc;
    	public String dayAfterExpiry;
    	private String additionalData1;
    	private String additionalData2;
    	private String additionalData3;
    	private String additionalData4;
    	private String additionalData5;
    	private String additionalData6;
    	private String additionalData7;
    	private String additionalData8;
    	private String additionalData9;
    	private String additionalData10;
    	
    	public Builder(String referenceId) {
    		this.referenceId = referenceId;
    	}
    	public Builder withRequestId(String requestId) {
    		this.requestId = requestId;
			return this;
    	}
    	public Builder withMsisdn(long msisdn) {
    		this.msisdn = msisdn;
			return this;
    	}
    	public Builder withActionCode(int actionCode) {
    		this.actionCode = actionCode;
			return this;
    	}
    	public Builder withPriceValue(int priceValue) {
    		this.priceValue = priceValue;
			return this;
    	}
    	public Builder withPriceDescription(String priceDescription) {
    		this.priceDescription = priceDescription;
			return this;
    	}
    	public Builder withBillId(String billId) {
    		this.billId = billId;
			return this;
    	}
    	public Builder withItemId(String itemId) {
    		this.itemId = itemId;
			return this;
    	}
    	public Builder withItemDesc(String itemDesc) {
    		this.itemDesc = itemDesc;
			return this;
    	}
    	
    	public int getPriceId() {
			return priceId;
		}
		public void setPriceId(int priceId) {
			this.priceId = priceId;
		}
		public String getDayAfterExpiry() {
			return dayAfterExpiry;
		}
		public void setDayAfterExpiry(String dayAfterExpiry) {
			this.dayAfterExpiry = dayAfterExpiry;
		}
		public Builder withAdditionalData1(String additionalData1) {
    		this.additionalData1 = additionalData1;
			return this;
    	}
    	public Builder withAdditionalData2(String additionalData2) {
    		this.additionalData2 = additionalData2;
			return this;
    	}
    	public Builder withAdditionalData3(String additionalData3) {
    		this.additionalData3 = additionalData3;
			return this;
    	}
    	public Builder withAdditionalData4(String additionalData4) {
    		this.additionalData4 = additionalData4;
			return this;
    	}
    	public Builder withAdditionalData5(String additionalData5) {
    		this.additionalData5 = additionalData5;
			return this;
    	}
    	public Builder withAdditionalData6(String additionalData6) {
    		this.additionalData6 = additionalData6;
			return this;
    	}
    	public Builder withAdditionalData7(String additionalData7) {
    		this.additionalData7 = additionalData7;
			return this;
    	}
    	public Builder withAdditionalData8(String additionalData8) {
    		this.additionalData8 = additionalData8;
			return this;
    	}
    	public Builder withAdditionalData9(String additionalData9) {
    		this.additionalData9 = additionalData9;
			return this;
    	}
    	public Builder withAdditionalData10(String additionalData10) {
    		this.additionalData10 = additionalData10;
			return this;
    	}
    	
    	
    	public ChargingHelper build() {
    		return new ChargingHelper(this); 
    	}
    }

	public String getReferenceId() {
		return referenceId;
	}

	public String getRequestId() {
		return requestId;
	}

	public long getMsisdn() {
		return msisdn;
	}

	public int getActionCode() {
		return actionCode;
	}

	public int getPriceValue() {
		return priceValue;
	}

	public String getPriceDescription() {
		return priceDescription;
	}

	public String getBillId() {
		return billId;
	}

	public String getItemId() {
		return itemId;
	}

	public String getItemDesc() {
		return itemDesc;
	}	

	public int getPriceId() {
		return priceId;
	}

	public String getDayAfterExpiry() {
		return dayAfterExpiry;
	}

	public String getAdditionalData1() {
		return additionalData1;
	}
	public String getAdditionalData2() {
		return additionalData2;
	}

	public String getAdditionalData3() {
		return additionalData3;
	}

	public String getAdditionalData4() {
		return additionalData4;
	}

	public String getAdditionalData5() {
		return additionalData5;
	}

	public String getAdditionalData6() {
		return additionalData6;
	}

	public String getAdditionalData7() {
		return additionalData7;
	}

	public String getAdditionalData8() {
		return additionalData8;
	}

	public String getAdditionalData9() {
		return additionalData9;
	}

	public String getAdditionalData10() {
		return additionalData10;
	}
	
}
