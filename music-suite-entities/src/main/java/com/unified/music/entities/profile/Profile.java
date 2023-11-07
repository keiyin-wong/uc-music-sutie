package com.unified.music.entities.profile;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.language.Language;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Profile {

	private long id;
    private long msisdn;
    private int subType;
    @ToString.Exclude String password;
    private Language language = new Language();
    private Date recordCreateDate;
    private Date recordLastUpdate;
    
    private long newMsisdn;

    public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setMsisdn(long msisdn) {
        this.msisdn = msisdn;
    }
    
    public void setSubType(int subType) {
    	this.subType = subType;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

	public void setNewMsisdn(long newMsisdn) {
		this.newMsisdn = newMsisdn;
	}

	@ApiModelProperty(required = true)
    public long getMsisdn() {
        return msisdn;
    }
    
    @ApiModelProperty(required = false)
	public int getSubType() {
		return subType;
	}

    @ApiModelProperty(required = true)
    public String getPassword() {
        return password;
    }

    @ApiModelProperty(required = false)
    public Language getLanguage() {
        return language;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }
    
    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getNewMsisdn() {
		return newMsisdn;
	}

}
