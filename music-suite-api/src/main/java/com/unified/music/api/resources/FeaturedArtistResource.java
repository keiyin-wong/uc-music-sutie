package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.artist.Artist;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.util.Arrays;
import java.util.List;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Path("featured/artist")
@Api(value = "Featured Artist Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class FeaturedArtistResource {

    @Autowired
    private ArtistResource artistResource;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    /*
    * try to use AOP for:
    * - logging purposes, for before and after method, adding and clearing MDC
    * - msisdn regex or country code validation
    * - set reference id to response
    * - exception handling
    * - mapper method, before and after
    *
    * */
    @GET
    @Path("/all")
    public ApiResponse<ApiPagination<Artist>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false)
            @QueryParam("orderedOnly") Boolean orderedOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition,
            @ApiParam(required = false, defaultValue = "true", value = "if the result shall only show published content.")
            @QueryParam("publishedOnly") @DefaultValue(value="true") boolean publishedOnly
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        return artistResource.getFiltered(referenceId, paginationBeanParam, ApprovalStatus.APPROVED.name(), null, false, orderedOnly, orderByDisplayPosition, publishedOnly);

    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/all/reorder")
    public ApiResponse<Boolean> reorderAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "Language ID of language re-order artist")
            @PathParam("languageId") Long languageId,
            List<Artist> artistList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        artistList.toString()
                ), ',')
        );

        return artistResource.reorderAll(referenceId, null, artistList);

    }


}
