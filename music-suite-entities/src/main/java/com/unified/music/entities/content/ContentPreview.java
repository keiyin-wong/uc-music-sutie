package com.unified.music.entities.content;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.channel.Channel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class ContentPreview implements Identifiable {

    private Long id;
    private String file;
    private String url = "";
    private Channel channel;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public String getFile() {
        return file;
    }

    @ApiModelProperty(required = true)
    public String getUrl() {
        return url;
    }

    @ApiModelProperty(required = true)
    public Channel getChannel() {
        return channel;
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
