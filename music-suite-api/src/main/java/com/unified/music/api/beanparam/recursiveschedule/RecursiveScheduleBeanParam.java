package com.unified.music.api.beanparam.recursiveschedule;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class RecursiveScheduleBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = true, value = "format: yyyy-MM-dd")
    @FormParam("startSchedule")
    private String startSchedule;

    @ApiParam(required = true, value = "format: yyyy-MM-dd")
    @FormParam("endSchedule")
    private String endSchedule;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartSchedule() {
        return startSchedule;
    }

    public void setStartSchedule(String startSchedule) {
        this.startSchedule = startSchedule;
    }

    public String getEndSchedule() {
        return endSchedule;
    }

    public void setEndSchedule(String endSchedule) {
        this.endSchedule = endSchedule;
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
    
	public Long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(Long greetingId) {
		this.greetingId = greetingId;
	}
}
