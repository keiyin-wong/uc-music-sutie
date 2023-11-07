package com.unified.music.entities.artist;

import com.unified.music.entities.genre.Genre;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class ArtistGenre {

    private Genre genre;

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @ApiModelProperty(required = true)
    public Genre getGenre() {
        return genre;
    }

}
