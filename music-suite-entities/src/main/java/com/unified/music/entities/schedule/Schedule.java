package com.unified.music.entities.schedule;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.sql.Time;
import java.util.Date;

@ToString
public class Schedule implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String name;
    private boolean enabled = true;
    private int serviceId;
    private Date startSchedule;
    private Date endSchedule;
    private Time scheduleStartTime;
    private Time scheduleEndTime;
    private boolean greetingEnabled = false;
    private long greetingId;
    private long collectionId;
    private Greeting greeting;
    private Collection collection;
    private Playlist playlist;
    private Keymap keymap;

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

    public void setStartSchedule(Date startSchedule) {
        this.startSchedule = startSchedule;
    }

    public void setEndSchedule(Date endSchedule) {
        this.endSchedule = endSchedule;
    }

    public void setScheduleStartTime(Time scheduleStartTime) {
		this.scheduleStartTime = scheduleStartTime;
	}

	public void setScheduleEndTime(Time scheduleEndTime) {
		this.scheduleEndTime = scheduleEndTime;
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
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getStartSchedule() {
        return startSchedule;
    }

    @ApiModelProperty(required = true)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public Date getEndSchedule() {
        return endSchedule;
    }

    @ApiModelProperty(required = true)
    public Time getScheduleStartTime() {
		return scheduleStartTime;
	}

    @ApiModelProperty(required = true)
	public Time getScheduleEndTime() {
		return scheduleEndTime;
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
    
    @ApiModelProperty(hidden = true) @JsonIgnore
	public long getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(long collectionId) {
		this.collectionId = collectionId;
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
	
	

}
