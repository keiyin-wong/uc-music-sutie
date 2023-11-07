package com.unified.music.api.beanparam.price;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class PriceBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("description")
    private String description;

    @ApiParam(required = false, value = "Value in cents")
    @FormParam("value")
    private Integer value;

    @ApiParam(required = false)
    @FormParam("externalId")
    private String externalId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }
}
