package com.unified.music.api.beanparam.greeting;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

@ToString
public class GreetingBeanParam {

    @ApiParam(required = true, value="Relative path of greeting files")
    @FormParam("file")
    private String file;
    
    @ApiParam(required = true)
    @FormParam("channelId") 
    private Integer channelId;
    
    @ApiParam(required = true)
    @FormParam("charged") @DefaultValue(value="true")
    private Boolean charged;
    
    @ApiParam(required = false, value="if given, set the downloadedContent as default content of the user")
    @FormParam("setAsDefault") @DefaultValue(value="false")
    private Boolean setAsDefault; 
    
    // TODO pending confirmation
//    @ApiParam(required = false, value="true if this personal greeting shall trigger an auto subscription request for non-subscriber")
//    @FormParam("autoSubscribe") @DefaultValue(value="false")
//    private Boolean autoSubscribe; 

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

	public Integer getChannelId() {
		return channelId;
	}

	public void setChannelId(Integer channelId) {
		this.channelId = channelId;
	}

	public Boolean getCharged() {
		return charged;
	}

	public void setCharged(Boolean charged) {
		this.charged = charged;
	}

	public Boolean getSetAsDefault() {
		return setAsDefault;
	}

	public void setSetAsDefault(Boolean setAsDefault) {
		this.setAsDefault = setAsDefault;
	}
    
    
}
