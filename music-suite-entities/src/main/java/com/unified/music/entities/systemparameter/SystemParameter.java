package com.unified.music.entities.systemparameter;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class SystemParameter {

    private int id;
    private String name;
    private String description;
    private String owner;
    private String value;
    private byte[] extendedParameter;
    private boolean show = true;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setExtendedParameter(byte[] extendedParameter) {
        this.extendedParameter = extendedParameter;
    }

    public void setShow(boolean show) {
        this.show = show;
    }


    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @ApiModelProperty(required = true)
    public String getDescription() {
        return description;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public String getOwner() {
        return owner;
    }

    @ApiModelProperty(required = true)
    public String getValue() {
        return value;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public byte[] getExtendedParameter() {
        return extendedParameter;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
    }

}
