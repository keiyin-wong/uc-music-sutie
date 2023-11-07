package com.unified.music.entities.album;

import com.unified.music.entities.artist.Artist;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class AlbumArtist {

    private Artist artist;

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @ApiModelProperty(required = true)
    public Artist getArtist() {
        return artist;
    }
}
