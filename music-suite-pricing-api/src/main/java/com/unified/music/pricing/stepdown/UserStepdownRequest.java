package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.unified.music.entities.ActionCode;
import com.unified.music.entities.price.Price;
import com.unified.music.pricing.common.AutowiredBeans;

import io.swagger.annotations.ApiModelProperty;

public class UserStepdownRequest {
	
	private Integer priceId;
	private Integer extendDayDuration;
	private Integer actionCode;
	private Date expiryDate;
	private Long msisdn;
	
	// Future use
	private Long contentId;
	
	@ApiModelProperty(required = true, example = "60120000002")
	public Long getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(Long msisdn) {
		this.msisdn = msisdn;
	}
	@ApiModelProperty(required = true, example = "61")
	public Integer getActionCode() {
		return actionCode;
	}
	public void setActionCode(Integer actionCode) {
		this.actionCode = actionCode;
	}
	@ApiModelProperty(required = true, example = "66021")
	public Long getContentId() {
		return contentId;
	}
	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}
	
	@ApiModelProperty(required = true, value = "yyyy-MM-dd HH:mm:ss", example = "2020-10-15 14:45:03")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	@ApiModelProperty(required = true, example = "64")
	public Integer getPriceId() {
		return priceId;
	}
	public void setPriceId(Integer priceId) {
		this.priceId = priceId;
	}
	@ApiModelProperty(required = true, example = "7")
	public Integer getExtendDayDuration() {
		return extendDayDuration;
	}
	public void setExtendDayDuration(Integer extendDayDuration) {
		this.extendDayDuration = extendDayDuration;
	}
	
	protected boolean hasRequiredParams() throws SQLException {
		if(this.msisdn == null || this.expiryDate == null ||
				this.priceId == null || this.extendDayDuration == null ||
				this.extendDayDuration == 0 ||
				this.actionCode == null || ActionCode.getActionCode(this.getActionCode()) == null) {
			 return false;
		} else {
			Price originalPrice = AutowiredBeans.getPriceMapper().getById(this.priceId);
			if(originalPrice == null) {
				return false;
			}
			if(originalPrice.getValue() == 0) {
				return false;
			}
		}
		return true;
	}
	
	@Override
	public String toString() {
		return "UserStepdownRequest [msisdn=" + msisdn + ", contentId=" + contentId + ", priceId=" + priceId
				+ ", extendDayDuration=" + extendDayDuration + ", actionCode=" + actionCode + ", expiryDate="
				+ expiryDate + "]";
	}
}
