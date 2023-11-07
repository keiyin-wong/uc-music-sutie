package com.unified.music.ups.model.mq.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.Serializable;


@Component
@Scope(value = "prototype")
public class ReqActiveMqBody implements Serializable {

    @JsonProperty(value = "params")
    private ReqActiveMqBodyParam param;

    public ReqActiveMqBodyParam getParam() {
        return param;
    }
    @Autowired
    public void setParam(ReqActiveMqBodyParam param) {
        this.param = param;
    }
}
