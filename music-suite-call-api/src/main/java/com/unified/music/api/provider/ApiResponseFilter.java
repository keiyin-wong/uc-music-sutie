package com.unified.music.api.provider;

import java.io.IOException;
import java.util.regex.Pattern;

import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;

@Provider
@Priority(Integer.MIN_VALUE)
public class ApiResponseFilter implements ContainerResponseFilter {

	@Autowired HttpServletRequest httpServletRequest;
    

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private static Pattern SLASH = Pattern.compile("/");
    private static String[] splitStringBySlash(String s) {
    	return SLASH.split(s);
    }

    @Override
    public void filter(ContainerRequestContext containerRequestContext, ContainerResponseContext containerResponseContext) throws IOException {
    	
    	// Audit logging
    	String requestIp = "";
    	
    	if(httpServletRequest!=null) {
    		requestIp = httpServletRequest.getHeader("X-FORWARDED-FOR");
    		 if (requestIp == null || "".equals(requestIp)) {
    			 requestIp = httpServletRequest.getRemoteAddr();
             }
    	}
    	String requestMethod = containerRequestContext.getMethod();
        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            String referenceId = containerRequestContext.getHeaderString(MusicSuiteConstants.REFERENCE_ID);

            if(containerResponseContext.getEntity() instanceof ApiResponse){

                ApiResponse apiResponse = (ApiResponse)containerResponseContext.getEntity();
                apiResponse.setReferenceId(referenceId);
                
                int apiResponseCode = apiResponse.getCode();
                
                // If authorization header is set, log the content provider access audit table
                String authorization = containerRequestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
                String username = (String)MDC.get("_username");
//              logger.info("No authorization header found. Request from: {},  Method: {} {} ==> resp code:{}", requestIp,  requestMethod, path, apiResponseCode);

            	// Get value of itemType and itemId
            	String itemType = "";
            	String itemId = "";
            	
            	// itemType is string parse path at first substring before /
                String[] itemTypeArr = ApiResponseFilter.splitStringBySlash(path);
                itemType = itemTypeArr[0];
                
            	if(httpServletRequest!=null) {
            		
            		// POST priority: form body, then path, then response data
                    if(requestMethod.equalsIgnoreCase("post")) {
                		// Form body
                		itemId = httpServletRequest.getParameter("id");
                		
                		// Path for first numeric instance from left
                		for(String possibleItemId : itemTypeArr) {
                     		if(StringUtils.isNumeric(possibleItemId)) {
                     			itemId = possibleItemId;
                     		}
                 		}
                		
                		// Response data
                		if(apiResponse.getData() != null && !apiResponse.getData().equals(true)
                				&& StringUtils.isNumeric(apiResponse.getData().toString())) {
                			itemId = apiResponse.getData().toString();
                		}
                    	
                    	
                 		logger.info("itemId POST: {}", itemId);
                    }
                    // PUT priority: form body target_id, then form body id, then path
                    else if(requestMethod.equalsIgnoreCase("put")) {                    	
                		// Form body for target_id
                		itemId = httpServletRequest.getParameter("target_id");
                		// Form body for id
                		itemId = httpServletRequest.getParameter("id");
                		
                		// Path for first numeric instance from left
                		for(String possibleItemId : itemTypeArr) {
                			if(StringUtils.isNumeric(possibleItemId)) {
                				itemId = possibleItemId;
                			}
                		}
                    	
                    	logger.info("itemId PUT: {}", itemId);
                    }
                    // DELETE priority: path
                    else if(requestMethod.equalsIgnoreCase("delete")) {                    	
                		for(String possibleItemId : itemTypeArr) {
                 			if(StringUtils.isNumeric(possibleItemId)) {
                 				itemId = possibleItemId;
                 			}
                 		}	
                    	
                    	logger.info("itemId DELETE: {}", itemId);
                    }
                    else {
                    	logger.info("{} method invoked with path {}", requestMethod, path);
                    }
            	}           	
            	
            	logger.info("AUDIT LOG: Request from: {}, Method: {} {}, itemType:{}, itemId:{} ==> response code:{}", 
                		requestIp,  requestMethod, path, itemType, itemId, apiResponseCode);
//              logger.info("containerRequestContext Get URL info: {}", containerRequestContext.getUriInfo().getMatchedURIs(false).get(0));

                
            }
        }

        MDC.clear();
    }
}
