package com.unified.music.entities.bundle;

import com.unified.music.entities.curatedlist.CuratedListOfBundles;
import io.swagger.annotations.ApiModel;
import lombok.ToString;
import io.swagger.annotations.ApiModelProperty;

@ApiModel
@ToString
public class BundleList {

	private long curatedListId;
	private long bundleId;
	private long displayPosition;
	private CuratedListOfBundles curatedListOfBundles;
	private Bundle bundle;
	
	@ApiModelProperty(required=true)
	public long getCuratedListId() {
		return curatedListId;
	}
	
	public void setCuratedListId(long curatedListId) {
		this.curatedListId = curatedListId;
	}
	
	@ApiModelProperty(required=true)
	public long getBundleId() {
		return bundleId;
	}
	
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}

	@ApiModelProperty(required=true)
	public long getDisplayPosition() {
		return displayPosition;
	}

	public void setDisplayPosition(long displayPosition) {
		this.displayPosition = displayPosition;
	}

	@ApiModelProperty(required=true)
	public CuratedListOfBundles getBundleCuratedList() {
		return curatedListOfBundles;
	}

	public void setBundleCuratedList(CuratedListOfBundles curatedListOfBundles) {
		this.curatedListOfBundles = curatedListOfBundles;
	}

	@ApiModelProperty(required=true)
	public Bundle getBundle() {
		return bundle;
	}

	public void setBundle(Bundle bundle) {
		this.bundle = bundle;
	}
}
