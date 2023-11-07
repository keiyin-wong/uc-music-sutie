package com.unified.music.entities.bundle;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class BundleItem {

    private long id;
    private long bundleId;
    private Content content;
    private Service service;
    private boolean defaultItem = false;
    private long displayPosition;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setId(long id) {
        this.id = id;
    }
    
    public void setBundleId(long bundleId) {
        this.bundleId = bundleId;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public void setDefaultItem(boolean defaultItem) {
        this.defaultItem = defaultItem;
    }

	public void setDisplayPosition(long displayPosition) {
		this.displayPosition = displayPosition;
	}

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @ApiModelProperty(required = true)
    public long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public long getBundleId() {
        return bundleId;
    }
    
    @ApiModelProperty(required = true)
    public Content getContent() {
        return content;
    }

    @ApiModelProperty(required = true)
    public Service getService() {
        return service;
    }

    @ApiModelProperty(required = true)
    public boolean isDefaultItem() {
        return defaultItem;
    }
    
	@ApiModelProperty(required = true)
	public long getDisplayPosition() {
		return displayPosition;
	}

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
