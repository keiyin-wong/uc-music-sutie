package com.unified.music.api.provider;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CodeDisabledException;
import com.unified.music.api.exception.fail.CodeNotExistedException;
import com.unified.music.entities.service.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.annotation.Priority;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Provider
@Priority(Integer.MIN_VALUE + 3)
public class ApiServiceAvailabilityFilter implements ContainerRequestFilter {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            List<String> pathSegments = Arrays.asList(path.split("/"));

            if(pathSegments.contains("service")){

                int pathSegmentServiceIndex = pathSegments.indexOf("service");

                if(pathSegmentServiceIndex + 1 < pathSegments.size()){

                    String serviceCode = pathSegments.get(pathSegmentServiceIndex + 1);

                    Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

                    if(service == null){

                        throw new IOException(new CodeNotExistedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                                .set(ApiException.Metadata.CODE, serviceCode));
                    }
                    else {

                        if(!service.isEnabled()){
                            throw new IOException(new CodeDisabledException()
                                .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                                .set(ApiException.Metadata.CODE, serviceCode));
                        }
                    }
                }
            }
        }
    }
}
