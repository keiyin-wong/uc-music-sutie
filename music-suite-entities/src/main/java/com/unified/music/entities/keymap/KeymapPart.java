package com.unified.music.entities.keymap;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.collection.Collection;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class KeymapPart {

    private long id;
    private String keypad;
    private Collection collection;
    private Integer repeatLimit;

    public void setId(long id) {
        this.id = id;
    }

    public void setKeypad(String keypad) {
        this.keypad = keypad;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setRepeatLimit(Integer repeatLimit) {
        this.repeatLimit = repeatLimit;
    }


    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getKeypad() {
        return keypad;
    }

    @ApiModelProperty(required = true)
    public Collection getCollection() {
        return collection;
    }

    @ApiModelProperty(required = false)
    public Integer getRepeatLimit() {
        return repeatLimit;
    }

}
