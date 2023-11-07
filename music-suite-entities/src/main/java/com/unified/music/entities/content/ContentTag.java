package com.unified.music.entities.content;

import com.unified.music.entities.tag.Tag;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ToString
public class ContentTag {

    private Tag tag;

    public void setTag(Tag tag) {
        this.tag = tag;
    }

    @ApiModelProperty(required = true)
    public Tag getTag() {
        return tag;
    }

}
