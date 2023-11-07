package com.unified.music.entities.recursiveschedule;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class RecursiveSchedule implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String name;
    private boolean enabled = true;
    private int serviceId;
    private Date startSchedule;
    private Date endSchedule;
    private boolean greetingEnabled = false;
    private long greetingId;
    private long collectionId;
    private Collection collection;
    private Greeting greeting;
    private Playlist playlist;
    private Keymap keymap;
    private List<RecursiveSchedulePart> recursiveSchedulePartList;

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

    public void setRecursiveSchedulePartList(List<RecursiveSchedulePart> recursiveSchedulePartList) {
        this.recursiveSchedulePartList = recursiveSchedulePartList;
    }


    @Override
    public Long getId() {
        return id;
    }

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
    public List<RecursiveSchedulePart> getRecursiveSchedulePartList() {
        return recursiveSchedulePartList;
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
