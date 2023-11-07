package com.unified.music.entities.bundle;

import java.util.Date;
import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class BundlePictures {
	
	private Long id;
	private short pictureType;
	private String pictureFile;
	private int pictureFileWidth;
	private int pictureFileHeight;
	private Date recordCreateDate;
	private Date recordLastUpdate;
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public short getPictureType() {
		return pictureType;
	}
	
	public void setPictureType(short pictureType) {
		this.pictureType = pictureType;
	}
	
	public String getPictureFile() {
		return pictureFile;
	}
	
	public void setPictureFile(String pictureFile) {
		this.pictureFile = pictureFile;
	}
	
	public int getPictureFileWidth() {
		return pictureFileWidth;
	}
	
	public void setPictureFileWidth(int pictureFileWidth) {
		this.pictureFileWidth = pictureFileWidth;
	}
	
	public int getPictureFileHeight() {
		return pictureFileHeight;
	}
	
	public void setPictureFileHeight(int pictureFileHeight) {
		this.pictureFileHeight = pictureFileHeight;
	}
	
	public Date getRecordCreateDate() {
		return recordCreateDate;
	}
	
	public void setRecordCreateDate(Date recordCreateDate) {
		this.recordCreateDate = recordCreateDate;
	}
	
	public Date getRecordLastUpdate() {
		return recordLastUpdate;
	}
	
	public void setRecordLastUpdate(Date recordLastUpdate) {
		this.recordLastUpdate = recordLastUpdate;
	}
}
