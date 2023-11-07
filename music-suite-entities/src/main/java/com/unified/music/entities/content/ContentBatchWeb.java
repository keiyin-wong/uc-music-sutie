package com.unified.music.entities.content;

public class ContentBatchWeb {

	private long contentId;
	private boolean showCheckbox;
	
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public boolean isShowCheckbox() {
		return showCheckbox;
	}
	public void setShowCheckbox(boolean showCheckbox) {
		this.showCheckbox = showCheckbox;
	}
}
