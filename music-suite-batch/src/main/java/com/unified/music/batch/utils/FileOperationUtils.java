package com.unified.music.batch.utils;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.unified.music.batch.task.uploadcontent.UploadContentRequest;

public class FileOperationUtils {
	
	private FileOperationUtils() {
	}
	
	private static final Logger log = LoggerFactory.getLogger(FileOperationUtils.class);
	
	private static final String DIR_NOT_EXISTS_PREFIX = "File path does not contain directory: ";
	
	public static File getParentDirectory(String currentFilePath) {
		File f = new File(currentFilePath);
		if(f.getParentFile() != null) {
			return f.getParentFile();
		}
		else {
			throw new IllegalArgumentException("File path does not exist: " + currentFilePath);
		}
	}
	public static String getParentDirectoryName(String currentFilePath) {
		return getParentDirectory(currentFilePath).getName();
	}
	public static File getArtistOrAlbumDirectoryPath(UploadContentRequest req) {
		File f = getParentDirectory(req.getOriginateFilePath());
		if(f.exists()) {
			DirectoryStream.Filter<Path> filter = new DirectoryStream.Filter<Path>() {
		         public boolean accept(Path file) throws IOException {
		        	 String name = file.getFileName().toString();
		        	 if(name.toLowerCase().startsWith("ima") ||  // image
								name.toLowerCase().startsWith("img")) {
							return Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS);
		        	 }
		        	 return false;
		         }
		    };
		    
		    try(DirectoryStream<Path> stream = Files.newDirectoryStream(f.toPath(), filter)) {
		    	for(Path path : stream) {
		    		return path.toFile();
		    	}
		    } catch (IOException e) {
		    	log.error("Exception at getArtistOrAlbumDirectoryPath", e);
			}
		}
		throw new IllegalArgumentException(DIR_NOT_EXISTS_PREFIX + f.toPath().resolve("img").toAbsolutePath());
	}
	public static File getContentPlaybackDirectoryPath(UploadContentRequest req) {
		File f = getParentDirectory(req.getOriginateFilePath());
		if(f.exists()) {
			DirectoryStream.Filter<Path> filter = new DirectoryStream.Filter<Path>() {
		         public boolean accept(Path file) throws IOException {
		        	 String name = file.getFileName().toString();
		        	 if(name.toLowerCase().startsWith("wav") ||
								name.toLowerCase().startsWith("ala") || // ALAW 
								name .toLowerCase().startsWith("ula")) { // ULAW
							return Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS);
		        	 }
		        	 return false;
		         }
		    };
		    
		    try(DirectoryStream<Path> stream = Files.newDirectoryStream(f.toPath(), filter)) {
		    	for(Path path : stream) {
		    		return path.toFile();
		    	}
		    } catch (IOException e) {
		    	log.error("Exception at getArtistOrAlbumDirectoryPath", e);
			}
		}
		throw new IllegalArgumentException(DIR_NOT_EXISTS_PREFIX + f.toPath().resolve("wav").toAbsolutePath());
	}
	public static File getContentWebPreviewDirectoryPath(UploadContentRequest req) {
		File f = getParentDirectory(req.getOriginateFilePath());
		if(f.exists()) {
			DirectoryStream.Filter<Path> filter = new DirectoryStream.Filter<Path>() {
		         public boolean accept(Path file) throws IOException {
		        	 String name = file.getFileName().toString();
		        	 if(name.toLowerCase().startsWith("mp3") || 
								name.toLowerCase().startsWith("web")) {
							return Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS);
		        	 }
		        	 return false;
		         }
		    };
		    
		    try(DirectoryStream<Path> stream = Files.newDirectoryStream(f.toPath(), filter)) {
		    	for(Path path : stream) {
		    		return path.toFile();
		    	}
		    } catch (IOException e) {
		    	log.error("Exception at getArtistOrAlbumDirectoryPath", e);
			}
		}
		throw new IllegalArgumentException(DIR_NOT_EXISTS_PREFIX + f.toPath().resolve("mp3").toAbsolutePath());
	}
	
	public static File getContentIvrPreviewDirectoryPath(UploadContentRequest req) {
		File f = getParentDirectory(req.getOriginateFilePath());
		if(f.exists()) {
			
			DirectoryStream.Filter<Path> filter = new DirectoryStream.Filter<Path>() {
		         public boolean accept(Path file) throws IOException {
		        	 String name = file.getFileName().toString();
		        	 if(name.toLowerCase().startsWith("ivr")) {
							return Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS);
		        	 }
		        	 return false;
		         }
		    };
		    
		    try(DirectoryStream<Path> stream = Files.newDirectoryStream(f.toPath(), filter)) {
		    	for(Path path : stream) {
		    		return path.toFile();
		    	}
		    } catch (IOException e) {
		    	log.error("Exception at getArtistOrAlbumDirectoryPath", e);
			}
		}
		throw new IllegalArgumentException(DIR_NOT_EXISTS_PREFIX + f.toPath().resolve("ivr").toAbsolutePath());
	}
	
	/**
	 * 
	 * <p>Returns case sensitive actual name of file in file system by I/O traversal, first matching result only.
	 * 
	 * <p>In case sensitive file systems, like ext4, file names cannot be detected if file name provided is not exact.
	 * 
	 * <p>This method uses {@link DirectoryStream} , a faster approach than {@link File#list()}.
	 * <p>Use case: Process only the 10 first files of directory with more than 60 000 files. 
	 * With the java.nio approach, a stream is opened and the files are processed as needed, the stream is closed after the 10th file.
	 * With NIO, the benchmark returns ~160 ms, with the classical approach it was ~73500 ms
	 * {@link https://stackoverflow.com/a/50088202}
	 * 
	 * @param folder the parent directory of fileName
	 * @param fileName the case insensitive file name to be found
	 * @return
	 */
	public static Optional<String> getActualFileName(Path folder, String fileName) {
		 
		
		DirectoryStream.Filter<Path> filter = new DirectoryStream.Filter<Path>() {
	         public boolean accept(Path file) throws IOException {
	             return file.getFileName().toString().equalsIgnoreCase(fileName);
	         }
	    };
		try(DirectoryStream<Path> stream = Files.newDirectoryStream(folder, filter)) {
			
			// Returns first match only
			for(Path file : stream) {
				log.info("Actual file found: {}", file.toAbsolutePath());
				return Optional.of(file.getFileName().toString());
			}
			
		} catch (IOException e) {
			log.error("Exception when streaming directory: {} with fileName: {}", folder, fileName, e);
		}
		
		// Should not reach here
		log.warn("Actual file name not found for: {} with fileName: {}", folder, fileName);
		return Optional.empty();
	}
}
