package com.unified.music.batch.profile.task.bundleReplaceContent;

public class BundleReplaceContentRequest {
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
	@Override
	public String toString() {
		return "BundleReplaceContentRequest [bundleId=" + bundleId + ", existingContentId=" + existingContentId
				+ ", newContentId=" + newContentId + "]";
	}
}
