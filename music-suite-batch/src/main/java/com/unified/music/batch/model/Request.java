package com.unified.music.batch.model;

import java.util.UUID;

public abstract class Request {
	private String referenceId = UUID.randomUUID().toString();

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getReferenceId() {
		return referenceId;
	}

	@Override
	public String toString() {
		return "Request [referenceId=" + referenceId + "]";
	}
	
}
