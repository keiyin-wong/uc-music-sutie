package com.unified.music.entities.collection;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class CollectionEntry {
	
	private long collectionId;
	private long downloadedContentId;
	private long contentId;
	private boolean collectionEnabled;
	
	public long getCollectionId() {
		return collectionId;
	}
	public long getDownloadedContentId() {
		return downloadedContentId;
	}
	public long getContentId() {
		return contentId;
	}
	public void setCollectionId(long collectionId) {
		this.collectionId = collectionId;
	}
	public void setDownloadedContentId(long downloadedContentId) {
		this.downloadedContentId = downloadedContentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public boolean isCollectionEnabled() {
		return collectionEnabled;
	}
	public void setCollectionEnabled(boolean collectionEnabled) {
		this.collectionEnabled = collectionEnabled;
	}

	
	
}
