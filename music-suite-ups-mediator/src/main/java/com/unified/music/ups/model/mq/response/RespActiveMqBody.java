package com.unified.music.ups.model.mq.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


public class RespActiveMqBody implements Serializable {
    @JsonProperty(value = "params")
    private RespActiveMqBodyParam respActiveMqBodyParam;

    public RespActiveMqBodyParam getRespActiveMqBodyParam() {
        return respActiveMqBodyParam;
    }

    public void setRespActiveMqBodyParam(RespActiveMqBodyParam respActiveMqBodyParam) {
        this.respActiveMqBodyParam = respActiveMqBodyParam;
    }

    @Override
    public String toString() {
        return "RespActiveMqBody{" +
                "respActiveMqBodyParam=" + respActiveMqBodyParam +
                '}';
    }
}
