package com.unified.music.entities.artist;

import com.unified.music.entities.tag.Tag;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class ArtistTag {

    private Tag tag;

    public void setTag(Tag tag) {
        this.tag = tag;
    }

    @ApiModelProperty(required = true)
    public Tag getTag() {
        return tag;
    }

}
