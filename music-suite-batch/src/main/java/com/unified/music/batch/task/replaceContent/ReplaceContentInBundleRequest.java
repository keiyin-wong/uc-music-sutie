package com.unified.music.batch.task.replaceContent;

public class ReplaceContentInBundleRequest {
	private long bundleId;
	private long existingContentId;
	private long newContentId;
	public long getBundleId() {
		return bundleId;
	}
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}
	public long getExistingContentId() {
		return existingContentId;
	}
	public void setExistingContentId(long existingContentId) {
		this.existingContentId = existingContentId;
	}
	public long getNewContentId() {
		return newContentId;
	}
	public void setNewContentId(long newContentId) {
		this.newContentId = newContentId;
	}
	
}
