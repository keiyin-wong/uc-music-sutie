package com.unified.music.actionmapping;

import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class ActionMapping {
	
	private long id;
	private int actionCode;
	private String actionDesc;
	private int serviceId;
	private Date createDate;
	private Date lastUpdate;
	
	@ApiModelProperty(required = true)
	public long getId() {
		return id;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	@ApiModelProperty(required = true)
	public int getActionCode() {
		return actionCode;
	}
	
	public void setActionCode(int actionCode) {
		this.actionCode = actionCode;
	}
	
	@ApiModelProperty(required = true)
	public String getActionDesc() {
		return actionDesc;
	}
	
	public void setActionDesc(String actionDesc) {
		this.actionDesc = actionDesc;
	}
	
	@ApiModelProperty(required = true)
	public int getServiceId() {
		return serviceId;
	}
	
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	
	@ApiModelProperty(required = true)
	public Date getCreateDate() {
		return createDate;
	}
	
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	
	@ApiModelProperty(required = true)
	public Date getLastUpdate() {
		return lastUpdate;
	}
	
	public void setLastUpdate(Date lastUpdate) {
		this.lastUpdate = lastUpdate;
	}
}