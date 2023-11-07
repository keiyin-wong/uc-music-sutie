package com.unified.music.api.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.List;

@ApiModel(description="A generic response consists of paginated information.")
@ToString
public class ApiPagination<T> {
	
	@ApiModelProperty( value = "Current page number", required = true)
	private Integer pageNumber;
	@ApiModelProperty( value = "Current limit per page", required = true)
	private Integer pageSize;
	@ApiModelProperty( value = "Total page count base on total record and limit per page", required = true)
	private Integer totalPages;
	@ApiModelProperty( value = "Total record count", required = true)
	private int totalRecords;
	@ApiModelProperty( value = "Response list", required = true)
	private List<T> list;

	public Integer getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(Integer pageNumber) {
		this.pageNumber = pageNumber;
	}

	public Integer getPageSize() {
		return pageSize;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}

	public Integer getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(Integer totalPages) {
		this.totalPages = totalPages;
	}

	public int getTotalRecords() {
		return totalRecords;
	}

	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}

	public List<T> getList() {
		return list;
	}

	public void setList(List<T> list) {
		this.list = list;
	}
}
