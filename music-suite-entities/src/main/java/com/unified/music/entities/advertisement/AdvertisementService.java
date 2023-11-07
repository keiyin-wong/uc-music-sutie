package com.unified.music.entities.advertisement;

import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class AdvertisementService {

    private Service service;

    public void setService(Service service) {
        this.service = service;
    }

    @ApiModelProperty(required = true)
    public Service getService() {
        return service;
    }

}
