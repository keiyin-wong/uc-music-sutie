package com.unified.music.api.beanparam.albumsubscription;

import com.unified.music.api.constants.MusicSuiteConstants;
import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

@ToString
public class AlbumSubscriptionBeanParam {

    @ApiParam(required = true)
    @FormParam(MusicSuiteConstants.MSISDN)
    private Long msisdn;

    @ApiParam(required = true)
    @FormParam("albumId")
    private Long albumId;

    @ApiParam(required = true)
    @FormParam("channelId")
    private Integer channelId;

    @ApiParam(required = true)
    @FormParam("charged") @DefaultValue(value="true")
    private Boolean charged;

    @ApiParam(required = true)
    @FormParam("albumSubscriptionPackageId")
    private String albumSubscriptionPackageId;

    @ApiParam(required = false, value="true if this request shall trigger an auto subscription request for non-subscriber")
    @FormParam("autoSubscribe") @DefaultValue(value="false")
    private Boolean autoSubscribe;


}
