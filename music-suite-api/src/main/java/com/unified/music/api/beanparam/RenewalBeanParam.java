package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

@ToString
public class RenewalBeanParam {

    @ApiParam(required = true)
    @FormParam("renewable") @DefaultValue(value="true")
    private Boolean renewable;

    @ApiParam(required = false)
    @FormParam("dayLifecycle")
    private Integer dayLifecycle;

    @ApiParam(required = false, value = "format: yyyy-MM-dd")
    @FormParam("expiryDate")
    private String expiryDate;

    public Boolean getRenewable() {
        return renewable;
    }

    public void setRenewable(Boolean renewable) {
        this.renewable = renewable;
    }

    public Integer getDayLifecycle() {
        return dayLifecycle;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
}
