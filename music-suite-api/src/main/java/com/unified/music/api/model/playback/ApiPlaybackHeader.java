package com.unified.music.api.model.playback;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class ApiPlaybackHeader {

    @ApiModelProperty(required = false)
    private String fileName;

    @ApiModelProperty(required = false)
    private String url;

    @ApiModelProperty(required = false)
    private Integer repeatLimit = 1;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Integer getRepeatLimit() {
        return repeatLimit;
    }

    public void setRepeatLimit(Integer repeatLimit) {
        this.repeatLimit = repeatLimit;
    }
}
