package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.List;
import javax.ws.rs.BeanParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.channel.Channel;
import com.unified.music.core.dao.mapper.CoreDAO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("channel")
@Api(value = "Channel Service", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChannelResource {
	 
	 @Autowired
	 CoreDAO coreDAO;
	
	 private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@GET
    @Path("/all")
    public ApiResponse<ApiPagination<Channel>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Channel>> response = new ApiResponse<>();

        ApiPagination<Channel> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getChannelMapper().countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Channel> channelList = coreDAO.getChannelMapper().getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(channelList);

        response.setData(pagination);

        return response;
    }
	
	
	@GET
	@Path("/filter")
	public ApiResponse<ApiPagination<Channel>> getFiltered(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value="\"true\" = get visible channels, \"false\" = get hidden channels, \"null\" = get all")
            @QueryParam("show") Boolean showOnly,
            @BeanParam PaginationBeanParam paginationBeanParam
			) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"showOnly="+showOnly,
                		paginationBeanParam.toString()
                		), ','));
        
        ApiResponse<ApiPagination<Channel>> response = new ApiResponse<>();

        ApiPagination<Channel> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getChannelMapper().countFiltered(showOnly));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Channel> channelList = coreDAO.getChannelMapper().getFiltered(showOnly, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(channelList);

        response.setData(pagination);

        return response;
        
	}
}
