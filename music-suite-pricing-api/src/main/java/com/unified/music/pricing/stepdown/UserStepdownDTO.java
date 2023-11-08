package com.unified.music.pricing.stepdown;

import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.pricing.ResponseCode;

/**
 * Return object for user step down related controllers. Default is empty response.
 * @see UserStepdownController
 * 
 * @author ym_low
 *
 */
public class UserStepdownDTO {
	
	private StepdownChargingSetting stepdownChargingSetting;
	private int resultCode = ResponseCode.RESPONSE_EMPTY.getCode();
	private String message = ResponseCode.RESPONSE_EMPTY.getMessage();
	private long balance = -1;
	
	public StepdownChargingSetting getStepdownChargingSetting() {
		return stepdownChargingSetting;
	}
	public void setStepdownChargingSetting(StepdownChargingSetting stepdownChargingSetting) {
		this.stepdownChargingSetting = stepdownChargingSetting;
	}
	public int getResultCode() {
		return resultCode;
	}
	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public long getBalance() {
		return balance;
	}
	public void setBalance(long balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "UserStepdownDTO [stepdownChargingSetting=" + stepdownChargingSetting + ", resultCode=" + resultCode
				+ ", message=" + message + ", balance=" + balance + "]";
	}
	
	public void wrapResponseCode(ResponseCode responseCode) {
		this.resultCode = responseCode.getCode();
		this.message = responseCode.getMessage();
	}
}
