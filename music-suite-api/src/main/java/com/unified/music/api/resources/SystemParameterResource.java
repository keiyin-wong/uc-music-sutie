package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.systemparameter.SystemParameterBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.systemparameter.SystemParameterNotExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.core.dao.mapper.SystemParameterMapper;
import com.unified.music.entities.systemparameter.SystemParameter;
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
@Path("system-parameter")
@Api(value = "System Parameter Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class SystemParameterResource {

    @Autowired
    SystemParameterMapper systemParameterMapper;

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
    public ApiResponse<ApiPagination<SystemParameter>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<SystemParameter>> response = new ApiResponse<>();

        ApiPagination<SystemParameter> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(systemParameterMapper.countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<SystemParameter> systemParameterList = systemParameterMapper.getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(systemParameterList);

        response.setData(pagination);
        return response;
    }
    
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<SystemParameter>> getFiltered(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @QueryParam("keyword") String keyword,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"keyword="+keyword,
                		paginationBeanParam.toString()
        		), ',')
        );

        ApiResponse<ApiPagination<SystemParameter>> response = new ApiResponse<>();

        ApiPagination<SystemParameter> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(systemParameterMapper.countFiltered(keyword));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<SystemParameter> systemParameterList = systemParameterMapper.getFiltered(keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(systemParameterList);

        response.setData(pagination);
        return response;
    }

    @GET
    @Path("/{name}")
    public ApiResponse<SystemParameter> getByName(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("name") String name
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("name="+name), ',')
                );
        ApiResponse<SystemParameter> response = new ApiResponse<>();
        SystemParameter selected = systemParameterMapper.getByName(name);
        response.setData(selected);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{name}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("name") String name,
            @BeanParam SystemParameterBeanParam systemParameterBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name,
                        systemParameterBeanParam.toString()
                ), ','));

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        SystemParameter selected = systemParameterMapper.getByName(name);

        if(selected == null){
            throw new SystemParameterNotExistedException()
                    .set(ApiException.Metadata.NAME, name);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{name}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("name") String name,
            @BeanParam SystemParameterBeanParam systemParameterBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name,
                        systemParameterBeanParam.toString()
                ), ','));

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, name, systemParameterBeanParam).getData());

        if(response.getData() == true){

            SystemParameter selected = systemParameterMapper.getByName(name);

            if(systemParameterBeanParam.getValue() != null){
                selected.setValue(systemParameterBeanParam.getValue());
            }

            logger.info("Updating system parameter to: "+selected.toString());

            int updated = systemParameterMapper.update(selected);
            response.setData((updated > 0));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
}
