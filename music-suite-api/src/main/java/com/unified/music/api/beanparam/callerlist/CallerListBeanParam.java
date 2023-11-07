package com.unified.music.api.beanparam.callerlist;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class CallerListBeanParam {

    @ApiParam(required = false)
    @FormParam("callerName")
    private String callerName;

    @ApiParam(required = true, value="A-party MSISDN")
    @FormParam("callerMsisdn")
    private Long callerMsisdn;

    @ApiParam(required = false)
    @FormParam("greetingEnabled")
    private Boolean greetingEnabled;
    
    @ApiParam(required = false, value = "1 = random. When greetingEnabled = true, greetingId must be give.")
    @FormParam("greetingId")
    private Long greetingId;

    @ApiParam(required = false, value = "Content ID of content to be set for caller, required when set individual content to caller")
    @FormParam("contentId")
    private Long contentId;
    
    @ApiParam(required = false, value = "Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.")
    @FormParam("collectionId")
    private Long collectionId;

    @ApiParam(required = false)
    @FormParam("playlistId")
    private Long playlistId;

    @ApiParam(required = false)
    @FormParam("keymapId")
    private Long keymapId;

    @ApiParam(required = false)
    @FormParam("scheduleId")
    private Long scheduleId;

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public Long getCallerMsisdn() {
        return callerMsisdn;
    }

    public void setCallerMsisdn(Long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public Boolean getGreetingEnabled() {
        return greetingEnabled;
    }

    public void setGreetingEnabled(Boolean greetingEnabled) {
        this.greetingEnabled = greetingEnabled;
    }

    public Long getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(Long collectionId) {
        this.collectionId = collectionId;
    }

    public Long getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(Long playlistId) {
        this.playlistId = playlistId;
    }

    public Long getKeymapId() {
        return keymapId;
    }

    public void setKeymapId(Long keymapId) {
        this.keymapId = keymapId;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

	public Long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(Long greetingId) {
		this.greetingId = greetingId;
	}

	public Long getContentId() {
		return contentId;
	}

	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}
    
    
}
