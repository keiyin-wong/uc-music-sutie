package com.unified.music.entities.channel;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.Identifiable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class Channel implements Identifiable {

    private Long id;
    private String name;
    private String code;
    private String description;
    private Channel parentChannel;
    private boolean enabled = true;
    private boolean show = true;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    @Override
    public void setId(Long id) {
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

    public void setParentChannel(Channel parentChannel) {
        this.parentChannel = parentChannel;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setShow(boolean show) {
        this.show = show;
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
    public String getCode() {
        return code;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(required = true)
    public Channel getParentChannel() {
        return parentChannel;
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
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
