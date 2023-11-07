package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class StepdownInfoBeanParam {

    @ApiParam(required = false)
    @FormParam("_priceId")
    private Integer priceId;

    @ApiParam(required = false)
    @FormParam("_extendDuration")
    private Integer extendDuration;

	public Integer getPriceId() {
		return priceId;
	}

	public void setPriceId(int priceId) {
		this.priceId = priceId;
	}

	public Integer getExtendDuration() {
		return extendDuration;
	}

	public void setExtendDuration(Integer extendDuration) {
		this.extendDuration = extendDuration;
	}

   
}
