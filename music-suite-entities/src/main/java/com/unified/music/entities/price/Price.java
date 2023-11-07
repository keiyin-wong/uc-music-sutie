package com.unified.music.entities.price;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.Identifiable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class Price implements Identifiable {

    private Long id;
    private String name;
    private boolean enabled = true;
    private String description;
    private int value;
    private boolean isStepdown;
    private Long actionCode;
    private String externalId;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setValue(int value) {
        this.value = value;
    }

	public void setStepdown(boolean isStepdown) {
		this.isStepdown = isStepdown;
	}

	public void setActionCode(Long actionCode) {
		this.actionCode = actionCode;
	}

	public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = true)
    public int getValue() {
        return value;
    }
    
    @ApiModelProperty(required = true)
    public boolean isStepdown() {
		return isStepdown;
	}

    @ApiModelProperty(required = true)
	public Long getActionCode() {
		return actionCode;
	}
	
    @ApiModelProperty(required = true)
    public String getExternalId() {
        return externalId;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
