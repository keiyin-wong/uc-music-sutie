package com.unified.music.entities.album;

import com.unified.music.entities.tag.Tag;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class AlbumTag {

    private Tag tag;

    public void setTag(Tag tag) {
        this.tag = tag;
    }

    @ApiModelProperty(required = true)
    public Tag getTag() {
        return tag;
    }

}
