package com.unified.music.api.utils.extractor;

import org.glassfish.jersey.media.multipart.FormDataContentDisposition;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FileTypeExtractor {

    public static String extractFileTypeFromContentDisposition(FormDataContentDisposition contentDisposition){

        if(contentDisposition == null) {
        	return "";
        }
        
        return Optional.ofNullable(contentDisposition.getFileName())
  	  	      .filter(f -> f.contains("."))
  	  	      .map(f -> f.substring(contentDisposition.getFileName().lastIndexOf(".") + 1).toLowerCase()).orElse("");
    }

}
