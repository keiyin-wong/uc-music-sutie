package com.unified.music.api.provider;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.extractor.UsernameExtractor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import javax.annotation.Priority;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.Base64;
import java.util.List;

@Provider
@Priority(Integer.MIN_VALUE)
public class ApiLoggingRequestFilter implements ContainerRequestFilter {
	
	private static final String AUTHENTICATION_SCHEME_BASIC = "basic";
    private static final String AUTHENTICATION_SCHEME_BEARER = "bearer";
    private static final String AUTHENTICATION_SCHEME_INVALID_TOKEN = "Invalid token";

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {    

    	String tokenType;
    	String username;
    	
        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){
            logger.info("Request headers: "+containerRequestContext.getHeaders().toString());
            
            //Getting the Authorization header
            String authorization = containerRequestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
            logger.info("authorizationCode: {}", authorization);
            
            // If any credentials is provided at authorization header, do the following
            // https://stackoverflow.com/questions/26777083/best-practice-for-rest-token-based-authentication-with-jax-rs-and-jersey
            if(authorization != null) {
            	
            	// Validate Authorization header
            	tokenType = getTokenType(authorization);
            	switch(tokenType){
            		case AUTHENTICATION_SCHEME_BASIC:
            			// Basic Auth
            			// Extract the Basic token from the Authorization header
                        String tokenBasic = authorization.substring(AUTHENTICATION_SCHEME_BASIC.length()).trim();
                    	                    	
                    	String decodedBasicAuthString = new String(Base64.getDecoder().decode(tokenBasic), StandardCharsets.UTF_8);
                    	final String[] basicAuth = decodedBasicAuthString.split(":", 2);
                    	logger.info("UsernameBasicAuth: "+basicAuth[0]);
                    	MDC.put("_username", basicAuth[0]);
                    	break;
                    	
            		case AUTHENTICATION_SCHEME_BEARER:
            			//Bearer token
                    	// Extract the Bearer token from the Authorization header
                        String tokenBearer = authorization.substring(AUTHENTICATION_SCHEME_BEARER.length()).trim();
                    	//logger.info("tokenBearer: {}", tokenBearer);
                    	
                    	try {
            				username = UsernameExtractor.extractUsername(tokenBearer);
            				logger.info("Username: "+username);
            				MDC.put("_username", username);
                        } catch (ParseException e) {
                        	logger.info("ParseException met", e);
                        	
                        }
                    	break;
            		
            		default:
            			logger.warn("Unknown authentication: {}", tokenType);
            	}
            }
   
            String referenceId = containerRequestContext.getHeaderString(MusicSuiteConstants.REFERENCE_ID);

            MDC.put(MusicSuiteConstants.REFERENCE_ID, referenceId);

            MultivaluedMap<String, String> pathParameters = containerRequestContext.getUriInfo().getPathParameters();

            logger.debug(pathParameters.toString());

            List<String> msisdnValues = pathParameters.get(MusicSuiteConstants.MSISDN);

            if(msisdnValues != null && !msisdnValues.isEmpty()){
                MDC.put(MusicSuiteConstants.MSISDN, msisdnValues.get(0));                
            }
            else {
                MultivaluedMap<String, String> queryParameters = containerRequestContext.getUriInfo().getQueryParameters();

                logger.debug("Query parameters: {}" , queryParameters.toString());

                msisdnValues = queryParameters.get(MusicSuiteConstants.MSISDN);

                if(msisdnValues != null && !msisdnValues.isEmpty()){
                    MDC.put(MusicSuiteConstants.MSISDN, msisdnValues.get(0));
                }
            }
        }
    }
    
    private String getTokenType(String authorizationHeader) {
        // The authentication scheme comparison should be case-insensitive
    	
    	if(authorizationHeader.toLowerCase().startsWith(AUTHENTICATION_SCHEME_BEARER)) {
    		return AUTHENTICATION_SCHEME_BEARER;
    	} else 
    		if(authorizationHeader.toLowerCase().startsWith(AUTHENTICATION_SCHEME_BASIC)) {
    		return AUTHENTICATION_SCHEME_BASIC;
    	} else {
    		logger.warn("Unknown authorization header: {}", authorizationHeader);
    		return AUTHENTICATION_SCHEME_INVALID_TOKEN;
    	}
    }
}
