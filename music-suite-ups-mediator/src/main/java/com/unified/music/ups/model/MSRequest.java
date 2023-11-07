package com.unified.music.ups.model;

public class MSRequest {
   private String requestId, msisdn, actionCode;
   private String price, priceDescription, billId, itemId, itemDesc, tax;
   private String additionalData1, additionalData2, additionalData3, additionalData4, additionalData5, 
   	additionalData6, additionalData7, additionalData8, additionalData9, additionalData10;


    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }
    
    public String getActionCode() {
		return actionCode;
	}

	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getPriceDescription() {
        return priceDescription;
    }

    public void setPriceDescription(String priceDescription) {
        this.priceDescription = priceDescription;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }    

    public String getItemId() {
		return itemId;
	}

	public String getItemDesc() {
		return itemDesc;
	}

	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}
	public String getTax() {
		return tax;
	}
	public void setTax(String tax) {
		this.tax = tax;
	}
	
	


	public String getAdditionalData1() {
		return additionalData1;
	}


	public void setAdditionalData1(String additionalData1) {
		this.additionalData1 = additionalData1;
	}


	public String getAdditionalData2() {
		return additionalData2;
	}


	public void setAdditionalData2(String additionalData2) {
		this.additionalData2 = additionalData2;
	}


	public String getAdditionalData3() {
		return additionalData3;
	}


	public void setAdditionalData3(String additionalData3) {
		this.additionalData3 = additionalData3;
	}


	public String getAdditionalData4() {
		return additionalData4;
	}


	public void setAdditionalData4(String additionalData4) {
		this.additionalData4 = additionalData4;
	}


	public String getAdditionalData5() {
		return additionalData5;
	}


	public void setAdditionalData5(String additionalData5) {
		this.additionalData5 = additionalData5;
	}

	public String getAdditionalData6() {
		return additionalData6;
	}

	public void setAdditionalData6(String additionalData6) {
		this.additionalData6 = additionalData6;
	}

	public String getAdditionalData7() {
		return additionalData7;
	}

	public void setAdditionalData7(String additionalData7) {
		this.additionalData7 = additionalData7;
	}

	public String getAdditionalData8() {
		return additionalData8;
	}

	public void setAdditionalData8(String additionalData8) {
		this.additionalData8 = additionalData8;
	}

	public String getAdditionalData9() {
		return additionalData9;
	}

	public void setAdditionalData9(String additionalData9) {
		this.additionalData9 = additionalData9;
	}

	public String getAdditionalData10() {
		return additionalData10;
	}

	public void setAdditionalData10(String additionalData10) {
		this.additionalData10 = additionalData10;
	}

	@Override
	public String toString() {
		return "MSRequest [requestId=" + requestId + ", msisdn=" + msisdn + ", actionCode=" + actionCode + ", price="
				+ price + ", priceDescription=" + priceDescription + ", billId=" + billId + ", itemId=" + itemId
				+ ", itemDesc=" + itemDesc + ", tax=" + tax + ", additionalData1=" + additionalData1
				+ ", additionalData2=" + additionalData2 + ", additionalData3=" + additionalData3 + ", additionalData4="
				+ additionalData4 + ", additionalData5=" + additionalData5 + ", additionalData6=" + additionalData6
				+ ", additionalData7=" + additionalData7 + ", additionalData8=" + additionalData8 + ", additionalData9="
				+ additionalData9 + ", additionalData10=" + additionalData10 + "]";
	}
	
}
