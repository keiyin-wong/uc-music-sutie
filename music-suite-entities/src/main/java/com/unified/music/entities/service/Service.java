package com.unified.music.entities.service;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class Service {

    private int id;
    private String name;
    private String code;
    private String description;
    private Service parentService;
    private boolean enabled = true;
    private boolean show = true;
    private Integer repeatLimit;
    private boolean copyAllowed = true;
    private boolean reverseEnabled = false;
    private boolean advertisementAllowed = true;
    private boolean networkDefaultEnabled = false;
    private String networkDefaultFile;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setParentService(Service parentService) {
        this.parentService = parentService;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setShow(boolean show) {
        this.show = show;
    }

    public void setRepeatLimit(Integer repeatLimit) {
        this.repeatLimit = repeatLimit;
    }

    public void setCopyAllowed(boolean copyAllowed) {
        this.copyAllowed = copyAllowed;
    }

    public void setReverseEnabled(boolean reverseEnabled) {
        this.reverseEnabled = reverseEnabled;
    }

    public void setAdvertisementAllowed(boolean advertisementAllowed) {
        this.advertisementAllowed = advertisementAllowed;
    }

    public void setNetworkDefaultEnabled(boolean networkDefaultEnabled) {
        this.networkDefaultEnabled = networkDefaultEnabled;
    }

    public void setNetworkDefaultFile(String networkDefaultFile) {
        this.networkDefaultFile = networkDefaultFile;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @ApiModelProperty(required = true)
    public int getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @ApiModelProperty(required = true)
    public String getCode() {
        return code;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = true)
    public Service getParentService() {
        return parentService;
    }

    @ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
    }

    @ApiModelProperty(required = true)
    public Integer getRepeatLimit() {
        return repeatLimit;
    }

    @ApiModelProperty(required = true)
    public boolean isCopyAllowed() {
        return copyAllowed;
    }

    @ApiModelProperty(required = true)
    public boolean isReverseEnabled() {
        return reverseEnabled;
    }

    @ApiModelProperty(required = true)
    public boolean isAdvertisementAllowed() {
        return advertisementAllowed;
    }

    @ApiModelProperty(required = true)
    public boolean isNetworkDefaultEnabled() {
        return networkDefaultEnabled;
    }

    @ApiModelProperty(required = true)
    public String getNetworkDefaultFile() {
        return networkDefaultFile;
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
