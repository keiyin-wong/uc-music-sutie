package com.unified.music.api.beanparam.callergroup;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import javax.ws.rs.FormParam;

@ToString
public class CallerGroupBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("greetingEnabled")
    private Boolean greetingEnabled;
    
    @ApiParam(required = false, value = "1 = random. When greetingEnabled = true, greetingId must be give.")
    @FormParam("greetingId")
    private Long greetingId;

    @ApiParam(required = false)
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

    @ApiParam(required = false)
    @FormParam("callerListIds")
    private String callerListIds;
    
    @ApiParam(required = false, example = "60123333333,60124444444 or 60123333333|John,60124444444|Mary")
    @FormParam("callerListMsisdns")
    private String callerListMsisdns;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getCallerListIds() {
        return callerListIds;
    }

    public void setCallerListIds(String callerListIds) {
        this.callerListIds = callerListIds;
    }
    
	public Long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(Long greetingId) {
		this.greetingId = greetingId;
	}

	public String getCallerListMsisdns() {
		return callerListMsisdns;
	}

	public void setCallerListMsisdns(String callerListMsisdns) {
		this.callerListMsisdns = callerListMsisdns;
	}
}
