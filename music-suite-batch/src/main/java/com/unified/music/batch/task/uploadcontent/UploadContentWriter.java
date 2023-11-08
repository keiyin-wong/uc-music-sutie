package com.unified.music.batch.task.uploadcontent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.ItemStreamException;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import com.unified.batch.file.FileNameGenerator;

/**
 * Allows creation of input folder sub-directories at output folder and put inside output file respectively 
 *
 * @see com.unified.batch.file.writer.CustomFlatFileItemWriter
 * @author ym_low
 *
 */
@Component
public class UploadContentWriter extends FlatFileItemWriter {
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	private FileNameGenerator fileNameGenerator;
	private Resource resource;
	private boolean deleteZeroByteFile = true;
	private boolean disableUseTempFileForWriting = true;
	private File outputFile = null;
	
	// To be inject from read listener
	private File currentOutputDir;
	
	@Override
	public void open(ExecutionContext executionContext) throws ItemStreamException {
		setResource(resource);
		super.open(executionContext);
	}

	@Override
	public void setResource(Resource resource) {
		this.resource = resource;
		if (resource == null) {
			log.error("Output Directory Cannot Be Empty!!!!");
		}
		try {
			File outputDir = resource.getFile();

			if (!outputDir.exists()) {
				log.info("Creating Directory For ::: " + outputDir.getAbsolutePath());
				outputDir.mkdirs();
			}
			log.info("Current Output Directory ::: " + outputDir.getAbsolutePath());

			String directorySeparator = "/";

			if (outputDir.getAbsolutePath().contains("\\")) {
				directorySeparator = "\\";
			}

			outputFile = new File((outputDir != null && outputDir.getAbsolutePath().endsWith(directorySeparator))
					? outputDir.getAbsolutePath() + getFileNameGenerator().generateFileName()
					: outputDir.getAbsolutePath() + directorySeparator + getFileNameGenerator().generateFileName());
			log.info("Output File ::: " + outputFile.getAbsolutePath());

			if (!disableUseTempFileForWriting) {
				outputFile = new File(outputFile.getAbsoluteFile() + ".tmp");
			}
			resource = new FileSystemResource(outputFile);
		} catch (IOException e) {
			log.error("Could Not Find File With Current Output Directory " + resource.getFilename());
		}
		super.setResource(resource);
	}
	
	@Override
	public void close() {
		super.close();

		String fileName = outputFile.getAbsolutePath();
		
		if (deleteZeroByteFile) {
			if (log.isDebugEnabled()) {
				log.debug("Removing File : " + outputFile.getName());
			}

			if (outputFile.length() == 0) {
				if (!outputFile.delete()) {
					if (log.isDebugEnabled()) {
						log.debug("Empty File Remove Fail for : " + fileName);
					}
				}
			}
		}

		if (!disableUseTempFileForWriting) {
			if (log.isDebugEnabled()) {
				log.debug("Renaming File " + fileName + " to " + fileName.substring(0, fileName.length() - 4));
			}

			fileName = fileName.substring(0, fileName.length() - 4);
			outputFile.renameTo(new File(fileName));
		}
		
		// Move original output file to its child directory
		if(currentOutputDir != null && outputFile.exists()) {
			Path newOutputFile = currentOutputDir.toPath().resolve(outputFile.getName());
			
			try {
				if(currentOutputDir.mkdirs()) {
					log.info("Output folder created: {}", currentOutputDir);
				}
				if(!Files.exists(newOutputFile, LinkOption.NOFOLLOW_LINKS)) {
					Files.copy(outputFile.toPath(), newOutputFile, StandardCopyOption.REPLACE_EXISTING);
					Files.deleteIfExists(outputFile.toPath());
				}
			} catch (IOException e) {
				throw new IllegalStateException("Unable to create or move output file", e);
			}
		}
	}

	public Resource getResource() {
		return resource;
	}

	public FileNameGenerator getFileNameGenerator() {
		return fileNameGenerator;
	}

	public void setFileNameGenerator(FileNameGenerator fileNameGenerator) {
		this.fileNameGenerator = fileNameGenerator;
	}

	public void setDeleteZeroByteFile(boolean deleteZeroByteFile) {
		this.deleteZeroByteFile = deleteZeroByteFile;
	}

	public void setDisableUseTempFileForWriting(boolean disableUseTempFileForWriting) {
		this.disableUseTempFileForWriting = disableUseTempFileForWriting;
	}

	public File getCurrentOutputDir() {
		return currentOutputDir;
	}

	public void setCurrentOutputDir(File currentOutputDir) {
		this.currentOutputDir = currentOutputDir;
	}
}
