package com.unified.music.ups.model.mq.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RespActiveMq  {
    @JsonProperty("header")
    private RespActiveMqHeader respActiveMqHeader;
    @JsonProperty("body")

    private RespActiveMqBody respActiveMqBody;

    public RespActiveMqHeader getRespActiveMqHeader() {
        return respActiveMqHeader;
    }

    public void setRespActiveMqHeader(RespActiveMqHeader respActiveMqHeader) {
        this.respActiveMqHeader = respActiveMqHeader;
    }

    public RespActiveMqBody getRespActiveMqBody() {
        return respActiveMqBody;
    }

    public void setRespActiveMqBody(RespActiveMqBody respActiveMqBody) {
        this.respActiveMqBody = respActiveMqBody;
    }

    @Override
    public String toString() {
        return "RespActiveMq{" +
                "respActiveMqHeader=" + respActiveMqHeader +
                ", respActiveMqBody=" + respActiveMqBody +
                '}';
    }
}
