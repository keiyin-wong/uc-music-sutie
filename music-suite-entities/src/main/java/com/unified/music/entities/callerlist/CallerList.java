package com.unified.music.entities.callerlist;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.schedule.Schedule;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class CallerList implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String callerName;
    private long callerMsisdn;
    private boolean enabled = true;
    private int serviceId;
    private boolean greetingEnabled = false;
    private long greetingId;
    private long collectionId;
    private Collection collection;
    private Greeting greeting;
    private Playlist playlist;
    private Keymap keymap;
    private Schedule schedule;
    private Date recordCreateDate;
    private CallerListWeb callerListWeb;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public void setCallerMsisdn(long callerMsisdn) {
        this.callerMsisdn = callerMsisdn;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setGreetingEnabled(boolean greetingEnabled) {
        this.greetingEnabled = greetingEnabled;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public void setKeymap(Keymap keymap) {
        this.keymap = keymap;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(required = true)
    public String getCallerName() {
        return callerName;
    }

    @ApiModelProperty(required = true)
    public long getCallerMsisdn() {
        return callerMsisdn;
    }

    @ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }

    @ApiModelProperty(required = true)
    public boolean isGreetingEnabled() {
        return greetingEnabled;
    }

    @ApiModelProperty(required = true)
    public Collection getCollection() {
        return collection;
    }

    @ApiModelProperty(required = true)
    public Playlist getPlaylist() {
        return playlist;
    }

    @ApiModelProperty(required = true)
    public Keymap getKeymap() {
        return keymap;
    }

    @ApiModelProperty(required = true)
    public Schedule getSchedule() {
        return schedule;
    }

	public long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(long greetingId) {
		this.greetingId = greetingId;
	}

    @ApiModelProperty(hidden = true) @JsonIgnore
	public long getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(long collectionId) {
		this.collectionId = collectionId;
	}

	public Greeting getGreeting() {
		return greeting;
	}

	public void setGreeting(Greeting greeting) {
		this.greeting = greeting;
	}

	public Date getRecordCreateDate() {
		return recordCreateDate;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}

	public CallerListWeb getCallerListWeb() {
		return callerListWeb;
	}

	public void setCallerListWeb(CallerListWeb callerListWeb) {
		this.callerListWeb = callerListWeb;
	}
}
