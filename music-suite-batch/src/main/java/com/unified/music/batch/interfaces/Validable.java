package com.unified.music.batch.interfaces;

import java.sql.SQLException;

import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.model.Request;

public interface Validable<T> {
	ResponseCodes validate(T req) throws SQLException;
}
