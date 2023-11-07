package com.unified.music.api.beanparam;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.QueryParam;

@ToString
public class PaginationBeanParam {

    @ApiParam(required = false)
    @QueryParam("pageNumber")
    private Integer pageNumber;

    @ApiParam(required = false)
    @QueryParam("pageSize")
    private Integer pageSize;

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

    @JsonIgnore
    public Integer getLimit(){

        if(this.pageSize == null){
            return null;
        }
        else {
            return this.pageSize;
        }

    }

    @JsonIgnore
    public Integer getOffset(){

        if(this.pageSize == null || this.pageNumber == null){
            return null;
        }
        else {
            return (this.pageNumber - 1) * this.pageSize;
        }

    }

}
