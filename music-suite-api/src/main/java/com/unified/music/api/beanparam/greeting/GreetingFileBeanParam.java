package com.unified.music.api.beanparam.greeting;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;

import java.io.InputStream;

import javax.ws.rs.DefaultValue;

@ToString
public class GreetingFileBeanParam {

    @ApiParam(required = false)
    @FormDataParam("file")
    private InputStream fileInputStream;

    @FormDataParam("file")
    private FormDataContentDisposition fileContentDisposition;
    
    @ApiParam(required = true)
    @FormDataParam("channelId") 
    private Integer channelId;
    
    @ApiParam(required = true)
    @FormDataParam("charged") @DefaultValue(value="true")
    private Boolean charged;
    
    @ApiParam(required = false, value="if given, set the downloadedContent as default content of the user")
    @FormDataParam("setAsDefault") @DefaultValue(value="false")
    private Boolean setAsDefault; 
    
    
    // RenewalBeanParam, but using @FormDataParm. 
    // Maybe can find a way to override the annotation interface
    @ApiParam(required = true) @DefaultValue(value="true")
    @FormDataParam("renewable")
    private Boolean renewable;

    @ApiParam(required = false)
    @FormDataParam("dayLifecycle")
    private Integer dayLifecycle;

    @ApiParam(required = false, value = "format: yyyy-MM-dd")
    @FormDataParam("expiryDate")
    private String expiryDate;

    public InputStream getFileInputStream() {
        return fileInputStream;
    }

    public void setFileInputStream(InputStream fileInputStream) {
        this.fileInputStream = fileInputStream;
    }

    public FormDataContentDisposition getFileContentDisposition() {
        return fileContentDisposition;
    }

    public void setFileContentDisposition(FormDataContentDisposition fileContentDisposition) {
        this.fileContentDisposition = fileContentDisposition;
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
    
    public Boolean getRenewable() {
        return renewable;
    }

    public void setRenewable(Boolean renewable) {
        this.renewable = renewable;
    }

    public Integer getDayLifecycle() {
        return dayLifecycle;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
}
