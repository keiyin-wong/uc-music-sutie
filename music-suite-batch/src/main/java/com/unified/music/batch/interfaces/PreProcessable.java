package com.unified.music.batch.interfaces;

import java.sql.SQLException;

import com.unified.music.batch.model.Request;

public interface PreProcessable<T> {
	T preProcess(T req) throws SQLException;
}
