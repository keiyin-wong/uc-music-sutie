package com.unified.music.api.provider;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.InvalidAccessException;
import com.unified.music.api.utils.extractor.UsernameExtractor;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import com.unified.music.security.dao.mapper.SecurityDAO;

import org.glassfish.jersey.media.multipart.FormDataMultiPart;
import org.glassfish.jersey.message.internal.MediaTypes;
import org.glassfish.jersey.server.ContainerRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.Form;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

@Provider
@Priority(Integer.MIN_VALUE + 2)
public class ApiContentProviderSecurityFilter implements ContainerRequestFilter {
	
	@Autowired HttpServletRequest httpServletRequest;

	@Autowired
	SecurityDAO securityDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            if(path.startsWith("advertisement") || path.startsWith("artist") || path.startsWith("album")
                    || path.startsWith("bundle") || path.startsWith("content") || path.startsWith("record-label")
              ){

                logger.info("This is related to content provider");

                String method = containerRequestContext.getMethod();

                //NOTE: consider revising this block again
                if(!method.equals(HttpMethod.GET)){

                    String authorization = containerRequestContext.getHeaderString(HttpHeaders.AUTHORIZATION);

                    if(authorization != null && !authorization.isEmpty()){

                        try {

                            String username = UsernameExtractor.extractUsername(authorization);

                            logger.info("Username: "+username);

                            if(containerRequestContext instanceof ContainerRequest){

                                ContainerRequest containerRequest = (ContainerRequest)containerRequestContext;

                                logger.info("Container request: "+containerRequest);

                                if(containerRequest.hasEntity()){

                                    containerRequest.bufferEntity();

                                    Long contentProviderId = null;

                                    if(MediaTypes.typeEqual(javax.ws.rs.core.MediaType.APPLICATION_FORM_URLENCODED_TYPE, containerRequest.getMediaType())){
                                        logger.info("Normal form");
                                        Form form = containerRequest.readEntity(Form.class);
                                        contentProviderId = Long.parseLong(form.asMap().getFirst("contentProviderId"));
                                    }
                                    else if(MediaTypes.typeEqual(javax.ws.rs.core.MediaType.MULTIPART_FORM_DATA_TYPE, containerRequest.getMediaType())){
                                        logger.info("Form multipart");
                                        FormDataMultiPart formDataMultiPart = containerRequest.readEntity(FormDataMultiPart.class);
                                        contentProviderId = Long.parseLong(formDataMultiPart.getField("contentProviderId").getValue());
                                    }
                                    // TODO retrieve CP ID from database, based on username
                                    
                                    if(contentProviderId != null){      	
                                    	
                                        List<ContentProviderAccess> contentProviderAccess = this.securityDAO.getContentProviderAccessMapper().getByContentProviderId(contentProviderId);

                                        if(contentProviderAccess == null){
                                            throw new IOException(new InvalidAccessException()
                                                    .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                                                    .set(ApiException.Metadata.ID, contentProviderId));
                                        }
                                        else {
                                            List<ContentProviderAccess> matched = contentProviderAccess.stream()
                                                    .filter(cpa -> cpa.getUsername().equals(username)).collect(Collectors.toList());

                                            if(matched == null || matched.isEmpty()){
                                                throw new IOException(new InvalidAccessException()
                                                        .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                                                        .set(ApiException.Metadata.ID, contentProviderId));
                                            }
                                        } 
                                        logger.info("Setting _cpId: {}", contentProviderId);
                                        httpServletRequest.setAttribute("_cpId", contentProviderId);
                                    }
                                }
                            }
                        } catch(ParseException e){
                            logger.info("Exception: {}", e.getMessage());
                        } catch(SQLException e){
                            logger.info("Exception: {}", e.getMessage());
                        } catch(Exception e){
                            throw new IOException(e);
                        }
                    }
                }
            }
        }
    }
}