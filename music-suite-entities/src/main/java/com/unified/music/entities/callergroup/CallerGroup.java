package com.unified.music.entities.callergroup;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.schedule.Schedule;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;
import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class CallerGroup implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String name;
    private boolean enabled = true;
    private int serviceId;
    private boolean greetingEnabled = false;
    private long greetingId;
    private Collection collection;
    private Greeting greeting;
    private Playlist playlist;
    private Keymap keymap;
    private Schedule schedule;
    private List<CallerList> callerListList;
    private Date recordCreateDate;
    private CallerGroupWeb callerGroupWeb;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setCallerListList(List<CallerList> callerListList) {
        this.callerListList = callerListList;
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
    public String getName() {
        return name;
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

    @ApiModelProperty(required = true)
    public List<CallerList> getCallerListList() {
        return callerListList;
    }

	public long getGreetingId() {
		return greetingId;
	}

	public void setGreetingId(long greetingId) {
		this.greetingId = greetingId;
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

	public CallerGroupWeb getCallerGroupWeb() {
		return callerGroupWeb;
	}

	public void setCallerGroupWeb(CallerGroupWeb callerGroupWeb) {
		this.callerGroupWeb = callerGroupWeb;
	}
}
