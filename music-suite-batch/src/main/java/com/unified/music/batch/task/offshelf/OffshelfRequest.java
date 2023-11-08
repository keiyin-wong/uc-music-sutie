package com.unified.music.batch.task.offshelf;

import com.unified.music.batch.model.Request;

public class OffshelfRequest extends Request{

	private long contentId;

	public long getContentId() {
		return contentId;
	}

	public void setContentId(long contentId) {
		this.contentId = contentId;
	}

	@Override
	public String toString() {
		return "OffshelfRequest [contentId=" + contentId + "]";
	}
	
}
