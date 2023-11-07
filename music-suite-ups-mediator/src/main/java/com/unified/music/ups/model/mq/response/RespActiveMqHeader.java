package com.unified.music.ups.model.mq.response;

import com.unified.music.ups.model.mq.request.ReqActiveMqHeader;

public class RespActiveMqHeader extends ReqActiveMqHeader {

    private String classifier;
    private String resultDesc;
    private Integer resultCode;

    public String getClassifier() {
        return classifier;
    }

    public void setClassifier(String classifier) {
        this.classifier = classifier;
    }

    public String getResultDesc() {
        return resultDesc;
    }

    public void setResultDesc(String resultDesc) {
        this.resultDesc = resultDesc;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    @Override
    public String toString() {
        return "RespActiveMqHeader{" +
                "classifier='" + classifier + '\'' +
                ", resultDesc='" + resultDesc + '\'' +
                ", resultCode=" + resultCode +
                '}';
    }
}
