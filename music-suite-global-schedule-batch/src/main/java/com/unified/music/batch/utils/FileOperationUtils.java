package com.unified.music.batch.utils;

import java.io.File;

public class FileOperationUtils {
	
	public static final String fileSeperator = System.getProperty("file.separator");
	
	public static String getParentDirectoryPath(String currentFilePath) {
		File f = new File(currentFilePath);
		if(f.getParentFile() != null) {
			return f.getParentFile().getPath();
		}
		else {
			throw new IllegalArgumentException("File path does not exist: " + currentFilePath);
		}
	}
	public static String getParentDirectoryName(String currentFilePath) {
		File f = new File(currentFilePath);
		if(f.getParentFile() != null) {
			return f.getParentFile().getName();
		}
		else {
			throw new IllegalArgumentException("File path does not exist: " + currentFilePath);
		}
	}
}
