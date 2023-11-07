package com.unified.music.api.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel(description="A generic response consists of count information.")
@ToString
public class ApiCountWithCriteria {
	
	@ApiModelProperty( value = "Total record count", required = true)
	private int totalRecords;
    @ApiModelProperty( value = "Criteria name", required = true)
    private String criteriaName;
    @ApiModelProperty( value = "Criteria value", required = true)
    private String criteriaValue;
    @ApiModelProperty( value = "Criteria description", required = true)
    private String criteriaDescription;

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    public String getCriteriaName() {
        return criteriaName;
    }

    public void setCriteriaName(String criteriaName) {
        this.criteriaName = criteriaName;
    }

    public String getCriteriaValue() {
        return criteriaValue;
    }

    public void setCriteriaValue(String criteriaValue) {
        this.criteriaValue = criteriaValue;
    }

    public String getCriteriaDescription() {
        return criteriaDescription;
    }

    public void setCriteriaDescription(String criteriaDescription) {
        this.criteriaDescription = criteriaDescription;
    }
}
