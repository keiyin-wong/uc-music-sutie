package com.unified.music.batch.constants;

public enum ResponseCodes {
	
	// Response codes (Negative means something has failed)

	// Success
	GENERIC_SUCCESS(0),
	
	// Initialize response code / other info
	INITIALIZE(-1),
	
	// INSERT action
	ALREADY_EXISTED_IN_DB(-200),
	
	// Validation related error
	VALIDATION_GENERIC_FAIL(-700),
	
	// File not found related
	FILE_NOT_FOUND_CONTENT_FILE_NAME(-900),
	
	;
	
	private int code;
	ResponseCodes(int code){
		this.code = code;
	}
	public int getCode() {
		return code;
	}
}
