package com.unified.music.batch.constants;

public enum ActionCode {
	I("Insert", "Insert"),
	U("Update", "Update"),
	T("Take down", "Offshelf");
	
	private String description;
	private String internalDescription;
	
	ActionCode(String description, String internalDescription) {
		this.description = description;
		this.internalDescription = internalDescription;
	}
	
	public String getDescription() {
		return description;
	}
	
	public String getInternalDescription() {
		return internalDescription;
	}
}
