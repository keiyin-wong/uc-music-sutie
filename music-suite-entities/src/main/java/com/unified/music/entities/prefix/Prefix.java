package com.unified.music.entities.prefix;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Prefix implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String prefix;
    private boolean enabled = true;
    private int serviceId;
    private boolean greetingEnabled = false;
    private Collection collection;
    private Playlist playlist;
    private Keymap keymap;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setGreetingEnabled(boolean greetingEnabled) {
        this.greetingEnabled = greetingEnabled;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public void setKeymap(Keymap keymap) {
        this.keymap = keymap;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(required = true)
    public String getPrefix() {
        return prefix;
    }

    @ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(required = true)
    public boolean isGreetingEnabled() {
        return greetingEnabled;
    }

    @ApiModelProperty(required = true)
    public Collection getCollection() {
        return collection;
    }

    @ApiModelProperty(required = true)
    public Playlist getPlaylist() {
        return playlist;
    }

    @ApiModelProperty(required = true)
    public Keymap getKeymap() {
        return keymap;
    }

}
