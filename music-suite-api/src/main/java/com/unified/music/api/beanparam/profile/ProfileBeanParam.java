package com.unified.music.api.beanparam.profile;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class ProfileBeanParam {

    @ApiParam(required = false)
    @FormParam("password")
    @ToString.Exclude
    private String password;

    @ApiParam(required = false)
    @FormParam("languageId")
    private Long languageId;
    
    @ApiParam(required = false)
    @FormParam("price")
    private Integer price;
    
    @ApiParam(required = false)
    @FormParam("subType")
    private Integer subType;

    @ApiParam(required = false)
    @FormParam("newMsisdn")
    private Long newMsisdn;

	public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getLanguageId() {
        return languageId;
    }

    public void setLanguageId(Long languageId) {
        this.languageId = languageId;
    }

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public Integer getSubType() {
		return subType;
	}

	public void setSubType(Integer subType) {
		this.subType = subType;
	}

	public Long getNewMsisdn() {
		return newMsisdn;
	}

	public void setNewMsisdn(Long newMsisdn) {
		this.newMsisdn = newMsisdn;
	}

}
