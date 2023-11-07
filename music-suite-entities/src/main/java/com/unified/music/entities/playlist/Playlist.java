package com.unified.music.entities.playlist;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@ApiModel
@ToString
public class Playlist implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String name;
    private boolean enabled = true;
    private int serviceId;
    private int currentPosition = 0;
    private boolean shuffle = false;
    private List<PlaylistItem> playlistItemList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    public void setShuffle(boolean shuffle) {
        this.shuffle = shuffle;
    }

    public void setPlaylistItemList(List<PlaylistItem> playlistItemList) {
        this.playlistItemList = playlistItemList;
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
    public String getName() {
        return name;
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
    public int getCurrentPosition() {
        return currentPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isShuffle() {
        return shuffle;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<PlaylistItem> getPlaylistItemList() {
        return playlistItemList;
    }

    @ApiModelProperty(required = true)
    public List<Collection> getCollectionList(){

        if(this.playlistItemList == null){
            return Collections.emptyList();
        }
        else {
            return playlistItemList.stream().map(PlaylistItem::getCollection).collect(Collectors.toList());
        }

    }

}
