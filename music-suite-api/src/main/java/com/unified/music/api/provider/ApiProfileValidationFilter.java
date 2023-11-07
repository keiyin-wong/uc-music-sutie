package com.unified.music.api.provider;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.MsisdnInvalidException;
import com.unified.music.api.validator.ProfileValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import javax.annotation.Priority;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Provider
@Priority(Integer.MIN_VALUE + 4)
public class ApiProfileValidationFilter implements ContainerRequestFilter {

    @Autowired
    ProfileValidator profileValidator;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            List<String> pathSegments = Arrays.asList(path.split("/"));
            logger.info("Path segments: {}", pathSegments);

            if(pathSegments.contains("profile")){

                int pathSegmentProfileIndex = pathSegments.indexOf("profile");

                if(pathSegmentProfileIndex + 1 < pathSegments.size()){

                    String profileMsisdnString = pathSegments.get(pathSegmentProfileIndex + 1);

                    Long profileMsisdn;

                    try {

                        profileMsisdn = Long.parseLong(profileMsisdnString);
                        

                        // FIXME no idea what is this for
                        // profileValidator.validateProfile(profileMsisdn);

                    } catch(Exception e){
                    	logger.warn("Validation failed.", e);
                        throw new IOException(new MsisdnInvalidException()
                                .set(ApiException.Metadata.MSISDN, profileMsisdnString));
                    }

                }

            }

        }

    }

}
