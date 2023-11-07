package com.unified.music.api.model;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel(description="A temp file holder")
@ToString
public class ApiTempFileHolder {

    private String tempFileId;
    private String tempFileUrl;

    public String getTempFileId() {
        return tempFileId;
    }

    public void setTempFileId(String tempFileId) {
        this.tempFileId = tempFileId;
    }

    public String getTempFileUrl() {
        return tempFileUrl;
    }

    public void setTempFileUrl(String tempFileUrl) {
        this.tempFileUrl = tempFileUrl;
    }
}
