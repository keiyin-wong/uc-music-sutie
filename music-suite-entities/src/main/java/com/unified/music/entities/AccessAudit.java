package com.unified.music.entities;

import lombok.ToString;

import java.util.Date;
import java.util.UUID;

@ToString
public class AccessAudit {

    private long id;
    private long accessId;
    private String username;
    private String ipAddress;
    private String pathVisited;
    private String itemType;
    private long itemId;
    private String remark;
    private String recordCreateDate;
    private String recordLastUpdate;

    public void setId(long id) {
        this.id = id;
    }
    
	public void setAccessId(long accessId) {
		this.accessId = accessId;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}  

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setPathVisited(String pathVisited) {
        this.pathVisited = pathVisited;
    }
    
    public void setItemType(String itemType) {
		this.itemType = itemType;
	}
    
    public void setItemId(long itemId) {
		this.itemId = itemId;
	}

    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    public void setRecordCreateDate(String recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
    
    public void setRecordLastUpdate(String recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}


    public long getId() {
        return id;
    }
    
    public long getAccessId() {
		return accessId;
	}
    
    public String getUsername() {
		return username;
	}

    public String getIpAddress() {
        return ipAddress;
    }

    public String getPathVisited() {
        return pathVisited;
    }

    public String getRemark() {
        return remark;
    }

	public String getItemType() {
		return itemType;
	}

	public long getItemId() {
		return itemId;
	}

	public String getRecordCreateDate() {
		return recordCreateDate;
	}

	public String getRecordLastUpdate() {
		return recordLastUpdate;
	}
}
