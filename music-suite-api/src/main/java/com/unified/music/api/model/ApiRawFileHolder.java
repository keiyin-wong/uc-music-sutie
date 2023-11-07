package com.unified.music.api.model;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel(description="A raw file holder")
@ToString
public class ApiRawFileHolder {

    private String contentType;
    private byte[] byteStream;

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public byte[] getByteStream() {
        return byteStream;
    }

    public void setByteStream(byte[] byteStream) {
        this.byteStream = byteStream;
    }
}
