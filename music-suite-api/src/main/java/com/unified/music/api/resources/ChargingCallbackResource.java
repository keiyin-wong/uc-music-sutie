package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Triple;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedErrorException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackBillIdInvalidException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackErrorCodeInvalidException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackTransactionIdInvalidException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.core.dao.mapper.BundleMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ChargingQueueMapper;
import com.unified.music.profile.dao.mapper.DownloadedBundleMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentRenewalMapper;
import com.unified.music.profile.dao.mapper.ProfileDAO;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("profile/{"+MusicSuiteConstants.MSISDN+"}/charging/callback")
@Api(value = "Charging Callback Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChargingCallbackResource {
	
	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;

    @Autowired
    ChargingQueueMapper chargingQueueMapper;

    @Autowired
    DownloadedBundleMapper downloadedBundleMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;
    
    @Autowired
    DownloadedContentRenewalMapper downloadedContentRenewalMapper;

    @Autowired
    DownloadedBundleResource downloadedBundleResource;

    @Autowired
    DownloadedContentResource downloadedContentResource;
    
    @Autowired
    GreetingResource greetingResource;
    
    @Autowired
    private ContentMapper contentMapper;
    
    @Autowired
    private BundleMapper bundleMapper;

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

    private Triple<Boolean, DownloadedContent, DownloadedBundle> validate(
            String referenceId, long msisdn, String transactionId, String billId, 
            ErrorCodeBeanParam errorCodeBeanParam, ChargingQueue chargingQueue
            ) throws Exception {

    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "transactionId="+chargingQueue,
                        "billId="+billId,
                        errorCodeBeanParam.toString()
                ), ',')
        );

    	boolean response = true;
        DownloadedBundle downloadedBundle = null;
        DownloadedContent downloadedContent = null;

        if(errorCodeBeanParam.getErrorCode() == null){
            throw new ChargingCallbackErrorCodeInvalidException()
                    .set(ApiException.Metadata.VALUE, errorCodeBeanParam.getErrorCode());
        }

        if(transactionId == null){
            throw new ChargingCallbackTransactionIdInvalidException()
                    .set(ApiException.Metadata.VALUE, transactionId);
        }
        else {

            if(chargingQueue == null){
                throw new ChargingCallbackTransactionIdInvalidException()
                        .set(ApiException.Metadata.VALUE, transactionId);
            }
            else {

                if(chargingQueue.getDownloadedBundleId() != null){

                	downloadedBundle = downloadedBundleMapper.getByTransactionId(chargingQueue.getTransactionId());
                	if(downloadedBundle == null){
                		downloadedBundle = downloadedBundleMapper.getByProfileMsisdnAndId(msisdn, chargingQueue.getDownloadedBundleId());
                	}
                	
                    if(chargingQueue.getRenewalId() == null){

                        if(!downloadedBundle.getTransactionId().equals(chargingQueue.getTransactionId())){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }

                    }
                    else {

                        List<Renewal> renewalList = downloadedBundle.getRenewalList().stream()
                                .filter(r -> r.getTransactionId().equals(transactionId)).collect(Collectors.toList());

                        if(renewalList == null || renewalList.isEmpty()){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }

                    }


                }
                else if(chargingQueue.getDownloadedContentId() != null){

                	downloadedContent = downloadedContentMapper.getByTransactionId(chargingQueue.getTransactionId());
                	if(downloadedContent == null){
                		downloadedContent = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, chargingQueue.getDownloadedContentId());
                	}
                	
                    if(chargingQueue.getRenewalId() == null){
                        if(!downloadedContent.getTransactionId().equals(chargingQueue.getTransactionId())){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }
                    }
                    else {
                        if(downloadedContentRenewalMapper.getCountByDownloadedContentIdAndTransactionId(downloadedContent.getId(), transactionId) == 0){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }
                    }

                }
                else if(chargingQueue.getGreetingId() != null) {
                	Greeting greeting = profileDAO.getGreetingMapper().getByTransactionId(chargingQueue.getTransactionId());
                	if(greeting == null){
                		greeting = profileDAO.getGreetingMapper().getById(chargingQueue.getGreetingId());
                	}
                	
                	
                    if(chargingQueue.getRenewalId() == null){

                        if(!greeting.getTransactionId().equals(chargingQueue.getTransactionId())){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }

                    }
                    else {

                        List<Renewal> renewalList = greeting.getRenewalList().stream()
                                .filter(r -> r.getTransactionId().equals(transactionId)).collect(Collectors.toList());

                        if(renewalList == null || renewalList.isEmpty()){
                            throw new ChargingCallbackTransactionIdInvalidException()
                                    .set(ApiException.Metadata.VALUE, transactionId);
                        }

                    }
                }
                else {
                    throw new DataRelatedErrorException()
                            .set(ApiException.Metadata.ENTITY_NAME, ChargingQueue.class.getSimpleName())
                            .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                    DownloadedBundle.class.getSimpleName(),
                                    DownloadedContent.class.getSimpleName()
                            ));
                }

            }

            if(billId == null){
                throw new ChargingCallbackBillIdInvalidException()
                        .set(ApiException.Metadata.VALUE, billId);
            }
            else {

                if(!chargingQueue.getExternalBillId().equals(billId)){
                    throw new ChargingCallbackBillIdInvalidException()
                            .set(ApiException.Metadata.VALUE, billId);
                }

            }

        }

        Triple<Boolean, DownloadedContent, DownloadedBundle> resultTuple = Triple.of(response, downloadedContent, downloadedBundle);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                resultTuple);

        return resultTuple;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @FormParam("transactionId") String transactionId,
            @ApiParam(required = false)
            @FormParam("billId") String billId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "transactionId="+transactionId,
                        "billId="+billId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit =  new UserTransactionAudit();
        audit.setPriceId(-1);
        audit.setPriceAmount(0);
        audit.setServiceId(0);
        audit.setServicePackageId(-1);
        audit.setCpId(-1);
        audit.setMusicLabelId(-1);
        audit.setProfileMsisdn(msisdn);
        audit.setActionCode(-1);
        audit.setActionItemId("" + -1);
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        ChargingQueue chargingQueue = chargingQueueMapper.getByProfileMsisdnAndTransactionId(msisdn, transactionId);;
        Triple<Boolean, DownloadedContent, DownloadedBundle> validationResult = this.validate(referenceId, msisdn, transactionId, billId, errorCodeBeanParam, chargingQueue);
        response.setData(validationResult.getLeft());

        if(response.getData() == true){

            if(chargingQueue.getDownloadedBundleId() != null){
            	
            	DownloadedBundle downloadedBundle = downloadedBundleMapper.getByTransactionId(transactionId);
            	if(downloadedBundle == null){
            		downloadedBundle = downloadedBundleMapper.getByProfileMsisdnAndId(msisdn, chargingQueue.getDownloadedBundleId());
            	}
            	List<DownloadedContent> dc = downloadedContentMapper.getByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());
            	
            	Bundle auditBundle = bundleMapper.getById(downloadedBundle.getBundle().getId());
            	
                if(chargingQueue.getRenewalId() == null){
                	
					audit.setActionCode(ActionCode.DOWNLOAD_BUNDLE.getCode());
					audit.setActionItemId("" + auditBundle.getId());
					audit.setActionItemName(auditBundle.getName());     
					audit.setCpId(auditBundle.getContentProvider().getId().intValue());
					audit.setMusicLabelId(-1);
					audit.setServiceId(-1);
					audit.setServicePackageId(dc.get(0).getServicePackageId());
					audit.setPriceId(downloadedBundle.getRenewalPrice().getId().intValue());
					audit.setPriceAmount(downloadedBundle.getRenewalPrice().getValue());
					audit.setCampaignId("" + chargingQueue.getCampaignId());
                	
                    response.setData(downloadedBundleResource.callback(referenceId, msisdn, chargingQueue.getDownloadedBundleId(), transactionId, chargingQueue.getCampaignId(), errorCodeBeanParam).getData());
                }
                else {
                	
					audit.setActionCode(ActionCode.RENEW_CONTENT_BUNDLE.getCode());
					audit.setActionItemId("" + auditBundle.getId());
					audit.setActionItemName(auditBundle.getName());   
					audit.setCpId(auditBundle.getContentProvider().getId().intValue());
					audit.setMusicLabelId(-1);
					audit.setServiceId(-1);
					audit.setServicePackageId(dc.get(0).getServicePackageId());
					audit.setPriceId(downloadedBundle.getRenewalPrice().getId().intValue());
					audit.setPriceAmount(downloadedBundle.getRenewalPrice().getValue());
					audit.setInitialCampaignId("" + chargingQueue.getCampaignId());
					
                    response.setData(downloadedBundleResource.callbackRenewal(referenceId, msisdn, chargingQueue.getDownloadedBundleId(), chargingQueue.getRenewalId(), transactionId, errorCodeBeanParam).getData());
                }


            }
            else if(chargingQueue.getDownloadedContentId() != null){

            	DownloadedContent downloadedContent = validationResult.getMiddle();

                Service service = MusicSuiteConstants.SERVICE_ID_MAP.get(downloadedContent.getServiceId());
                
                Content auditContent = contentMapper.getById(downloadedContent.getContent().getId());
                
                if(chargingQueue.getRenewalId() == null){               	          	
                	
					audit.setActionCode(ActionCode.DOWNLOAD_CONTENT.getCode());
					audit.setActionItemId("" + auditContent.getId());
					audit.setActionItemName(auditContent.getName());   
					audit.setCpId(auditContent.getContentProviderId());
					audit.setMusicLabelId(auditContent.getRecordLabelId());
					audit.setServiceId(service.getId());
					audit.setServicePackageId(downloadedContent.getServicePackageId());
					audit.setPriceId(downloadedContent.getRenewalPrice().getId().intValue());
					audit.setPriceAmount(downloadedContent.getRenewalPrice().getValue());
					audit.setCampaignId("" + chargingQueue.getCampaignId());
                	
					try{
						ApiResponse<Boolean> apiResponse = downloadedContentResource.callbackByService(
                			referenceId, service.getCode(), msisdn, chargingQueue.getDownloadedContentId(), transactionId, chargingQueue.getCampaignId(), errorCodeBeanParam);
						
						logger.info("Response of callbackByService: {}", apiResponse);

	                    response.setData(apiResponse.getData());
					}catch(Exception e){
						logger.warn("Failed to callbackByService", e);
						throw e;
					}
					
                }
                else {
					audit.setActionCode(ActionCode.RENEW_CONTENT.getCode());
					audit.setActionItemId("" + auditContent.getId());
					audit.setActionItemName(auditContent.getName());     
					audit.setCpId(auditContent.getContentProviderId());
					audit.setMusicLabelId(auditContent.getRecordLabelId());
					audit.setServiceId(service.getId());
					audit.setServicePackageId(downloadedContent.getServicePackageId());
					audit.setPriceId(downloadedContent.getRenewalPrice().getId().intValue());
					audit.setPriceAmount(downloadedContent.getRenewalPrice().getValue());
					audit.setInitialCampaignId("" + chargingQueue.getCampaignId());
					
					response.setData(downloadedContentResource.callbackRenewalByService(
                    		referenceId, service.getCode(), msisdn, chargingQueue.getDownloadedContentId(), chargingQueue.getRenewalId(), transactionId, 
                    		errorCodeBeanParam, chargingQueue, downloadedContent, auditContent).getData());
                }

            }
            else if(chargingQueue.getGreetingId() != null){
            	
            	Greeting greeting = profileDAO.getGreetingMapper().getByTransactionId(transactionId);
            	if(greeting == null){
            		greeting = profileDAO.getGreetingMapper().getById(chargingQueue.getGreetingId());
            	}

            	Service service = MusicSuiteConstants.SERVICE_ID_MAP.get(greeting.getServiceId());
                
                if(chargingQueue.getRenewalId() == null){               	          	
                	
					audit.setActionCode(ActionCode.PROVISION_GREETING.getCode());
					audit.setActionItemId("" + greeting.getId());
					audit.setActionItemName("Personal greeting");
					audit.setServiceId(service.getId());
					Price renewalPrice = coreDAO.getPriceMapper().getById(greeting.getRenewalPrice().getId());
					audit.setPriceId(renewalPrice.getId().intValue());
					audit.setPriceAmount(renewalPrice.getValue());
					audit.setCampaignId("" + chargingQueue.getCampaignId());
                	
					try{
						ApiResponse<Boolean> apiResponse = greetingResource.callbackByService(
								referenceId, service.getCode(), chargingQueue.getGreetingId(), msisdn, transactionId, errorCodeBeanParam);
								
						
						logger.info("Response of callbackByService: {}", apiResponse);

	                    response.setData(apiResponse.getData());
					}catch(Exception e){
						logger.warn("Failed to callbackByService", e);
						throw e;
					}
					
                }
                else {
					audit.setActionCode(ActionCode.RENEW_GREETING.getCode());
					audit.setActionItemId("");
					audit.setActionItemName("Personal greeting");
					audit.setServiceId(service.getId());
					Price renewalPrice = coreDAO.getPriceMapper().getById(greeting.getRenewalPrice().getId());
					audit.setPriceId(renewalPrice.getId().intValue());
					audit.setPriceAmount(renewalPrice.getValue());
					audit.setCampaignId("" + chargingQueue.getCampaignId());
					
                    response.setData(greetingResource.callbackRenewalByService(
                    		referenceId, service.getCode(), chargingQueue.getGreetingId(), msisdn, chargingQueue.getRenewalId(), transactionId, errorCodeBeanParam).getData());
                    
                  
                }
            } 
            else {
            	throw new DataRelatedErrorException()
                .set(ApiException.Metadata.ENTITY_NAME, ChargingQueue.class.getSimpleName())
                .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                        DownloadedBundle.class.getSimpleName(),
                        DownloadedContent.class.getSimpleName()
                ));
            }


            int deleted = chargingQueueMapper.deleteByProfileMsisdnAndTransactionId(msisdn, chargingQueue.getTransactionId());

            response.setData(deleted > 0);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
