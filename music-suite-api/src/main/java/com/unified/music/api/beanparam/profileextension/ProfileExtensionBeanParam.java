package com.unified.music.api.beanparam.profileextension;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

@ToString
public class ProfileExtensionBeanParam {
	
	@ApiParam(required = false)
    @FormParam("servicePackageId")
    private Integer servicePackageId;

    @ApiParam(required = false)
    @FormParam("reverseEnabled")
    private Boolean reverseEnabled;

    @ApiParam(required = false)
    @FormParam("advertisementAllowed")
    private Boolean advertisementAllowed;

    @ApiParam(required = false, value="Default song")
    @FormParam("defaultCollectionId")
    private Long defaultCollectionId;

    @ApiParam(required = false)
    @FormParam("defaultPlaylistId")
    private Long defaultPlaylistId;

    @ApiParam(required = false)
    @FormParam("defaultKeymapId")
    private Long defaultKeymapId;

    @ApiParam(required = false)
    @FormParam("globalShuffle")
    private Boolean globalShuffle;

    @ApiParam(required = false)
    @FormParam("networkDefaultEnabled")
    private Boolean networkDefaultEnabled;
    
    @ApiParam(required = false)
    @FormParam("greetingAsDefault") @DefaultValue("false")
    private Boolean greetingAsDefault;
    
    @ApiParam(required = false)
    @FormParam("defaultGreetingId")
    private Long defaultGreetingId;

    public Boolean getReverseEnabled() {
        return reverseEnabled;
    }

    public void setReverseEnabled(Boolean reverseEnabled) {
        this.reverseEnabled = reverseEnabled;
    }

    public Boolean getAdvertisementAllowed() {
        return advertisementAllowed;
    }

    public void setAdvertisementAllowed(Boolean advertisementAllowed) {
        this.advertisementAllowed = advertisementAllowed;
    }

    public Long getDefaultCollectionId() {
        return defaultCollectionId;
    }

    public void setDefaultCollectionId(Long defaultCollectionId) {
        this.defaultCollectionId = defaultCollectionId;
    }

    public Long getDefaultPlaylistId() {
        return defaultPlaylistId;
    }

    public void setDefaultPlaylistId(Long defaultPlaylistId) {
        this.defaultPlaylistId = defaultPlaylistId;
    }

    public Long getDefaultKeymapId() {
        return defaultKeymapId;
    }

    public void setDefaultKeymapId(Long defaultKeymapId) {
        this.defaultKeymapId = defaultKeymapId;
    }

    public Boolean getGlobalShuffle() {
        return globalShuffle;
    }

    public void setGlobalShuffle(Boolean globalShuffle) {
        this.globalShuffle = globalShuffle;
    }

    public Boolean getNetworkDefaultEnabled() {
        return networkDefaultEnabled;
    }

    public void setNetworkDefaultEnabled(Boolean networkDefaultEnabled) {
        this.networkDefaultEnabled = networkDefaultEnabled;
    }

	public Integer getServicePackageId() {
		return servicePackageId;
	}

	public void setServicePackageId(Integer servicePackageId) {
		this.servicePackageId = servicePackageId;
	}

	public Boolean getGreetingAsDefault() {
		return greetingAsDefault;
	}

	public void setGreetingAsDefault(Boolean greetingAsDefault) {
		this.greetingAsDefault = greetingAsDefault;
	}

	public Long getDefaultGreetingId() {
		return defaultGreetingId;
	}

	public void setDefaultGreetingId(Long defaultGreetingId) {
		this.defaultGreetingId = defaultGreetingId;
	}
    
}
