package com.unified.music.batch.task.updateContent;

public class UpdateContentResult {
	private String actionCode;
	private String itemId;
	private long resultCode;
	private long newId;

	public UpdateContentResult(String actionCode, String itemId, long resultCode, long newId) {
		super();
		this.actionCode = actionCode;
		this.itemId = itemId;
		this.resultCode = resultCode;
		this.newId = newId;
	}

	public String getActionCode() {
		return actionCode;
	}

	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	public String getItemId() {
		return itemId;
	}

	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	public long getResultCode() {
		return resultCode;
	}

	public void setResultCode(long resultCode) {
		this.resultCode = resultCode;
	}

	public long getNewId() {
		return newId;
	}

	public void setNewId(long newId) {
		this.newId = newId;
	}

	@Override
	public String toString() {
		return "UpdateContentResult [actionCode=" + actionCode + ", itemId=" + itemId + ", resultCode=" + resultCode
				+ ", newId=" + newId + "]";
	}
	
}
