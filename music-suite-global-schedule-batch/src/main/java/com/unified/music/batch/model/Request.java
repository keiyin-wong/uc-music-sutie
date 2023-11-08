package com.unified.music.batch.model;

import java.util.UUID;

public class Request {
	private String referenceId = UUID.randomUUID().toString();

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}
	
}
