package com.unified.music.api.resources;

import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.apache.commons.lang3.StringUtils;
import org.jboss.logging.MDC;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.curatedlist.CuratedListOfBundlesBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.ReorderIncompleteException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.curatedlistofbundles.CuratedListOfBundlesResponseBuilder;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleList;
import com.unified.music.entities.curatedlist.CuratedListOfBundles;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.springframework.http.MediaType;
import java.util.List;
import java.util.Arrays;

@Component
@Transactional(value="musicCoreTransactionManager")
@Path("curated-list-bundle")
@Api(value="Curated List Bundle Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CuratedListOfBundlesResource {
	
	@Autowired
	private CuratedListOfBundlesResponseBuilder curatedListOfBundlesResponseBuilder;
	
	@Autowired
	CoreDAO coreDAO;
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	// Validation methods
    private CuratedListOfBundles validateCuratedListId(Long id) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );
        CuratedListOfBundles selected = coreDAO.getCuratedListOfBundlesMapper().getById(id);
        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, CuratedListOfBundles.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);
        return selected;
    }
    
    private Bundle validateBundleId(Long id) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );
        Bundle selected = coreDAO.getBundleMapper().getById(id);
        if (selected == null) {
            throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);
        return selected;
    }
    
    private ApiResponse<Boolean> validateReorder(String referenceId, String ids) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "ids="+ids
                ), ',')
        );
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        String[] idsList = ids.split(",");
        for (int i = 0 ; i < idsList.length ; i++) {
        	try {
        		this.validateBundleId(Long.parseLong(idsList[i]));	
        	} catch (Exception e) {
        		response.setData(false);
        	}
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
    }

    // GET
	@GET
	@Path("/filter")
	public ApiResponse<ApiPagination<CuratedListOfBundles>> getFiltered(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @QueryParam("show") Boolean show,
            @QueryParam("keyword") @DefaultValue(value="") String keyword,
            @BeanParam PaginationBeanParam paginationBeanParam
			) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"show="+show,
                		"keyword="+keyword,
                		paginationBeanParam.toString()
                		), ','));
        
        ApiResponse<ApiPagination<CuratedListOfBundles>> response = new ApiResponse<>();
        
        ApiPagination<CuratedListOfBundles> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getCuratedListOfBundlesMapper().countFiltered(show, keyword));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<CuratedListOfBundles> curatedListOfBundles = coreDAO.getCuratedListOfBundlesMapper().getFiltered(show, keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(curatedListOfBundles);
        
        response.setData(pagination);

        return response;
	}
	
    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<CuratedListOfBundles> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) Long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<CuratedListOfBundles> response = new ApiResponse<>();

        CuratedListOfBundles curatedListOfBundles = coreDAO.getCuratedListOfBundlesMapper().getById(id);
        response.setData(curatedListOfBundles);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
	// PUT
	@PUT
	@Path("/off-shelf")
	public ApiResponse<Boolean> toggleOnOffShelf(
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required=true)
			@QueryParam("id") Long id,
			@ApiParam(required=true)
			@QueryParam("show") Boolean show
			) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"id="+id,
                		"show="+show
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        CuratedListOfBundles curatedListOfBundles = this.validateCuratedListId(id);
        curatedListOfBundles.setShow(show);
        curatedListOfBundles.setLastModifiedBy((String)MDC.get("_username"));
        
        int updated = coreDAO.getCuratedListOfBundlesMapper().toggleOnOffShelf(curatedListOfBundles);
        response.setData(updated > 0);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
	}
	
    // POST
	@POST
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public ApiResponse<Long> insert(
			@ApiParam(required=true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@BeanParam CuratedListOfBundlesBeanParam curatedListOfBundlesBeanParam
			) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		curatedListOfBundlesBeanParam.toString()
                ), ',')
        );
        
        ApiResponse<Long> response = new ApiResponse<>();
        // TODO No "validateInsert" method, unless needs to be added when Curated Bundle List must be unique
        boolean isSuccess = true;
        if (isSuccess) {
        	CuratedListOfBundles curatedListOfBundles = new CuratedListOfBundles();
        	curatedListOfBundles.setName(curatedListOfBundlesBeanParam.getName());
        	if (curatedListOfBundlesBeanParam.getDescription() == null || curatedListOfBundlesBeanParam.getDescription().isEmpty()) {
            	curatedListOfBundles.setDescription("");
        	} else {
            	curatedListOfBundles.setDescription(curatedListOfBundlesBeanParam.getDescription());
        	}

        	curatedListOfBundles.setShow(curatedListOfBundlesBeanParam.getShow());
        	curatedListOfBundles.setApprovalStatusValue(1);
        	curatedListOfBundles.setVersion(0);
        	
        	curatedListOfBundles.setCreatedBy((String)MDC.get("_username"));
        	curatedListOfBundles.setApprovedBy((String)MDC.get("_username"));
        	curatedListOfBundles.setLastModifiedBy((String)MDC.get("_username"));
        	
        	logger.info("Inserting curated list of bundles: " + curatedListOfBundles.toString());
        	
        	Long inserted = (long) coreDAO.getCuratedListOfBundlesMapper().insert(curatedListOfBundles);
        	
        	if(inserted <= 0){
        		// TODO Find a proper exception to throw here
                throw new DataRelatedNotModifiedException();
            }
        	
        	response.setData(curatedListOfBundles.getId());
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON_VALUE)
	@Path("/reorder-bundles")
	public ApiResponse<Boolean> reorderBundles(
			@ApiParam(required=true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required=true)
			@QueryParam("curatedListofBundlesId") Long curatedListOfBundlesId,
			@ApiParam(required=true)
			@QueryParam("listOfBundleIds") String listOfBundleIds
			) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "curatedListOfBundlesId="+curatedListOfBundlesId,
                        "listOfBundleIds="+listOfBundleIds
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        if (listOfBundleIds == null || listOfBundleIds.isEmpty() ) {
        	int deleted = coreDAO.getBundleListMapper().deleteByCuratedBundleListId(curatedListOfBundlesId);
        	int updated = coreDAO.getCuratedListOfBundlesMapper().updateLastModified((String)MDC.get("_username"));
        	response.setData(deleted > 0 && updated > 0);
        } else {
        	response.setData(this.validateReorder(referenceId, listOfBundleIds).getData());
        	String[] bundleIdsList = listOfBundleIds.split(",");
        	if (response.getData() == true) {
        		coreDAO.getBundleListMapper().deleteByCuratedBundleListId(curatedListOfBundlesId);
        		for (int i = 0 ; i < bundleIdsList.length ; i++) {
        			BundleList bundleList = new BundleList();
        			bundleList.setCuratedListId(curatedListOfBundlesId);
        			bundleList.setBundleId(Long.parseLong(bundleIdsList[i]));
        			bundleList.setDisplayPosition(i+1L);
        			
        			int insert = coreDAO.getBundleListMapper().insert(bundleList);
        			if (insert <= 0) {
                        throw new ReorderIncompleteException()
                        .set(ApiException.Metadata.ENTITY_NAME, BundleList.class.getSimpleName());
        			}
        		}
        		coreDAO.getCuratedListOfBundlesMapper().updateLastModified((String)MDC.get("_username"));
        	}
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        return response;
	}
}
