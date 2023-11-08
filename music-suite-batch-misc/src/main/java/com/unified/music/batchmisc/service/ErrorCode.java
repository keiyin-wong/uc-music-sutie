package com.unified.music.batchmisc.service;

import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum ErrorCode {
	
	GENERIC_FAIL("Generic.fallback"),
	GENERIC_SUCCESS("Generic.success"),
	CHARGING_SUBSCRIPTION_FAIL("DownloadQueueCleanUpService.simulateApiCallback"),
	
	;
	
	ErrorCode(String errorCodeName){
		if (properties == null) {
        	properties = new Properties();
        	try {
        		properties.load(ErrorCode.class.getResourceAsStream(RESOURCE_BUNDLE_NAME));
        	}
            catch (Exception e) {
                logger.error("Unable to load " + RESOURCE_BUNDLE_NAME + " file from classpath.", e);
                System.exit(1);
            }
        }
		
		this.code = Integer.parseInt((String)properties.get(errorCodeName + ".errorCode"));
		this.message = (String) properties.get(errorCodeName + ".message");
	}

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	private static final String RESOURCE_BUNDLE_NAME = "/error-code.properties";
	
    private Properties properties;

    private Integer code;
    
    private String message;
    
    public Integer getCode() {
        return code;
    }

	public String getMessage() {
		return message;
	}
	
}
