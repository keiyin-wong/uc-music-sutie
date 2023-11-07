package com.unified.music.api.beanparam.curatedlist;

import javax.ws.rs.FormParam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

@ToString
public class CuratedListOfBundlesBeanParam {
	
	@ApiParam(required=true)
	@FormParam("name")
	private String name;
	
	@ApiParam(required=false)
	@FormParam("description")
	private String description;
	
	@ApiParam(required=false)
	@FormParam("show")
	private Boolean show;
	
	@ApiParam(required=false)
	@FormParam("lastModifiedBy")
	private String lastModifiedBy;
	
	@ApiParam(required=false)
	@FormParam("createdBy")
	private String createdBy;
	
	@ApiParam(required=false)
	@FormParam("approvedBy")
	private String approvedBy;
	
	@ApiParam(required=false)
	@FormParam("remark1")
	private String remark1;
	
	@ApiParam(required=false)
	@FormParam("remark2")
	private String remark2;
	
	@ApiParam(required=false)
	@FormParam("remark3")
	private String remark3;
	
	@ApiParam(required=false)
	@FormParam("remark4")
	private String remark4;
	
	@ApiParam(required=false)
	@FormParam("remark5")
	private String remark5;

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

	public Boolean getShow() {
		return show;
	}

	public void setShow(Boolean show) {
		this.show = show;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getRemark1() {
		return remark1;
	}

	public void setRemark1(String remark1) {
		this.remark1 = remark1;
	}

	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	public String getRemark3() {
		return remark3;
	}

	public void setRemark3(String remark3) {
		this.remark3 = remark3;
	}

	public String getRemark4() {
		return remark4;
	}

	public void setRemark4(String remark4) {
		this.remark4 = remark4;
	}

	public String getRemark5() {
		return remark5;
	}

	public void setRemark5(String remark5) {
		this.remark5 = remark5;
	}
}
