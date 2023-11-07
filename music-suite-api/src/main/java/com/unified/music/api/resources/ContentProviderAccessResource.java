package com.unified.music.api.resources;

import java.util.Arrays;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import com.unified.music.security.dao.mapper.SecurityDAO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("content-provider-access")
@Api(value = "Content Provider Access Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ContentProviderAccessResource {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	SecurityDAO securityDAO;
	
	@GET
	@Path("/{username}")
	public ApiResponse<ContentProviderAccess> getByUsername(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
			@PathParam("username") String username
			) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("username="+username), ',')
        );
        
        ApiResponse<ContentProviderAccess> response = new ApiResponse<>();
        ContentProviderAccess selectedCpAccess = securityDAO.getContentProviderAccessMapper().getByUsername(username);
        response.setData(selectedCpAccess);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
	}
}
