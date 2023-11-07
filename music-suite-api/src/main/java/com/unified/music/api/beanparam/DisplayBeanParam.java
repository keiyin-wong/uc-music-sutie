package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataParam;

@ToString
public class DisplayBeanParam {

    @ApiParam(required = false)
    @FormDataParam("displayPosition")
    private Integer displayPosition;

    @ApiParam(required = false)
    @FormDataParam("show")
    private Boolean show;

    public Integer getDisplayPosition() {
        return displayPosition;
    }

    public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public Boolean getShow() {
        return show;
    }

    public void setShow(Boolean show) {
        this.show = show;
    }
}
