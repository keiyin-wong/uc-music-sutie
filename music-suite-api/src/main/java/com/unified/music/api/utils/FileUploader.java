package com.unified.music.api.utils;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.unified.music.api.utils.resolver.FileNameResolver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileUploader {

    private static Logger logger = LoggerFactory.getLogger(FileUploader.class);
    
    public FileUploader(){
    	super();
    }
    
    public static String getActualTempFileName(String fileName) throws Exception {
    	String actualTempFileName = FileNameResolver.resolveTempFileName(fileName);
    	return actualTempFileName;
    }

    public static void uploadFile(String fileName, InputStream inputStream) throws Exception {
        String actualFileName = FileNameResolver.resolveFileName(fileName);
        FileUploader.uploadActualFile(actualFileName, inputStream);
    }

    public static void uploadTempFile(String fileName, InputStream inputStream) throws Exception {
        String actualFileName = FileNameResolver.resolveTempFileName(fileName);
        FileUploader.uploadActualFile(actualFileName, inputStream);
    }

    private static void uploadActualFile(String actualFileName, InputStream inputStream) throws Exception {
        File actualFile = new File(actualFileName);
        if(!actualFile.exists()){
            if(!actualFile.getParentFile().exists()){
                actualFile.getParentFile().mkdirs();
            }
            actualFile.createNewFile();
        }

        FileOutputStream fileOutputStream = new FileOutputStream(actualFile);

        logger.debug("Uploading: {}", actualFileName);

        IOUtils.copy(inputStream, fileOutputStream);
        IOUtils.closeQuietly(inputStream);
        IOUtils.closeQuietly(fileOutputStream);
    }

    public static boolean removeTempFile(String fileName) throws Exception {
        String actualFileName = FileNameResolver.resolveTempFileName(fileName);
        return FileUploader.removeActualFile(actualFileName);
    }

    private static boolean removeActualFile(String actualFileName) {
        boolean isDeleted = false;
        File actualFile = new File(actualFileName);
        if(actualFile.exists() && actualFile.isFile()){        	
            isDeleted = actualFile.setWritable(true) && actualFile.delete();
            logger.info("Deleting: {}, success: {}", actualFileName, isDeleted);
        }
        return isDeleted;
    }
    
    public static boolean removePermFile(String fileName) throws Exception {
    	String actualFileName = FileNameResolver.resolveFileName(fileName);
    	return FileUploader.removeActualFile(actualFileName);
    }

    public static boolean checkTempFile(String fileName) {
        String actualFileName = FileNameResolver.resolveTempFileName(fileName);
        return FileUploader.checkActualFile(actualFileName);
    }

    private static boolean checkActualFile(String actualFileName) {
        File actualFile = new File(actualFileName);
        boolean isExisted = actualFile.exists() && actualFile.isFile();
        logger.info("Checking actual file: {}, exists?: {}", actualFileName, isExisted);
        return isExisted;
    }

    public static boolean saveTempFile(String tempFileName, String fileName) {
        boolean isSaved = false;

        String actualTempFileName = FileNameResolver.resolveTempFileName(tempFileName);
        String actualFileName = FileNameResolver.resolveFileName(fileName);

        File actualTempFile = new File(actualTempFileName);        
        File actualFile = new File(actualFileName);
        
        boolean isDeleted = false;
        
        if(actualFile.exists() && actualFile.isFile()) {
        	// To guarantee the deletion can be executed successfully        	
        	isDeleted = actualFile.setWritable(true) && actualFile.delete();
        }
        logger.info("actualFile isDeleted: {}", isDeleted);

        try {
			FileUtils.copyFile(actualTempFile, actualFile);
			isSaved = true;
		} catch (IOException e) {
			isSaved = false;
			logger.info("IOException while copyFile, e: {}", e.getMessage(), e);
		} catch (Exception e) {
			isSaved = false;
			logger.info("Exception while copyFile, e: {}", e.getMessage(), e);
		}
        logger.info("copyFile operation = isSaved: {}", isSaved);
        
        boolean isDeletedTempFile = false;
        
        if (actualTempFile.exists() && actualTempFile.isFile()) {
        	// To guarantee the deletion can be executed successfully
        	isDeletedTempFile = actualTempFile.setWritable(true) && actualTempFile.delete();
        }
        logger.info("tempFile isDeletedTempFile: {}", isDeletedTempFile);

        logger.info("Saving: {} to {}, success: {}", actualTempFileName, actualFileName, isSaved  );
        return isSaved;
    }
}
