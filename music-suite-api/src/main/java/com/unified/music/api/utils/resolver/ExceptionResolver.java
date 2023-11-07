package com.unified.music.api.utils.resolver;

import com.unified.music.api.exception.ApiException;
import lombok.ToString;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.*;

/* NOTE: highly experimental */
@Component
public class ExceptionResolver {

    @ToString
    public class ExceptionHandler {

        private int errorCode;
        private String errorMessage;

        public ExceptionHandler(int errorCode, String errorMessage) {
            this.errorCode = errorCode;
            this.errorMessage = errorMessage;
        }

        public int getErrorCode() {
            return errorCode;
        }

        public void setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
        }

        public String getErrorMessage() {
            return errorMessage;
        }
    }

    private Logger logger = LoggerFactory.getLogger(ExceptionResolver.class);

    private static final String BUNDLE_NAME = "exception";

    private static final String EXCEPTION_DEFAULT_KEY = "exception.default";

    private ExceptionHandler defaultExceptionHandler = new ExceptionHandler(99999, "This is a generic error");
    private Map<String, ExceptionHandler> exceptionHandlerMap = new HashMap<>();

    @PostConstruct
    public void init() throws Exception {

        ResourceBundle exceptionErrorCodeResource = ResourceBundle.getBundle(BUNDLE_NAME);

        Enumeration<String> resourceBundleKeys = exceptionErrorCodeResource.getKeys();

        while(resourceBundleKeys.hasMoreElements()){

            String key = resourceBundleKeys.nextElement();
            String combinedValue = exceptionErrorCodeResource.getString(key);

            List<String> splittedValue = Arrays.asList(combinedValue.split(";"));

            if(key.equals(EXCEPTION_DEFAULT_KEY)){

                try {
                    defaultExceptionHandler = new ExceptionHandler(Integer.parseInt(splittedValue.get(0)), splittedValue.get(1));
                } catch(Exception e){
                    logger.error("Error in setting default exception handler: {}. Fallback to hardcoded value: {}", combinedValue, defaultExceptionHandler);
                }
            }
            else {

                try {
                    exceptionHandlerMap.put(key, new ExceptionHandler(Integer.parseInt(splittedValue.get(0)), splittedValue.get(1)));
                } catch(Exception e){
                    logger.error("Error in setting exception handler: {} for {}", combinedValue, key);
                    throw e;
                }

            }

        }

        //logger.info("Default exception handler: "+defaultExceptionHandler);
        //logger.info("Exception handler map: "+ exceptionHandlerMap);

    }

    public ExceptionHandler getHandler(Throwable t){

        ExceptionHandler exceptionHandler = null;

        Class targetClass = t.getClass();

        while(!targetClass.equals(Throwable.class)){

            logger.info("Finding exception handler for class: {}", targetClass.getName());

            try {
                exceptionHandler = exceptionHandlerMap.get(targetClass.getName());
            } catch(Exception e){}

            if(exceptionHandler == null){
                targetClass = targetClass.getSuperclass();
            }
            else {
                break;
            }

        }

        if(exceptionHandler == null){
            exceptionHandler = defaultExceptionHandler;
        }
        else {

            ExceptionHandler tempExceptionHandler = new ExceptionHandler(exceptionHandler.getErrorCode(), exceptionHandler.getErrorMessage());

            String errorMessage = tempExceptionHandler.getErrorMessage();

            if(t instanceof ApiException){

                for(Map.Entry<ApiException.Metadata, String > e : ((ApiException) t).getMetadata().entrySet()){
                	errorMessage = StringUtils.replace(errorMessage, e.getKey().getPlaceholder(), e.getValue());
                }
            }

            tempExceptionHandler.setErrorMessage(errorMessage);

            exceptionHandler = tempExceptionHandler;

        }

        return exceptionHandler;

    }

}
