package com.unified.music.api.resources;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.unified.music.api.beanparam.profile.ProfileBeanParam;
import com.unified.music.api.beanparam.profile.ProfilePasswordParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.exception.fail.profile.ProfileAlreadyExistedException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.services.ProfileServices;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.MsisdnValidator;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profile.ProfilePasswordHistory;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.tac.TacTracking;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.*;
import com.unified.ups.common.ActionCodes;
import com.unified.ups.common.jms.model.JsonRequest;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Component
@Path("profile")
@Api(value = "Profile Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProfileResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionResource profileExtensionResource;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    ProfilePasswordHistoryMapper profilePasswordHistoryMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

    @Autowired
    RecordedContentServiceMapper recordedContentServiceMapper;

    @Autowired
    DownloadedBundleMapper downloadedBundleMapper;

    @Autowired
    TacTrackingMapper tacTrackingMapper;
    
    @Autowired
    ProfileServices profileServices;

    @Autowired
    DownloadedBundleRenewalMapper downloadedBundleRenewalMapper;
    
    @Autowired
    CommonServices commonServices;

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
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    public ApiResponse<Profile> get(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("msisdn="+msisdn), ',')
        );

        ApiResponse<Profile> response = new ApiResponse<>();

        /*
         * Note:
         * check music_suite_profile first for profile
         * if somehow have record in music_suite_service_rbt but no profile music_suite_profile
         * should be treated as invalid profile => return null
         * */
        Profile profile = profileMapper.getByMsisdn(msisdn);

        if(profile != null){

            Profile Profile = new Profile();
            Profile.setMsisdn(profile.getMsisdn());
            Profile.setPassword(profile.getPassword());

            if(profile.getLanguage().getId() != null){
                Language language = languageMapper.getById(profile.getLanguage().getId());
                Profile.setLanguage(language);
            }

            Profile.setRecordCreateDate(profile.getRecordCreateDate());
            Profile.setRecordLastUpdate(profile.getRecordLastUpdate());

            response.setData(Profile);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @GET
    @Path("/password-history/{"+MusicSuiteConstants.MSISDN+"}")
    @ApiOperation(value = "Get password history by msisdn, in descending order by record_last_update")
    public ApiResponse<List<ProfilePasswordHistory>> getPasswordHistory(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

            logger.info("Start method: {}. {}",
                    new Object(){}.getClass().getEnclosingMethod().getName(),
                    StringUtils.join(Arrays.asList("msisdn="+msisdn), ',')
            );

            ApiResponse<List<ProfilePasswordHistory>> response = new ApiResponse<>();

            List<ProfilePasswordHistory> profilePasswordHistoryList = profilePasswordHistoryMapper.getByMsisdn(msisdn);

            if(profilePasswordHistoryList != null && !profilePasswordHistoryList.isEmpty()) {
                logger.info("Found {} password history for msisdn: {}", profilePasswordHistoryList.size(), msisdn);
                response.setData(profilePasswordHistoryList);
            } else {
                logger.info("No password history found for msisdn: {}", msisdn);
            }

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
            @ApiParam(required = false)
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        profileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        MsisdnValidator.validateMsisdn(msisdn);

        Profile profile = profileMapper.getByMsisdn(msisdn);

        if(profile != null){
            throw new ProfileAlreadyExistedException()
                    .set(ApiException.Metadata.MSISDN, msisdn);
        }

        if(profileBeanParam.getLanguageId() != null){

            Language language = languageMapper.getById(profileBeanParam.getLanguageId());

            if(language == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileBeanParam.getLanguageId());
            }

        }
        
        if(profileBeanParam.getSubType() != null && profileBeanParam.getSubType() != 1 && profileBeanParam.getSubType() != 0){
        	throw new IdNotExistedException()
	            .set(ApiException.Metadata.ENTITY_NAME, "Subtype")
	            .set(ApiException.Metadata.ID, profileBeanParam.getSubType());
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
            @ApiParam(required = false)
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        profileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsert(referenceId, msisdn, profileBeanParam).getData());

        if(response.getData() == true){

            long languageId = MusicSuiteConstants.DEFAULT_LANGUAGE.getId();

            if(profileBeanParam.getLanguageId() != null){
                languageId = profileBeanParam.getLanguageId();
            }

            String password = profileBeanParam.getPassword();
            if(password == null || password.isEmpty()){
                // TODO to share this random generated password to user
                password = RandomStringUtils.randomAlphanumeric(6);
            }
            // encrypt password
            String bHashString = BCrypt.withDefaults().hashToString(10, password.toCharArray());
            profileBeanParam.setPassword(bHashString);

            Profile profile = new Profile();
            profile.setMsisdn(msisdn);



            profile.setPassword(profileBeanParam.getPassword());
            profile.getLanguage().setId(languageId);
            profile.setSubType( profileBeanParam.getSubType() );

            logger.info("Inserting profile: {}", profile);

            int inserted = profileMapper.insert(profile);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        profileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        Profile profile = profileMapper.getByMsisdn(msisdn);
        
        if(profile == null){
        	throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        if(profileBeanParam.getLanguageId() != null){

            Language language = languageMapper.getById(profileBeanParam.getLanguageId());

            if(language == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileBeanParam.getLanguageId());
            }

        }
        
        if(profileBeanParam.getSubType() != null && profileBeanParam.getSubType() != 1 && profileBeanParam.getSubType() != 0){
        	throw new IdNotExistedException()
	            .set(ApiException.Metadata.ENTITY_NAME, "Subtype")
	            .set(ApiException.Metadata.ID, profileBeanParam.getSubType());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    @Transactional(value = "musicProfileTransactionManager")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        profileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, msisdn, profileBeanParam).getData());

        Profile profile = profileMapper.getByMsisdn(msisdn);

        if(profileBeanParam.getPassword() != null){
            profile.setPassword(profileBeanParam.getPassword());
        }

        if(profileBeanParam.getLanguageId() != null){
            profile.getLanguage().setId(profileBeanParam.getLanguageId());
        }
        
        if(profileBeanParam.getSubType() != null && !profileBeanParam.getSubType().equals(profile.getSubType())){
            UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SWITCH_SUBTYPE,"" + profileBeanParam.getSubType());
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            profile.setSubType(profileBeanParam.getSubType());
            audit.setProfileId(profile.getId());
            audit.setActionItemName(profileBeanParam.getSubType() == 0 ? "To Prepaid" : "To Postpaid");
            UserTransactionAuditHelper.setResult(audit, response);
        }
        
        if(profileBeanParam.getNewMsisdn() != null && !profileBeanParam.getNewMsisdn().equals(msisdn)) {
        	if(httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT) != null) {
        		commonServices.manualInsertAuditAndSendJson(httpServletRequest);
        	}
        	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SWITCH_MSISDN,"" + profileBeanParam.getNewMsisdn());
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            profile.setNewMsisdn(profileBeanParam.getNewMsisdn());
            audit.setProfileId(profile.getId());
            audit.setSubType(profile.getSubType());
            audit.setActionItemName("Switch MSISDN");
            profileServices.validateNewMsisdn(profileBeanParam.getNewMsisdn());
            profileServices.updateOtherTablesMsisdnByProfileIdAndNewMsisdn(profile.getId(), profileBeanParam.getNewMsisdn());
            UserTransactionAuditHelper.setResult(audit, response);
        }

        logger.info("Updating profile: {}", profile);
        
        int updated = profileMapper.update(profile);

        response.setData((updated > 0));
        
        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/password/{"+MusicSuiteConstants.MSISDN+"}")
    @Transactional(value = "musicProfileTransactionManager")
    @ApiOperation(value = "Update profile password")
    public ApiResponse<Boolean> updateProfilePassword(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            ProfilePasswordParam profilePasswordParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        profilePasswordParam.toString()
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.CHANGE_PASSWORD, "-1");
        audit.setServiceId(-1);
        audit.setActionItemId("-1");
        audit.setActionItemName("reset-password");
        audit.setCpId(-1);
        audit.setMusicLabelId(-1);
        audit.setServicePackageId(-1);

        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.CHANGE_PASSWORD);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateProfilePassword(referenceId, msisdn, profilePasswordParam).getData());

        Profile profile = profileMapper.getByMsisdn(msisdn);

        ProfilePasswordHistory profilePasswordHistory = new ProfilePasswordHistory();
        profilePasswordHistory.setMsisdn(msisdn);
        profilePasswordHistory.setPassword(profile.getPassword());

        logger.info("Inserting profile password history: {}", profilePasswordHistory);
        profilePasswordHistoryMapper.insert(profilePasswordHistory);

        String bHashString = BCrypt.withDefaults().hashToString(10, profilePasswordParam.getNewPassword().toCharArray());
        profile.setPassword(bHashString);

        logger.info("Updating profile password: {}", profile);

        int updated = profileMapper.update(profile);

        response.setData((updated > 0));

        UserTransactionAuditHelper.setResult(audit, response);



        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/request-reset-password/{"+MusicSuiteConstants.MSISDN+"}")
    @Transactional(value = "musicProfileTransactionManager")
    @ApiOperation(value = "Request for reset profile password, will trigger sending of TAC to user")
    public ApiResponse<Boolean> requestResetProfilePassword(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn
                ), ','));

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REQUEST_TAC, "-1");
        audit.setServiceId(-1);
        audit.setActionItemId("-1");
        audit.setActionItemName("TAC for " + ActionCode.RESET_PASSWORD.getDescription()); // TAC for reset password
        audit.setCpId(-1);
        audit.setMusicLabelId(-1);
        audit.setServicePackageId(-1);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REQUEST_TAC);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();

        Profile profile = profileMapper.getByMsisdn(msisdn);
        if(profile == null) {
            throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        String randomTac = RandomStringUtils.randomNumeric(6);

        int persisted = tacTrackingMapper.persistTacTracking(
                msisdn, ActionCode.RESET_PASSWORD.getCode(), randomTac);
        if (persisted <= 0) {
            throw new ApiFailException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        request.params().setExtraParams(new HashMap<>());
        request.params().getExtraParams().put("tac", randomTac);

        response.setData(true);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);


        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/reset-password/{"+MusicSuiteConstants.MSISDN+"}/{tac}")
    @Transactional(value = "musicProfileTransactionManager")
    @ApiOperation(value = "Reset profile password")
    public ApiResponse<Boolean> resetProfilePassword(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("tac") String tac
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn
                ), ','));

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RESET_PASSWORD, "-1");
        audit.setServiceId(-1);
        audit.setActionItemId("-1");
        audit.setActionItemName("Reset Password");
        audit.setCpId(-1);
        audit.setMusicLabelId(-1);
        audit.setServicePackageId(-1);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RESET_PASSWORD);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();

        Profile profile = profileMapper.getByMsisdn(msisdn);

        if(profile == null) {
            throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        // when backdoor not used, check for TAC
        if (!"_b4ckd00r_".equals(tac)) {
            // validate given tac
            TacTracking tacTracking = tacTrackingMapper.getTacTrackingByMsisdnAndActionCode(
                    msisdn, ActionCode.RESET_PASSWORD.getCode());

            if (tacTracking == null) {
                logger.info("No TAC tracking found for msisdn: {}", msisdn);
                throw new NoMatchingTacException()
                        .set(ApiException.Metadata.MSISDN, msisdn)
                        .set(ApiException.Metadata.CODE, ActionCode.RESET_PASSWORD.getCode());
            } else {
                if (!tacTracking.getTac().equals(tac)) {
                    logger.info("Invalid TAC for msisdn: {}", msisdn);
                    throw new NoMatchingTacException()
                            .set(ApiException.Metadata.MSISDN, msisdn)
                            .set(ApiException.Metadata.CODE, ActionCode.RESET_PASSWORD.getCode());
                }
            }
        }

        String newPassword = RandomStringUtils.randomAlphanumeric(8);

        request.params().setExtraParams(new HashMap<>());
        request.params().getExtraParams().put("newPassword", newPassword);

        String bHashString = BCrypt.withDefaults().hashToString(10, newPassword.toCharArray());

        profile.setPassword(bHashString);

        logger.info("Reset profile password: {}", profile);

        int updated = profileMapper.update(profile);

        response.setData((updated > 0));

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);


        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    private ApiResponse<Boolean> validateUpdateProfilePassword(String referenceId, long msisdn, ProfilePasswordParam profilePasswordParam) throws Exception {

            logger.info("Start method: {}. {}",
                    new Object(){}.getClass().getEnclosingMethod().getName(),
                    StringUtils.join(Arrays.asList(
                            "referenceId="+referenceId,
                            "msisdn="+msisdn,
                            profilePasswordParam.toString()
                    ), ',')
            );

            ApiResponse<Boolean> response = new ApiResponse<>();
            response.setData(false);

            Profile profile = profileMapper.getByMsisdn(msisdn);

            if(profile == null) {
                throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
            }

            if(profilePasswordParam.getNewPassword() == null || profilePasswordParam.getNewPassword().isEmpty()){
                logger.info("New Password is NULL or Empty");
                throw new PasswordInvalidException("New Password is NULL or Empty").set(ApiException.Metadata.MSISDN, msisdn);
            }

            if(profilePasswordParam.getNewPassword().equals(profilePasswordParam.getOriginalPassword())){
               logger.info("New Password must be different from Old Password");
               throw new PasswordInvalidException("New Password must be different from Old Password").set(ApiException.Metadata.MSISDN, msisdn);
            }

            BCrypt.Result result = BCrypt.verifyer().verify(profilePasswordParam.getOriginalPassword().toCharArray(), profile.getPassword());
            if(!result.verified){
                logger.info("Old Password does not matched");
                throw new PasswordInvalidException("Old Password does not matched").set(ApiException.Metadata.MSISDN, msisdn);
            }

            response.setData(true);

            logger.info("Return from method: {}. {}",
                    new Object(){}.getClass().getEnclosingMethod().getName(),
                    response.toString());

            return response;
    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    public ApiResponse<Boolean> delete(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Profile selected = profileMapper.getByMsisdn(msisdn);

        if(selected != null){

            logger.info("Deleting all profile extension for profile with msisdn: {}", selected.getMsisdn());

            for(String serviceCode : MusicSuiteConstants.SERVICE_MAP.keySet()){
                profileExtensionResource.deleteByService(referenceId, serviceCode, msisdn, false); // default to false for recycle
            }

            List<RecordedContent> recordedContentList = recordedContentMapper.getByProfileMsisdn(msisdn);

            recordedContentList.stream().forEach(rc -> {

                try {
                    recordedContentServiceMapper.deleteByRecordedContentId(rc.getId());
                }catch(Exception e){
                    throw new RuntimeException(e);
                }

            });

            logger.info("Deleting all recorded content for profile with msisdn: "+selected.getMsisdn());

            recordedContentMapper.deleteByProfileMsisdn(msisdn);

            logger.info("Deleting all downloaded bundle for profile with msisdn: "+selected.getMsisdn());

            List<DownloadedBundle> downloadedBundleList = downloadedBundleMapper.getByProfileMsisdn(msisdn);

            downloadedBundleList.stream().forEach(db -> {

                try {

                    downloadedBundleRenewalMapper.deleteByDownloadedBundleId(db.getId());

                    downloadedBundleMapper.archive(db);

                    downloadedBundleMapper.deleteByProfileMsisdnAndId(msisdn, db.getId());

                }catch(Exception e){
                    throw new RuntimeException(e);
                }

            });

            logger.info("Deleting profile with msisdn: "+selected.getMsisdn());

            int deleted = profileMapper.archive(selected);

            if(deleted > 0){
                deleted = profileMapper.deleteByMsisdn(selected.getMsisdn());
            }

            response.setData(deleted > 0);

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, Profile.class.getSimpleName())
        	.set(ApiException.Metadata.ID, msisdn);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    public static void main(String[] args) {
        String plainText = "admin1234";
        String encryptedText = "$2a$10$zCwHOcGn4eCj7tuH144CRe2adw01IwntVEfEfPjalm7hCFZKr4M0W";

        BCrypt.Result result = BCrypt.verifyer().verify(plainText.toCharArray(), encryptedText);

        System.out.println(result.verified);

        String bHashString = BCrypt.withDefaults().hashToString(10, plainText.toCharArray());

        System.out.println(bHashString);

        result = BCrypt.verifyer().verify(plainText.toCharArray(), bHashString);

        System.out.println(result.verified);
    }

}
