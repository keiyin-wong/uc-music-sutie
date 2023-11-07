package com.unified.music.entities.callerblacklist;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.schedule.Schedule;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class CallerBlacklist implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private String callerName;
    private long callerMsisdn;
    private boolean enabled = true;
    private int serviceId;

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

}
