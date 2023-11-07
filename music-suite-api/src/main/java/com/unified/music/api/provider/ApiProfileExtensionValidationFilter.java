package com.unified.music.api.provider;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.annotation.Priority;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import org.glassfish.jersey.server.ContainerRequest;
import org.glassfish.jersey.uri.UriTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.validator.MsisdnValidator;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.entities.service.Service;

@Provider
@Priority(Integer.MIN_VALUE + 5)
public class ApiProfileExtensionValidationFilter implements ContainerRequestFilter {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private List<String> exclusionMatchedTemplate = new ArrayList<>();
    
    @PostConstruct
    public void init(){
    	this.exclusionMatchedTemplate.add("/service/{serviceCode}/profile/{msisdn}/downloaded-content");
    	this.exclusionMatchedTemplate.add("/service/{serviceCode}/profile/{msisdn}/playback");
    	
    }

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            List<String> pathSegments = Arrays.asList(path.split("/"));
            
            
            if(pathSegments.contains("service") && pathSegments.contains("profile")){            	
            	// check if it is autoSub request
            	boolean autoSub = false;
            	           		        			
    			ContainerRequest request = (ContainerRequest) containerRequestContext;
    			request.bufferEntity();
    			
    			for(UriTemplate uriTemplate : request.getUriInfo().getMatchedTemplates()){
    				logger.info("ContainerRequest getMatchedTemplates: {}", uriTemplate.getTemplate());
    				
    				if(this.exclusionMatchedTemplate.contains(uriTemplate.getTemplate())){
    					// skip checking
    					autoSub = true;
    					break;
    				}
    			}    
            	         	
                
            	if(!autoSub){
            		int pathSegmentServiceIndex = pathSegments.indexOf("service");
                    int pathSegmentProfileIndex = pathSegments.indexOf("profile");

                    if((pathSegmentServiceIndex + 1 < pathSegments.size())
                            && (pathSegmentProfileIndex + 1 < pathSegments.size())){

                        String serviceCode = pathSegments.get(pathSegmentServiceIndex + 1);

                        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

                        String profileMsisdnString = pathSegments.get(pathSegmentProfileIndex + 1);

                        Long profileMsisdn;

                        try {

                            profileMsisdn = Long.parseLong(profileMsisdnString);
                            MsisdnValidator.validateMsisdn(profileMsisdn);
                            
                            profileExtensionValidator.validateProfileExtension(profileMsisdn, service);

                        } catch(Exception e){
                            throw new IOException(new ProfileNotFoundException()
                                    .set(ApiException.Metadata.MSISDN, profileMsisdnString));
                        }

                    }
            	}
            }

        }

    }

}
