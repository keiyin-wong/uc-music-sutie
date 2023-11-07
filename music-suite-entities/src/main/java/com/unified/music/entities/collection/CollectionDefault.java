package com.unified.music.entities.collection;

public class CollectionDefault {

	private boolean isDefaultCollection;
	private boolean allowSetAsDefault;
	
	public boolean isDefaultCollection() {
		return isDefaultCollection;
	}
	
	public void setDefaultCollection(boolean isDefaultCollection) {
		this.isDefaultCollection = isDefaultCollection;
	}
	
	public boolean isAllowSetAsDefault() {
		return allowSetAsDefault;
	}
	
	public void setAllowSetAsDefault(boolean allowSetAsDefault) {
		this.allowSetAsDefault = allowSetAsDefault;
	}
}
