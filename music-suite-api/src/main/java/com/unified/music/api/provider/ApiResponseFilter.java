package com.unified.music.api.provider;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.ext.Provider;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.AccessAudit;
import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import com.unified.music.security.dao.mapper.SecurityDAO;

@Provider
@Priority(Integer.MIN_VALUE)
public class ApiResponseFilter implements ContainerResponseFilter {

	@Autowired HttpServletRequest httpServletRequest;
    
	@Autowired
	SecurityDAO securityDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext, ContainerResponseContext containerResponseContext) throws IOException {

    	// Audit logging
    	String requestIp = "";
    	
    	if(httpServletRequest!=null) {
    		requestIp = httpServletRequest.getHeader("X-FORWARDED-FOR");
    		 if (requestIp == null || requestIp.isEmpty()) {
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
                List<String> itemTypeArr = Arrays.asList(path.split("/"));
                itemType = itemTypeArr.get(0);
                
            	if(httpServletRequest!=null) {
            		
            		// POST priority: form body, then path, then response data
                    if(requestMethod.equalsIgnoreCase("post")) {
                    	
                    	// Form body
                    	Map<String, String[]> parameterMap = httpServletRequest.getParameterMap();
                		for(String key :parameterMap.keySet()) {
                			if(key.toLowerCase().endsWith("id")) {
                				itemId = httpServletRequest.getParameter(key);
                			}
                		}
                		
                		// Form body multipart
                		// TODO make this work
//                		if(itemId.isEmpty() && ServletFileUpload.isMultipartContent(httpServletRequest)) {
//                			try {
//    							for(FileItem item : new ServletFileUpload(new DiskFileItemFactory()).parseRequest(new ServletRequestContext(httpServletRequest))) {
//    								logger.info("item.getFieldName(): {}", item.getFieldName());
//    								if(item.isFormField() && item.getFieldName().toLowerCase().endsWith("id")) {
//    									itemId = item.getString();
//    								}
//    							}
//                			} catch (FileUploadException e) {
//    							e.printStackTrace();
//    						}
//                		}
                		
                		// Path for first numeric instance from left
                		for(String pathChunk : itemTypeArr) {
                			if(itemId.isEmpty() && StringUtils.isNumeric(pathChunk)) {
                    			itemId = pathChunk;
                    			break;
                    		}
                		}
                    	
                    	// Response data
                    	if(itemId.isEmpty() && apiResponse.getData() != null && StringUtils.isNumeric(apiResponse.getData().toString())) {
                    		itemId = apiResponse.getData().toString();
                    	}
                    	
                 		logger.info("itemId POST: {}", itemId);
                    }
                    // PUT priority: form body target_id, then form body id, then path
                    else if(requestMethod.equalsIgnoreCase("put")) {
                		
                		// Form body
                    	Map<String, String[]> parameterMap = httpServletRequest.getParameterMap();
                		for(String key :parameterMap.keySet()) {
                			if(key.toLowerCase().endsWith("id")) {
                				itemId = httpServletRequest.getParameter(key);
                			}
                		}
                		
                		// Path for first numeric instance from left
                		for(String pathChunk : itemTypeArr) {
                			if(itemId.isEmpty() && StringUtils.isNumeric(pathChunk)) {
                    			itemId = pathChunk;
                    			break;
                    		}
                		}
                		
                    	logger.info("itemId PUT: {}", itemId);
                    }
                    // DELETE priority: path
                    else if(requestMethod.equalsIgnoreCase("delete")) {
                    	for(String pathChunk : itemTypeArr) {
                			if(itemId.isEmpty() && StringUtils.isNumeric(pathChunk)) {
                    			itemId = pathChunk;
                    			break;
                    		}
                		}
                    	logger.info("itemId DELETE: {}", itemId);
                    }
                    else {
                    	logger.info("{} method invoked with path {}", requestMethod, path);
                    }
            	}
            	if(username != null && !username.isEmpty()){
            		try {
                   	 	List<AccessAudit> accessAuditList = new ArrayList<AccessAudit>(); 
                        ContentProviderAccess contentProviderAccessResult = new ContentProviderAccess();
                        AccessAudit accessAudit = new AccessAudit();
    					ContentProviderAccess contentProvider = this.securityDAO.getContentProviderAccessMapper().getByUsername(username);
    					
    					if(contentProvider != null) {
    						logger.info("Username: {} matches. Preparing to insert content provider access audit...",
    								contentProvider.getUsername());
    	                   	accessAudit.setId(contentProvider.getId());
    	                   	accessAudit.setAccessId(contentProvider.getId());
    					}
    					
    	            	// Insert content provider access audit if match user name
    					if(!requestMethod.equalsIgnoreCase("GET") && accessAudit.getAccessId() != 0){
    						if(requestIp != null && !requestIp.isEmpty()) {
    	                		accessAudit.setIpAddress(requestIp);
    	                	}
    	                    accessAudit.setUsername((String)MDC.get("_username"));
    	                    if(itemType != null && !itemType.isEmpty()) {
    	                    	accessAudit.setItemType(itemType);
    	                    }
    	                    if(path != null && !path.isEmpty()) {
    	                    	accessAudit.setPathVisited(requestMethod + " " + path);
    	                    }
    	                    if(itemId != null && !itemId.isEmpty()) {
    	                    	accessAudit.setItemId(Long.parseLong(itemId));
    	                    }
    	                    
    	                    accessAuditList.add(accessAudit);
    	                    logger.info("Add item to accessAuditList: {}", accessAuditList);
    	                    
    	                    contentProviderAccessResult.setAccessAuditList(accessAuditList);
    	                    logger.info("Inserting accessAudit: "+contentProviderAccessResult.toString());
    	                    
    	                    int inserted = securityDAO.getContentProviderAccessAuditMapper().insertByContentProviderAccess(contentProviderAccessResult);
    	                  	if(inserted <= 0){
    	                  		logger.error("Insert to access audit failed!");
    	                  	}
    	                  	else {
    	                  		logger.info("Insert to access audit success");
    	                  	}
    					}
    				}
                	catch (SQLException e) {
    					logger.error("SQLException: ", e);
    				}
            	}           	
            	
            	logger.info("AUDIT LOG: Request from: {}, Method: {} {}, itemType:{}, itemId:{} ==> response code:{}", 
                		requestIp,  requestMethod, path, itemType, itemId, apiResponseCode);
//              logger.info("containerRequestContext Get URL info: {}", containerRequestContext.getUriInfo().getMatchedURIs(false).get(0));

                Object apiResponseData = apiResponse.getData();

                if(apiResponseData != null){

                    logger.info("Api response data type: "+apiResponseData.getClass().getName());

                    if(apiResponseData instanceof ApiRawFileHolder){

                        ApiRawFileHolder apiRawFileHolder = (ApiRawFileHolder)apiResponseData;

                        if(apiRawFileHolder != null){
                            containerResponseContext.getHeaders().putSingle(HttpHeaders.CONTENT_TYPE, apiRawFileHolder.getContentType());
                            containerResponseContext.setEntity(apiRawFileHolder.getByteStream());
                        }
                        else {
                            containerResponseContext.getHeaders().putSingle(HttpHeaders.CONTENT_TYPE, MediaType.TEXT_PLAIN);
                            containerResponseContext.setEntity("");
                        }
                    }
                }
            }
        }

        MDC.clear();
    }
}
