package com.unified.music.entities.contentprovider;

import java.util.Date;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class ContentProviderAdditionalIdRange {

	private Long id;
	private Long contentProviderId;
	private Long contentIdMin;
	private Long contentIdMax;
	private Integer isRangeIdAvailable;
	private Date recordCreateDate;
	private Date recordLastUpdate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getContentProviderId() {
		return contentProviderId;
	}

	public void setContentProviderId(Long contentProviderId) {
		this.contentProviderId = contentProviderId;
	}

	public Long getContentIdMin() {
		return contentIdMin;
	}

	public void setContentIdMin(Long contentIdMin) {
		this.contentIdMin = contentIdMin;
	}

	public Long getContentIdMax() {
		return contentIdMax;
	}

	public void setContentIdMax(Long contentIdMax) {
		this.contentIdMax = contentIdMax;
	}
	
	public Integer getIsRangeIdAvailable() {
		return isRangeIdAvailable;
	}

	public void setIsRangeIdAvailable(Integer isRangeIdAvailable) {
		this.isRangeIdAvailable = isRangeIdAvailable;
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
