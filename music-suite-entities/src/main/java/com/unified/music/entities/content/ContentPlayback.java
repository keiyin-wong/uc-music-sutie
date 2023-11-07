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
public class ContentPlayback implements Identifiable {

    private Long id;
    private String file;
    private String url = "";
    private String fileFormat;
    private int frameRate;
    private int frameSize;
    private int sampleRate;
    private int sampleSize;
    private String audioEncoding;
    private Integer priorityLevel;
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

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    public void setFrameRate(int frameRate) {
        this.frameRate = frameRate;
    }

    public void setFrameSize(int frameSize) {
        this.frameSize = frameSize;
    }

    public void setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public void setSampleSize(int sampleSize) {
        this.sampleSize = sampleSize;
    }

    public void setAudioEncoding(String audioEncoding) {
        this.audioEncoding = audioEncoding;
    }

    public void setPriorityLevel(Integer priorityLevel) {
        this.priorityLevel = priorityLevel;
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
    public String getFileFormat() {
        return fileFormat;
    }

    @ApiModelProperty(hidden = true)
    public int getFrameRate() {
        return frameRate;
    }

    @ApiModelProperty(hidden = true)
    public int getFrameSize() {
        return frameSize;
    }

    @ApiModelProperty(required = true)
    public int getSampleRate() {
        return sampleRate;
    }

    @ApiModelProperty(required = true)
    public int getSampleSize() {
        return sampleSize;
    }

    @ApiModelProperty(hidden = true)
    public String getAudioEncoding() {
        return audioEncoding;
    }

    @ApiModelProperty(required = true)
    public Integer getPriorityLevel() {
        return priorityLevel;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(required = true)
    public int getBitRate(){
        return sampleSize * sampleRate;
    }

}
