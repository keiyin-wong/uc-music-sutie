package com.unified.music.api.resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.ws.rs.BeanParam;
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
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.core.dao.mapper.ContentServiceMapper;
import com.unified.music.core.dao.mapper.ServiceMapper;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("services")
@Api(value = "Service", produces = MediaType.APPLICATION_JSON_VALUE)
public class ServiceResource {
	
	 @Autowired
	 private ServiceMapper serviceMapper;	 
	 
	 @Autowired
	 private ContentServiceMapper contentServiceMapper;	 
	
	 private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	 @GET
	    @Path("/all")
	    public ApiResponse<ApiPagination<Service>> getAll(
	            @ApiParam(required = true)
	            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
	            @BeanParam PaginationBeanParam paginationBeanParam
	            ) throws Exception {

	        logger.info("Start method: {}. {}",
	                new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

	        ApiResponse<ApiPagination<Service>> response = new ApiResponse<>();

	        ApiPagination<Service> pagination = new ApiPagination<>();
	        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
	        pagination.setTotalRecords(serviceMapper.countAll());
	        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
	        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

	        List<Service> serviceList = serviceMapper.getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
	        logger.info("Display all the service: {}", serviceList);
	        pagination.setList(serviceList);
	        logger.info("Display all the service in pagination: {}", pagination);

	        response.setData(pagination);

	        return response;

	    }
	 
		@GET
	    @Path("/{contentId}")
	    public ApiResponse<List<Service>> getByContentId(
	            @ApiParam(required = true)
	            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
	            @ApiParam(required = false, value = "filter by contentId")
	            @PathParam("contentId") Long contentId
	            ) throws Exception {
	
	        logger.info("Start method: {}. {}",
	                new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(
	                		"contentId="+contentId,
	                		',')));
	
	        ApiResponse<List<Service>> response = new ApiResponse<>();
	
	        
	        List<Service> serviceList = new ArrayList<>();
	        List<ContentService> contentServiceList = contentServiceMapper.getByContentId(contentId);
	        for(ContentService contentService : contentServiceList) {
	        	serviceList.add(contentService.getService());
	        }
	        logger.info("Display all the service: {}", serviceList);
	
	        response.setData(serviceList);
	
	        return response;
	
	    }


}
