package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.language.Language;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class Picture {

    public enum PictureType {

        COMMON(0, "Common"),
        AVATAR(1, "Avatar"),
        BANNER_ART(2, "Banner Art");

        private int value;
        private String description;

        PictureType(int value, String description){
            this.value = value;
            this.description = description;
        }

        public int getValue() {
            return value;
        }

        public String getDescription() {
            return description;
        }
    }

    private long id;
    private String pictureFile;
    private String pictureUrl = "";
    private PictureType pictureType = PictureType.COMMON;
    private int pictureFileWidth;
    private int pictureFileHeight;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setId(long id) {
        this.id = id;
    }

    public void setPictureFile(String pictureFile) {
        this.pictureFile = pictureFile;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public void setPictureType(PictureType pictureType) {
        this.pictureType = pictureType;
    }

    public void setPictureFileWidth(int pictureFileWidth) {
        this.pictureFileWidth = pictureFileWidth;
    }

    public void setPictureFileHeight(int pictureFileHeight) {
        this.pictureFileHeight = pictureFileHeight;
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
    public String getPictureFile() {
        return pictureFile;
    }

    @ApiModelProperty(required = true)
    public String getPictureUrl() {
        return pictureUrl;
    }

    @ApiModelProperty(required = true)
    public PictureType getPictureType() {
        return pictureType;
    }

    @ApiModelProperty(required = true)
    public String getPictureTypeDescription() {
        return pictureType.getDescription();
    }

    @ApiModelProperty(required = true)
    public int getPictureFileWidth() {
        return pictureFileWidth;
    }

    @ApiModelProperty(required = true)
    public int getPictureFileHeight() {
        return pictureFileHeight;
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
