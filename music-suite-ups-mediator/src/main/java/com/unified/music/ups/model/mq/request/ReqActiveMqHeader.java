package com.unified.music.ups.model.mq.request;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
@Scope(value = "prototype")
public class ReqActiveMqHeader implements Serializable{

    private String refId,requestId,msid;

    @Value("${req.msidType}")
    private String msidType;

    @Value("${req.action}")
    private Integer action;

    @Value("${req.subaction}")
    private Integer subAction;

    @Value("${resp.address}")
    private String responseQ;

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setMsid(String msid) {
        this.msid = msid;
    }

    public void setMsidType(String msidType) {
        this.msidType = msidType;
    }

    public void setAction(Integer action) {
        this.action = action;
    }

    public void setSubAction(Integer subAction) {
        this.subAction = subAction;
    }

    public void setResponseQ(String responseQ) {
        this.responseQ = responseQ;
    }

    public String getRefId() {
        return refId;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getMsid() {
        return msid;
    }

    public String getMsidType() {
        return msidType;
    }

    public Integer getAction() {
        return action;
    }

    public Integer getSubAction() {
        return subAction;
    }

    public String getResponseQ() {
        return responseQ;
    }
}
