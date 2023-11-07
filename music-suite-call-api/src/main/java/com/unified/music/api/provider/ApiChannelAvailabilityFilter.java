package com.unified.music.api.provider;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CodeDisabledException;
import com.unified.music.entities.channel.Channel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.annotation.Priority;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
@Priority(Integer.MIN_VALUE + 1)
public class ApiChannelAvailabilityFilter implements ContainerRequestFilter {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        String path = containerRequestContext.getUriInfo().getPath();

        if(!path.equals("swagger.json") && !path.equals("swagger.yaml")){

            if(!MusicSuiteConstants.DEFAULT_CHANNEL.isEnabled()){
                throw new IOException(new CodeDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                        .set(ApiException.Metadata.CODE, MusicSuiteConstants.CHANNEL_CODE));
            }
        }
    }
}
