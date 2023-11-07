package com.unified.music.ups.model.mq.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
@Scope("prototype")
public class ReqActiveMq implements Serializable{


    @JsonProperty("header")
    private ReqActiveMqHeader header;
    @JsonProperty("body")
    private ReqActiveMqBody body;

    public ReqActiveMqHeader getHeader() {
        return header;
    }
    @Autowired
    public void setHeader(ReqActiveMqHeader header) {
        this.header = header;
    }

    public ReqActiveMqBody getBody() {
        return body;
    }
    @Autowired
    public void setBody(ReqActiveMqBody body) {
        this.body = body;
    }
}
