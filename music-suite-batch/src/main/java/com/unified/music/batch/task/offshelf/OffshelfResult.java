package com.unified.music.batch.task.offshelf;

public class OffshelfResult {
	private long contentId;
	private int resultCode;
	
	
	
	public OffshelfResult(long contentId, int resultCode) {
		super();
		this.contentId = contentId;
		this.resultCode = resultCode;
	}
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public int getResultCode() {
		return resultCode;
	}
	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}
	@Override
	public String toString() {
		return "OffshelfResult [contentId=" + contentId + ", resultCode=" + resultCode + "]";
	}
	
	

}
