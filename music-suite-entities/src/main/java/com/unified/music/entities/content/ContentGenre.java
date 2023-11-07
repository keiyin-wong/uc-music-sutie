package com.unified.music.entities.content;

import com.unified.music.entities.genre.Genre;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class ContentGenre {

    private Genre genre;

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @ApiModelProperty(required = true)
    public Genre getGenre() {
        return genre;
    }

}
