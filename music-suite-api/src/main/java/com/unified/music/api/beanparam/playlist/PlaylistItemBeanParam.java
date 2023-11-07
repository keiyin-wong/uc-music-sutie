package com.unified.music.api.beanparam.playlist;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class PlaylistItemBeanParam {

    @ApiParam(required = false)
    @FormParam("collectionId")
    private Long collectionId;

    public Long getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(Long collectionId) {
        this.collectionId = collectionId;
    }
}
