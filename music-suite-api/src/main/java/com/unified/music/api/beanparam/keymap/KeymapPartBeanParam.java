package com.unified.music.api.beanparam.keymap;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class KeymapPartBeanParam {

    @ApiParam(required = false)
    @FormParam("collectionId")
    private Long collectionId;

    @ApiParam(required = false)
    @FormParam("keypad")
    private String keypad;

    public Long getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(Long collectionId) {
        this.collectionId = collectionId;
    }

    public String getKeypad() {
        return keypad;
    }

    public void setKeypad(String keypad) {
        this.keypad = keypad;
    }
}
