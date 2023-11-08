package com.unified.music.batch.profile.task.replaceContent;

public class ReplaceContentRequest {
	private long existingContentId;
	private long newContentId;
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
		return "ReplaceContentRequest [existingContentId=" + existingContentId + ", newContentId=" + newContentId + "]";
	}
}
