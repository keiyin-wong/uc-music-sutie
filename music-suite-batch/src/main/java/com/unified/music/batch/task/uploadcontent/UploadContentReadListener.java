package com.unified.music.batch.task.uploadcontent;

import java.io.File;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ItemReadListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import com.unified.batch.file.reader.CustomFlatFileItemReader;
import com.unified.music.batch.services.DummyApiService;
import com.unified.music.batch.utils.FileOperationUtils;

/**
 * Aware of input file parent folder  and inject into writer.
 * @author ym_low
 *
 */
@Component
public class UploadContentReadListener implements ItemReadListener<UploadContentRequest> {
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	DummyApiService apiService;
	
	

	@Override
	public void beforeRead() {
	}

	@Override
	public void afterRead(UploadContentRequest item) {
		
		if(item != null && apiService.createCpNameFolder) {
			
			String cpName = FileOperationUtils.getParentDirectoryName(item.getOriginateFilePath());
			
			UploadContentWriter writer = (UploadContentWriter) context.getBean("uploadcontentJob-new-itemWriter");
			File currentOutputDir = Paths.get(apiService.outputDirectory).resolve(cpName).toFile();
			log.debug("current outputDir: {}", currentOutputDir);
			writer.setCurrentOutputDir(currentOutputDir);
			
			CustomFlatFileItemReader reader = (CustomFlatFileItemReader) context.getBean("uploadcontentJob-new-flatFileReader");
			Resource backupDir = new FileSystemResource(Paths.get(apiService.backupDir).resolve(cpName).toFile());
			log.debug("current backupDir: {}", backupDir);
			reader.setBackupDirectory(backupDir);
		}
		
	}

	@Override
	public void onReadError(Exception ex) {
		// TODO Auto-generated method stub
		
	}


}

