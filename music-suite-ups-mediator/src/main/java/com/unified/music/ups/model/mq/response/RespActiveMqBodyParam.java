package com.unified.music.ups.model.mq.response;

import com.unified.music.ups.model.mq.request.ReqActiveMqBodyParam;

public class RespActiveMqBodyParam extends ReqActiveMqBodyParam{
   private String chargeId;

    public String getChargeId() {
        return chargeId;
    }

    public void setChargeId(String chargeId) {
        this.chargeId = chargeId;
    }

    @Override
    public String toString() {
        return "RespActiveMqBodyParam{" +
                "chargeId='" + chargeId + '\'' +
                '}';
    }
}
