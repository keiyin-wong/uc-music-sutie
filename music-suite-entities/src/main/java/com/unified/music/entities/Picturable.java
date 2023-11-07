package com.unified.music.entities;

import io.swagger.annotations.ApiModelProperty;
import java.util.List;

public interface Picturable {

    public void setPictureList(List<Picture> pictureList);

    @ApiModelProperty(required = true)
    public List<Picture> getPictureList();
}
