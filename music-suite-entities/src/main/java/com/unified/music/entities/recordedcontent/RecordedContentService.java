package com.unified.music.entities.recordedcontent;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class RecordedContentService {

    private int serviceId;

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

}
