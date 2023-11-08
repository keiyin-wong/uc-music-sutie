package com.unified.music.batch.interfaces;

import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.model.Request;

public interface Validable<I extends Request> {
	ResponseCodes validate(I req);
}
