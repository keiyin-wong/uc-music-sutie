package com.unified.music.api.beanparam.prefix;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class PrefixBeanParam {

    @ApiParam(required = false)
    @FormParam("prefix")
    private String prefix;

    @ApiParam(required = false)
    @FormParam("greetingEnabled")
    private Boolean greetingEnabled;

    @ApiParam(required = false)
    @FormParam("collectionId")
    private Long collectionId;

    @ApiParam(required = false)
    @FormParam("playlistId")
    private Long playlistId;

    @ApiParam(required = false)
    @FormParam("keymapId")
    private Long keymapId;

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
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

}
