package com.unified.music.api.resources;

import com.unified.music.api.beanparam.collection.CollectionBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.collection.FlatCollection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/collection")
@Api(value = "Collection Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CollectionResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;
    
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO;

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
    @ApiOperation("List all song of in subscriber's collections for given service")
    public ApiResponse<List<Collection>> getByServiceAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<Collection>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<Collection> collectionList = profileDAO.getCollectionMapper().getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(collectionList.stream().map((Collection c) -> {

            try {
                return collectionResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }
    
    @GET
    @Path("/flat-all")
    @ApiOperation("List all song of in subscriber's collections for given service (flat and simplified result)")
    public ApiResponse<List<FlatCollection>> getFlatCollectionByServiceAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<FlatCollection>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<FlatCollection> collectionList = 
        		profileDAO.getCollectionMapper().getFlattenCollectionByServiceIdAndProfileMsisdn(service.getId(), msisdn );

        response.setData(collectionList);

        return response;

    }
    
    @GET
    @Path("/legacy")
    @ApiOperation("Retrieve songs in subscriber's collections, when the given criterias (AND) is legacy, excluding bundle")
    public ApiResponse<List<Collection>> isLegacy(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true, defaultValue="true")
            @QueryParam("legacyOnly") @DefaultValue("true") Boolean legacyOnly
            ) throws Exception {
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "legacyOnly="+legacyOnly
                ), ',')
         );
    	ApiResponse<List<Collection>> response = this.getByServiceAll(referenceId, serviceCode, msisdn);
    	List<Collection> collectionList = null;
    	if(!response.getData().isEmpty()) {

			collectionList = response.getData().stream()
    				.filter(c -> legacyOnly == true ? c.getDownloadedContent().getDownloadPrice().getId() != 1 :
    					c.getDownloadedContent().getDownloadPrice().getId() == 1)
    				// TODO For CELCOM ONLY
    				.filter(c -> c.getDownloadedContent().getBundle().getId() == null)
    				.collect(Collectors.toList());
    		
    		response.setData(collectionList.stream().map((Collection c) -> {
    			
   	         try {
   	             return collectionResponseBuilder.build(c);
   	         }
   	         catch (Exception e){
   	             throw new RuntimeException(e);
   	         }
   	
   	     }).collect(Collectors.toList()));
    	}
    	
	    logger.info("Return from method: {}. {}",
	             new Object(){}.getClass().getEnclosingMethod().getName(),
	             response.toString());
	    
    	return response;
    }
    
    @GET
    @Path("/search")
    @ApiOperation("List all song of in subscriber's collections for given service with given criterias (AND). Either one of servicePackageId, and bundleOnly must be given")
    public ApiResponse<List<Collection>> getByServiceWithFilter(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @QueryParam("servicePackageId") Integer servicePackageId,
            @ApiParam(required = false, defaultValue="false")
            @QueryParam("bundleOnly") @DefaultValue("false") Boolean bundleOnly,
            @ApiParam(required = false)
            @QueryParam("bundleId") Long bundleId
            ) throws Exception {
    	
    	 logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "servicePackageId="+servicePackageId,
                        "bundleOnly="+bundleOnly,
                        "bundleId="+bundleId
                ), ',')
         );
    	
		 ApiResponse<List<Collection>> response = new ApiResponse<>();
	
	     Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
	
	     List<Collection> collectionList = 
	    		 profileDAO.getCollectionMapper().getBundleOrNonBundleByProfileMsisdnServiceIdAndServicePackageId(
	    				 msisdn, service.getId(), servicePackageId, bundleOnly, bundleId);
	
	     response.setData(collectionList.stream().map((Collection c) -> {
	
	         try {
	             return collectionResponseBuilder.build(c);
	         }
	         catch (Exception e){
	             throw new RuntimeException(e);
	         }
	
	     }).collect(Collectors.toList()));
	
	     logger.info("Return from method: {}. {}",
	             new Object(){}.getClass().getEnclosingMethod().getName(),
	             response.toString());
	
	     return response;
    }

    @GET
    @Path("/{collectionId}")
    public ApiResponse<Collection> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("collectionId") long collectionId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "collectionId="+collectionId
                ), ',')
        );

        ApiResponse<Collection> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, collectionId);

        if(collection != null && collection.getServiceId() == service.getId()){
            response.setData(collectionResponseBuilder.build(collection));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{collectionId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("collectionId") long collectionId,
            @BeanParam CollectionBeanParam collectionBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "collectionId="+collectionId,
                        collectionBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, collectionId);

        if(collection == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                    .set(ApiException.Metadata.ID, collectionId);
        }

        if(collection.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                    .set(ApiException.Metadata.ID, collectionId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{collectionId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("collectionId") long collectionId,
            @BeanParam CollectionBeanParam collectionBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "collectionId="+collectionId,
                        collectionBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, collectionId, collectionBeanParam).getData());

        if(response.getData() == true){

            Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, collectionId);

            if(collectionBeanParam.getCopyAllowed() != null){
                collection.setCopyAllowed(collectionBeanParam.getCopyAllowed());
            }

            logger.info("Updating collection: "+collection.toString());

            int updated = profileDAO.getCollectionMapper().update(collection);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{collectionId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("collectionId") long collectionId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "collectionId="+collectionId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Collection selected = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, collectionId);
        
        if(selected == null) {
        	throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
            .set(ApiException.Metadata.ID, collectionId);
        }

        if(selected != null && selected.getServiceId() == service.getId() && !selected.isEnabled()){
        	
        	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.COLLECTION_ENABLE,"" + collectionId);
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.COLLECTION_ENABLE);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

            selected.setEnabled(true);

            logger.info("Enabling collection: "+selected.toString());

            int updated = profileDAO.getCollectionMapper().enableOrDisable(selected);

            response.setData(updated > 0);
            
            if(selected.getDownloadedContent() != null && selected.getDownloadedContent().getContent() != null){
            	long contentId = selected.getDownloadedContent().getContentId();
            	Content content = coreDAO.getContentMapper().getById(contentId);
                
                String contentName = "invalid content";
                if(content != null){
                	contentName = content.getName();
                	
                	audit.setRemark2( content.getArtistList() == null ? null: content.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));                    
                }
                
                audit.setActionItemId("" + contentId);
                audit.setActionItemName(contentName);
                
            }

            UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{collectionId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("collectionId") long collectionId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "collectionId="+collectionId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Collection selected = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, collectionId);

        if(selected == null) {
        	throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
            .set(ApiException.Metadata.ID, collectionId);
        }

        if(selected != null && selected.getServiceId() == service.getId() && selected.isEnabled()){

        	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.COLLECTION_DISABLE,"" + collectionId);
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.COLLECTION_DISABLE);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

            selected.setEnabled(false);

            logger.info("Disabling collection: {}", selected);

            int updated = profileDAO.getCollectionMapper().enableOrDisable(selected);

            response.setData(updated > 0);
            
            if(selected.getDownloadedContent() != null && selected.getDownloadedContent().getContent() != null){
            	long contentId = selected.getDownloadedContent().getContentId();
                Content content = coreDAO.getContentMapper().getById(contentId);
                
                String contentName = "invalid content";
                if(content != null){
                	contentName = content.getName();
                	
                	if(content.getArtistList() != null && !content.getArtistList().isEmpty()){
                    	audit.setRemark2(content.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
                	}
                }
                
                audit.setActionItemId("" + contentId);
                audit.setActionItemName(contentName);
                
            }

            UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }



}
