package com.unified.music.api.resources;

import com.unified.music.api.beanparam.playlist.PlaylistBeanParam;
import com.unified.music.api.beanparam.playlist.PlaylistItemBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.playlist.PlaylistItem;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/playlist")
@Api(value = "Playlist Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class PlaylistResource {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    PlaylistMapper playlistMapper;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    PlaylistItemMapper playlistItemMapper;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    ScheduleMapper scheduleMapper;

    @Autowired
    CallerGroupMapper callerGroupMapper;

    @Autowired
    CallerListMapper callerListMapper;

    @Autowired
    PrefixMapper prefixMapper;

    @Autowired
    ProfileExtensionMapper profileExtensionMapper;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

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
    public ApiResponse<List<Playlist>> getByServiceAll(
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

        ApiResponse<List<Playlist>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<Playlist> playlistList = playlistMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(playlistList.stream().map((Playlist p) -> {

            try {
                return playlistResponseBuilder.build(p);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{playlistId}")
    public ApiResponse<Playlist> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId
                ), ',')
        );

        ApiResponse<Playlist> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(playlistResponseBuilder.build(selected));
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
            @BeanParam PlaylistBeanParam playlistBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        playlistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(playlistBeanParam.getName() == null || playlistBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, playlistBeanParam.getName());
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
            @BeanParam PlaylistBeanParam playlistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        playlistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, playlistBeanParam).getData());

        if(response.getData() == true){

            Playlist playlist = new Playlist();
            playlist.setProfileMsisdn(msisdn);
            playlist.setName(playlistBeanParam.getName());
            playlist.setEnabled(true);
            playlist.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

            if(playlistBeanParam.getCurrentPosition() != null){
                playlist.setCurrentPosition(playlistBeanParam.getCurrentPosition());
            }

            if(playlistBeanParam.getShuffle() != null){
                playlist.setShuffle(playlistBeanParam.getShuffle());
            }

            logger.info("Inserting playlist: "+playlist.toString());

            int inserted = playlistMapper.insert(playlist);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{playlistId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId,
            @BeanParam PlaylistBeanParam playlistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId,
                        playlistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(playlist == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playlistId);
        }

        if(playlist.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playlistId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{playlistId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId,
            @BeanParam PlaylistBeanParam playlistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId,
                        playlistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, playlistId, playlistBeanParam).getData());

        if(response.getData() == true){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

            if(playlistBeanParam.getName() != null){
                playlist.setName(playlistBeanParam.getName());
            }

            if(playlistBeanParam.getCurrentPosition() != null){
                playlist.setCurrentPosition(playlistBeanParam.getCurrentPosition());
            }

            if(playlistBeanParam.getShuffle() != null){
                playlist.setShuffle(playlistBeanParam.getShuffle());
            }

            logger.info("Updating playlist: "+playlist.toString());

            int updated = playlistMapper.update(playlist);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{playlistId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);

            logger.info("Enabling playlist: "+selected.toString());

            int updated = playlistMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{playlistId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);

            logger.info("Disabling playlist: "+selected.toString());

            int updated = playlistMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{playlistId}/item/validate")
    public ApiResponse<Boolean> validateInsertItemByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId,
            @BeanParam PlaylistItemBeanParam playlistItemBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId,
                        playlistItemBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(playlist == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playlistId);
        }

        if(playlist.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playlistId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(playlistItemBeanParam.getCollectionId() == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playlistItemBeanParam.getCollectionId());
        }
        else {

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, playlistItemBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, playlistItemBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, playlistItemBeanParam.getCollectionId())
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
    @Path("/{playlistId}/item")
    public ApiResponse<Boolean> insertItemByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId,
            @BeanParam PlaylistItemBeanParam playlistItemBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId,
                        playlistItemBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertItemByService(referenceId, serviceCode, msisdn, playlistId, playlistItemBeanParam).getData());

        if(response.getData() == true){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

            PlaylistItem playlistItem = new PlaylistItem();

            Collection collection = new Collection();
            collection.setId(playlistItemBeanParam.getCollectionId());

            playlistItem.setCollection(collection);

            playlist.setPlaylistItemList(new ArrayList<>(Arrays.asList(playlistItem)));

            logger.info("Inserting item: "+playlistItem.toString()+", for playlist: "+playlist.toString());

            int inserted = playlistItemMapper.insertByPlaylist(playlist);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{playlistId}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            logger.info("Deleting all item of playlist with id: "+selected.getId());

            playlistItemMapper.deleteByPlaylistId(selected.getId());

            recursiveScheduleMapper.unassignPlaylist(selected);
            scheduleMapper.unassignPlaylist(selected);

            callerGroupMapper.unassignPlaylist(selected);
            callerListMapper.unassignPlaylist(selected);
            prefixMapper.unassignPlaylist(selected);

            profileExtensionMapper.unassignDefaultPlaylist(selected);

            logger.info("Deleting playlist with id: "+selected.getId());

            int deleted = playlistMapper.deleteByProfileMsisdnAndId(msisdn, playlistId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, playlistId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{playlistId}/item/{itemId}")
    public ApiResponse<Boolean> deleteItemByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("playlistId") long playlistId,
            @ApiParam(required = true)
            @PathParam("itemId") long itemId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "playlistId="+playlistId,
                        "itemId="+itemId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, playlistId);

        if(playlist != null){

            List<PlaylistItem> matched = playlist.getPlaylistItemList().stream()
                    .filter(pi -> pi.getId() == itemId).collect(Collectors.toList());

            if(matched != null && !matched.isEmpty()){

                logger.info("Deleting item with id: "+itemId+", of playlist with id: "+playlist.getId());

                int deleted = playlistItemMapper.deleteById(itemId);

                response.setData(deleted > 0);

            }
            else {
        		throw new MsisdnDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, PlaylistItem.class.getSimpleName())
                .set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.RELATED_ID, itemId);
            }

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, playlistId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

}
