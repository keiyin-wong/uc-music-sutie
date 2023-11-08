package com.unified.music.batch.interfaces;

import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.model.Request;

public interface PreProcessable<I extends Request> {
	I preProcess(I req);
}
