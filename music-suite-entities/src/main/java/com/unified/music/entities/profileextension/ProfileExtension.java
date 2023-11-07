package com.unified.music.entities.profileextension;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class ProfileExtension {

    private long profileMsisdn;
    private Profile profile;    
    private int serviceId;
    private Service service;
    private int servicePackageId;
    private boolean userToggleStatusEnabled = true;
    private boolean enabled = true;
    private boolean reverseEnabled = false;
    private boolean advertisementAllowed = true;
    private Long defaultGreetingId;
    private Collection defaultCollection;
    private Playlist defaultPlaylist;
    private Keymap defaultKeymap;
    private boolean greetingAsDefault = false;
    private Greeting defaultGreeting;
    private int globalCurrentPosition = 0;
    private boolean globalShuffle = true;
    private boolean networkDefaultEnabled = false;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
        this.profileMsisdn = profile.getMsisdn();
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setReverseEnabled(boolean reverseEnabled) {
        this.reverseEnabled = reverseEnabled;
    }

    public void setAdvertisementAllowed(boolean advertisementAllowed) {
        this.advertisementAllowed = advertisementAllowed;
    }

    public void setDefaultCollection(Collection defaultCollection) {
        this.defaultCollection = defaultCollection;
    }

    public void setDefaultPlaylist(Playlist defaultPlaylist) {
        this.defaultPlaylist = defaultPlaylist;
    }

    public void setDefaultKeymap(Keymap defaultKeymap) {
        this.defaultKeymap = defaultKeymap;
    }

    public void setGlobalCurrentPosition(int globalCurrentPosition) {
        this.globalCurrentPosition = globalCurrentPosition;
    }

    public void setGlobalShuffle(boolean globalShuffle) {
        this.globalShuffle = globalShuffle;
    }

    public void setNetworkDefaultEnabled(boolean networkDefaultEnabled) {
        this.networkDefaultEnabled = networkDefaultEnabled;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(required = true)
    public Profile getProfile() {
        return profile;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(required = true)
    public Service getService() {
        return service;
    }
        
    @ApiModelProperty(required = true)
    public int getServicePackageId() {
		return servicePackageId;
	}

	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}	
	
	@ApiModelProperty(required = true)
	public boolean isUserToggleStatusEnabled() {
		return userToggleStatusEnabled;
	}

	public void setUserToggleStatusEnabled(boolean userToggleStatusEnabled) {
		this.userToggleStatusEnabled = userToggleStatusEnabled;
	}

	@ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(required = true)
    public boolean isReverseEnabled() {
        return reverseEnabled;
    }

    @ApiModelProperty(required = true)
    public boolean isAdvertisementAllowed() {
        return advertisementAllowed;
    }

    @ApiModelProperty(required = true)
    public Collection getDefaultCollection() {
        return defaultCollection;
    }

    @ApiModelProperty(required = true)
    public Playlist getDefaultPlaylist() {
        return defaultPlaylist;
    }

    @ApiModelProperty(required = true)
    public Keymap getDefaultKeymap() {
        return defaultKeymap;
    }

    @ApiModelProperty(required = true)
    public int getGlobalCurrentPosition() {
        return globalCurrentPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isGlobalShuffle() {
        return globalShuffle;
    }

    @ApiModelProperty(required = true)
    public boolean isNetworkDefaultEnabled() {
        return networkDefaultEnabled;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

	public boolean isGreetingAsDefault() {
		return greetingAsDefault;
	}

	public void setGreetingAsDefault(boolean greetingAsDefault) {
		this.greetingAsDefault = greetingAsDefault;
	}

	public Long getDefaultGreetingId() {
		return defaultGreetingId;
	}

	public void setDefaultGreetingId(Long defaultGreetingId) {
		this.defaultGreetingId = defaultGreetingId;
	}

	public Greeting getDefaultGreeting() {
		return defaultGreeting;
	}

	public void setDefaultGreeting(Greeting defaultGreeting) {
		this.defaultGreeting = defaultGreeting;
	}
}
