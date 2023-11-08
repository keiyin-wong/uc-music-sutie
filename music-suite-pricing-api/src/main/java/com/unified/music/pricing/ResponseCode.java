package com.unified.music.pricing;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

public enum ResponseCode {
    SUCCESS,
    
    REQUEST_VALIDATION_FAIL,
    
    RESPONSE_EMPTY,
    
    USER_LOW_BALANCE;
    

    private static final String PATH = "/response_code.properties";

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private Properties properties;

    private Integer code;
    
    private String message;

    /**
     * Credits to 
     * <br>
     * https://stackoverflow.com/questions/4908973/java-property-file-as-enum
     * <br>
     * https://stackoverflow.com/questions/21110323/how-to-load-values-for-java-enum-elements-from-a-file
     */
    private void init() {
        if (properties == null) {
        	properties = new Properties();
        	// Able to hot reload, but response codes should not do so
            try(InputStream input = new FileInputStream(new File(new ClassPathResource(PATH).getURI()).getAbsolutePath())) {
            	properties.load(input);
            }
            catch (Exception e) {
                logger.error("Unable to load " + PATH + " file from classpath.", e);
                System.exit(1);
            }
        }
        
        code = Integer.parseInt((String)properties.get(this.toString() + ".CODE"));
        message = (String) properties.get(this.toString() + ".MSG");
    }

    public Integer getCode() {
        if (code == null) {
            init();
        }
        return code;
    }

	public String getMessage() {
		if (message == null) {
            init();
        }
		return message;
	}
}
