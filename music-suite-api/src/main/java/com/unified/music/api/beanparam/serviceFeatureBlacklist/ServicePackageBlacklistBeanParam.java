package com.unified.music.api.beanparam.serviceFeatureBlacklist;

import javax.ws.rs.FormParam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

@ToString
public class ServicePackageBlacklistBeanParam {
	
	@ApiParam(required = true)
    @FormParam("channelId") 
    private Integer channelId;
	
	@ApiParam(required = true, value="-1 : all features,  1 : listen playback, 2 : download & gift, 3 : deposit greeting")
    @FormParam("featureId") 
	private Integer featureId;

	public Integer getChannelId() {
		return channelId;
	}

	public void setChannelId(Integer channelId) {
		this.channelId = channelId;
	}

	public Integer getFeatureId() {
		return featureId;
	}

	public void setFeatureId(Integer featureId) {
		this.featureId = featureId;
	}
	
	

}
