package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.price.PriceBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdDeleteException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.ValueInvalidException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.price.Price;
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
@Path("price")
@Api(value = "Price Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class PriceResource {

    @Autowired
    PriceMapper priceMapper;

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
    public ApiResponse<ApiPagination<Price>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Price>> response = new ApiResponse<>();

        ApiPagination<Price> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(priceMapper.countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Price> priceList = priceMapper.getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(priceList);

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Price> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Price> response = new ApiResponse<>();

        Price selected = priceMapper.getById(id);

        response.setData(selected);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate")
    public ApiResponse<Boolean> validateInsert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PriceBeanParam priceBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        priceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(priceBeanParam.getName() == null || priceBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, priceBeanParam.getName());
        }

        if(priceBeanParam.getValue() == null || priceBeanParam.getValue() < 0){
            throw new ValueInvalidException()
                    .set(ApiException.Metadata.VALUE, priceBeanParam.getValue());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PriceBeanParam priceBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        priceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsert(referenceId, priceBeanParam).getData());

        if(response.getData() == true){

            Price price = new Price();
            price.setId(priceMapper.getNextId());
            price.setName(priceBeanParam.getName());
            price.setDescription(priceBeanParam.getDescription());
            price.setValue(priceBeanParam.getValue());
            price.setExternalId(priceBeanParam.getExternalId());

            logger.info("Inserting price: "+price.toString());

            int inserted = priceMapper.insert(price);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam PriceBeanParam priceBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        priceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Price selected = priceMapper.getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        if(priceBeanParam.getValue() != null && priceBeanParam.getValue() < 0){
            throw new ValueInvalidException()
                    .set(ApiException.Metadata.VALUE, priceBeanParam.getValue());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id,
            @BeanParam PriceBeanParam priceBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        priceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, id, priceBeanParam).getData());

        if(response.getData() == true){

            Price selected = priceMapper.getById(id);

            if(priceBeanParam.getName() != null){
                selected.setName(priceBeanParam.getName());
            }

            selected.setDescription(priceBeanParam.getDescription());

            if(priceBeanParam.getValue() != null){
                selected.setValue(priceBeanParam.getValue());
            }

            selected.setExternalId(priceBeanParam.getExternalId());

            logger.info("Updating price: "+selected.toString());

            int updated = priceMapper.update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/enable")
    public ApiResponse<Boolean> enable(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Price selected = priceMapper.getById(id);

        if(selected != null){

            selected.setEnabled(true);

            logger.info("Enabling price: "+selected.toString());

            int updated = priceMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/disable")
    public ApiResponse<Boolean> disable(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Price selected = priceMapper.getById(id);

        if(selected != null){

            selected.setEnabled(false);

            logger.info("Disabling price: "+selected.toString());

            int updated = priceMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    //TODO: revise this when integrate price with bundle and content service, and downloaded bundle and downloaded content
    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> deleteById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Price selected = priceMapper.getById(id);

        if(selected != null){

            logger.info("Deleting price with id: "+selected.getId());

            int deleted = priceMapper.deleteById(selected.getId());

            response.setData(deleted > 0);

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
        	.set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
