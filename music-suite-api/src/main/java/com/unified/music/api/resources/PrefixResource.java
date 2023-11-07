package com.unified.music.api.resources;

import com.unified.music.api.beanparam.prefix.PrefixBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.prefix.PrefixInvalidException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.prefix.PrefixResponseBuilder;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.prefix.Prefix;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.CollectionMapper;
import com.unified.music.profile.dao.mapper.KeymapMapper;
import com.unified.music.profile.dao.mapper.PlaylistMapper;
import com.unified.music.profile.dao.mapper.PrefixMapper;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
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
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/prefix")
@Api(value = "Prefix Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class PrefixResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CollectionMapper collectionMapper;
    
    @Autowired 
    private ContentMapper contentMapper;

    @Autowired
    PlaylistMapper playlistMapper;

    @Autowired
    KeymapMapper keymapMapper;

    @Autowired
    PrefixMapper prefixMapper;

    @Autowired
    PrefixResponseBuilder prefixResponseBuilder;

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
    public ApiResponse<List<Prefix>> getByServiceAll(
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

        ApiResponse<List<Prefix>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<Prefix> prefixList = prefixMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(prefixList.stream().map((Prefix p) -> {

            try {
                return prefixResponseBuilder.build(p);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{prefixId}")
    public ApiResponse<Prefix> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId
                ), ',')
        );

        ApiResponse<Prefix> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Prefix selected = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(prefixResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate")
    public ApiResponse<Boolean> validateInsertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam PrefixBeanParam prefixBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        prefixBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(prefixBeanParam.getPrefix() == null || prefixBeanParam.getPrefix().isEmpty()){
            throw new PrefixInvalidException()
                    .set(ApiException.Metadata.VALUE, prefixBeanParam.getPrefix());
        }
        else {

            try {
                long prefixNumber = Long.parseLong(prefixBeanParam.getPrefix());
            }
            catch (Exception e){
                throw new PrefixInvalidException()
                        .set(ApiException.Metadata.VALUE, prefixBeanParam.getPrefix());
            }

        }

        if(prefixBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(prefixBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(prefixBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam PrefixBeanParam prefixBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        prefixBeanParam.toString()
                ), ',')
        );
        
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_PREFIX_PLAYBACK, "" + prefixBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_PREFIX_PLAYBACK.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_PREFIX_PLAYBACK);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, prefixBeanParam).getData());

        if(response.getData() == true){

            Prefix prefix = new Prefix();
            prefix.setProfileMsisdn(msisdn);
            prefix.setPrefix(prefixBeanParam.getPrefix());
            prefix.setEnabled(true);
            prefix.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            prefix.setGreetingEnabled(true);

            if(prefixBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(prefixBeanParam.getCollectionId());
                prefix.setCollection(collection);
            }

            if(prefixBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(prefixBeanParam.getPlaylistId());
                prefix.setPlaylist(playlist);
            }

            if(prefixBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(prefixBeanParam.getKeymapId());
                prefix.setKeymap(keymap);
            }
            
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, prefix.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();

        	audit.setActionItemId("" + msisdn + "/" + selectedContent.getId());
            audit.setActionItemName(prefix.getPrefix());            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("Msisdn", msisdn);
            request.params().getServiceParams().put("collectionId", selectedContent.getId());
            request.params().getServiceParams().put("prefix", prefix.getPrefix());
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);
        	
            logger.info("Inserting prefix: "+prefix.toString());

            int inserted = prefixMapper.insert(prefix);
            response.setData(inserted > 0);

        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{prefixId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId,
            @BeanParam PrefixBeanParam prefixBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId,
                        prefixBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Prefix prefix = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);

        if(prefix == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Prefix.class.getSimpleName())
                    .set(ApiException.Metadata.ID, prefixId);
        }

        if(prefix.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Prefix.class.getSimpleName())
                    .set(ApiException.Metadata.ID, prefixId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(prefixBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(prefixBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(prefixBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, prefixBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, prefixBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{prefixId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId,
            @BeanParam PrefixBeanParam prefixBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId,
                        prefixBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UPDATE_PREFIX_PLAYBACK, "" + prefixId);
        audit.setActionItemName(ActionCode.UPDATE_PREFIX_PLAYBACK.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.UPDATE_PREFIX_PLAYBACK);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, prefixId, prefixBeanParam).getData());

        if(response.getData() == true){

            Prefix prefix = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);
            
            if(prefixBeanParam.getPrefix() != null) {
            	prefix.setPrefix(prefixBeanParam.getPrefix());
            }

            if(prefixBeanParam.getGreetingEnabled() != null){
                prefix.setGreetingEnabled(prefixBeanParam.getGreetingEnabled());
            }

            if(prefixBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(prefixBeanParam.getCollectionId());
                prefix.setCollection(collection);
            }

            if(prefixBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(prefixBeanParam.getPlaylistId());
                prefix.setPlaylist(playlist);
            }

            if(prefixBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(prefixBeanParam.getKeymapId());
                prefix.setKeymap(keymap);
            }

			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, prefix.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + prefixId);
            audit.setActionItemName(prefix.getPrefix());            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + prefixId);
            request.params().getServiceParams().put("prefix", prefix.getPrefix());
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);
            
            logger.info("Updating prefix: "+prefix.toString());

            int updated = prefixMapper.update(prefix);
            response.setData((updated > 0));

        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{prefixId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ENABLE_PREFIX_PLAYBACK, "" + prefixId);
        audit.setActionItemName(ActionCode.ENABLE_PREFIX_PLAYBACK.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ENABLE_PREFIX_PLAYBACK);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Prefix selected = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);
            
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + prefixId);
            audit.setActionItemName("" + selected.getPrefix());            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + prefixId);
            request.params().getServiceParams().put("startDate", selected.getPrefix());
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Enabling prefix: "+selected.toString());

            int updated = prefixMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{prefixId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DISABLE_PREFIX_PLAYBACK, "" + prefixId);
        audit.setActionItemName(ActionCode.DISABLE_PREFIX_PLAYBACK.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DISABLE_PREFIX_PLAYBACK);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Prefix selected = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);
            
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + prefixId);
            audit.setActionItemName("" + selected.getPrefix());            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + prefixId);
            request.params().getServiceParams().put("startDate", selected.getPrefix());
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Disabling prefix: "+selected.toString());

            int updated = prefixMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{prefixId}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("prefixId") long prefixId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "prefixId="+prefixId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DELETE_PREFIX_PLAYBACK, "" + prefixId);
        audit.setActionItemName(ActionCode.DELETE_PREFIX_PLAYBACK.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DELETE_PREFIX_PLAYBACK);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Prefix selected = prefixMapper.getByProfileMsisdnAndId(msisdn, prefixId);

        if(selected != null && selected.getServiceId() == service.getId()){
        	
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + prefixId);
            audit.setActionItemName(selected.getPrefix());            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + prefixId);
            request.params().getServiceParams().put("prefix", selected.getPrefix());
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Deleting prefix with id: "+prefixId);

            int deleted = prefixMapper.deleteByProfileMsisdnAndId(msisdn, prefixId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Prefix.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, prefixId);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
