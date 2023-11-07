package com.unified.music.api.model.playback;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
//TODO: might want to consider this object properties again
//current only for rbt playback
public class ApiPlayback {

    @ApiModelProperty(required = true)
    private long callerMsisdn;

    @ApiModelProperty(required = false)
    private Long calleeMsisdn;

    //TODO:
    // maybe later need to have another API to host file for greeting, advertisement, content, recorded content, etc.
    // so all can just use url to download / stream the file
    // maybe need another flag to indicate stream url or download url

    @ApiModelProperty(required = false)
    private ApiPlaybackHeader greeting;

    @ApiModelProperty(required = false)
    private ApiPlaybackHeader advertisement;

    @ApiModelProperty(required = false)
    private Long contentId;
    
    @ApiModelProperty(required = false)
    private String fileName;

    @ApiModelProperty(required = false)
    private String url;

    @ApiModelProperty(required = false)
    private Integer repeatLimit;

    public long getCallerMsisdn() {
        return callerMsisdn;
    }

    public void setCallerMsisdn(long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public Long getCalleeMsisdn() {
        return calleeMsisdn;
    }

    public void setCalleeMsisdn(Long calleeMsisdn) {
        this.calleeMsisdn = calleeMsisdn;
    }

    public ApiPlaybackHeader getGreeting() {
        return greeting;
    }

    public void setGreeting(ApiPlaybackHeader greeting) {
        this.greeting = greeting;
    }

    public ApiPlaybackHeader getAdvertisement() {
        return advertisement;
    }

    public void setAdvertisement(ApiPlaybackHeader advertisement) {
        this.advertisement = advertisement;
    }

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

	public Long getContentId() {
		return contentId;
	}

	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}

    
}
