package com.unified.musicsuite.converter.endpoint.impl;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.ws.rs.client.ClientRequestContext;
import javax.ws.rs.client.ClientRequestFilter;
import javax.ws.rs.core.Form;
import javax.ws.rs.core.Response;

import org.apache.commons.lang.BooleanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.unified.music.entities.ActionCode;
import com.unified.music.entities.downloadqueue.DownloadQueue;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.servicepackage.ServicePackage;
import com.unified.music.entities.systemconstants.SystemConstants;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.DownloadQueueMapper;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.music.profile.dao.mapper.ServicePackageMapper;
import com.unified.music.profile.dao.mapper.UserTransactionAuditMapper;
import com.unified.musicsuite.converter.common.ResultMapping;
import com.unified.musicsuite.converter.exception.ServiceException;
import com.unified.musicsuite.converter.model.ApiResponseBoolean;
import com.unified.musicsuite.converter.service.ConverterBaseHandler;
import com.unified.ups.common.ActionCodes;
import com.unified.ups.common.ResultCode;
import com.unified.ups.common.SubActionCodes;
import com.unified.ups.common.jms.model.JsonResponse;
import com.unified.ups.common.util.JsonUtil;
import com.unified.ups.svcadapter.endpoint.DisableRequest;
import com.unified.ups.svcadapter.endpoint.DisableResponse;
import com.unified.ups.svcadapter.endpoint.EnableRequest;
import com.unified.ups.svcadapter.endpoint.EnableResponse;
import com.unified.ups.svcadapter.endpoint.RenewRequest;
import com.unified.ups.svcadapter.endpoint.RenewResponse;
import com.unified.ups.svcadapter.endpoint.SubscribeRequest;
import com.unified.ups.svcadapter.endpoint.SubscribeResponse;
import com.unified.ups.svcadapter.endpoint.SuspendRequest;
import com.unified.ups.svcadapter.endpoint.SuspendResponse;
import com.unified.ups.svcadapter.endpoint.SwitchProfileRequest;
import com.unified.ups.svcadapter.endpoint.SwitchProfileResponse;
import com.unified.ups.svcadapter.endpoint.TerminateGroupRequest;
import com.unified.ups.svcadapter.endpoint.TerminateRequest;
import com.unified.ups.svcadapter.endpoint.TerminateResponse;
import com.unified.ups.svcadapter.endpoint.UnsuspendRequest;
import com.unified.ups.svcadapter.endpoint.UnsuspendResponse;
import com.unified.ups.svcadapter.endpoint.resource.GenericHandlerEndpoint;

/**
 * @author daniel_voon, thiamteck
 */
@Component
public class ConverterMsImpl extends ConverterBaseHandler implements GenericHandlerEndpoint {


    @Value("${default_language:1}") private int defaultLanguage;
	@Value("${default_subtype:0}") private int defaultSubType;
    
    @Value("#{'${valid.ups.packages}'.split(',')}")
    private List<String> validUpsPackages;
    
    @Autowired private DownloadQueueMapper downloadQueueMapper;
    @Autowired private UserTransactionAuditMapper userTransactionAuditMapper;
    @Autowired private ServicePackageMapper servicePackageMapper;
    @Autowired private ProfileDAO profileDAO;    

    private Map<Integer, Integer> languageMap;
    private Map<Integer, String> bundleIdToServiceCodeMap;
    private Map<Integer, Integer> bundleIdToServicePackageIdMap;
    private Map<Integer, String> groupIdToServiceCodeMap;
    private Map<String, Integer> serviceCodeToServiceIdMap;
    
    private Map<Integer, String> upsChannelIdToMusicSuiteChannelNameMap;
    
	private final Logger logger = LoggerFactory.getLogger(ConverterMsImpl.class);
	
	private SimpleDateFormat expiryDateFormatter = new SimpleDateFormat("yyyy-MM-dd");

	@PostConstruct
	public void init() {
		
		UnaryOperator<String> doNothing = str -> str;
		
		this.languageMap = this.retrieveAsMap("UPS_LANGUAGE_ID_TO_MS_LANGUAGE_ID", Integer::valueOf, Integer::valueOf);
		this.bundleIdToServicePackageIdMap = this.retrieveAsMap("UPS_BUNDLE_ID_TO_MS_SERVICE_PACKAGE_ID", Integer::valueOf, Integer::valueOf);
		this.bundleIdToServiceCodeMap = this.retrieveAsMap("UPS_BUNDLE_ID_TO_MS_SERVICE_CODE", Integer::valueOf, doNothing);	
		this.groupIdToServiceCodeMap = this.retrieveAsMap("UPS_GROUP_ID_TO_MS_SERVICE_CODE", Integer::valueOf, doNothing);		
		this.upsChannelIdToMusicSuiteChannelNameMap = this.retrieveAsMap("UPS_CHANNEL_ID_TO_MS_CHANNEL_NAME", Integer::valueOf, doNothing);
				
		// TODO load from DB / config
		serviceCodeToServiceIdMap = new HashMap<>();
		serviceCodeToServiceIdMap.put("rbt", 1);
		serviceCodeToServiceIdMap.put("bgm", 2);
	}
	
	
	private <K, V> Map<K, V> retrieveAsMap(String constantName, Function<String, K> keyFuction, Function<String, V> valueFunction){
		Map<K, V> genericMap = Collections.emptyMap();
		
		try {
			logger.info("Loading '{}' from system_constants.", constantName);
			List<SystemConstants> systemConstantsList = this.profileDAO.getSystemConstantsMapper().getSystemConstantsByConstantName(constantName);
			
			genericMap = 
					systemConstantsList.stream()
						.filter(SystemConstants::isEnabled)
						.collect(Collectors.toMap( s -> keyFuction.apply(s.getConstantKey()), s-> valueFunction.apply(s.getConstantValue())));
		} catch (SQLException e) {
			logger.warn("Failed to load system_constants for '{}'", constantName, e);
		}
		
		return genericMap;
	}

	@Override
	public Response subscribe(String authorization, String apiKey, SubscribeRequest subscribeRequest) {
		logger.info("Received request: {}", JsonUtil.serialize(subscribeRequest));
		int languageId;
		
		//default language
		if(subscribeRequest.getLanguage() != null) {
			languageId = defaultLanguage;
		} else {
			languageId = languageMap.getOrDefault(subscribeRequest.getLanguage(), defaultLanguage);
		}

		String serviceCode = bundleIdToServiceCodeMap.getOrDefault(subscribeRequest.getBundleId(), null);
		
		Integer servicePackageId = this.bundleIdToServicePackageIdMap.get(subscribeRequest.getBundleId());

		if (subscribeRequest.getUserType() == -1) {
			logger.info("User type is not specified. Using default user type: {}.", defaultSubType);
			subscribeRequest.setUserType(defaultSubType);
		}

		Form form = new Form();

		form.param("msisdn", subscribeRequest.getMsisdn());
		form.param("languageId", Integer.toString(languageId));
		form.param("servicePackageId", String.valueOf(servicePackageId));
		form.param("price", String.valueOf(subscribeRequest.getPrice()));		
		form.param("subType", String.valueOf( subscribeRequest.getUserType() )); 
				
		Response response = httpClient.getProfileService(
					new ChannelHeaderFilter(subscribeRequest.getChannel())
				).insertByServicePackageId( form, subscribeRequest.getReferenceId(), serviceCode );

		logger.info("Response: {}", response);
		
		SubscribeResponse subResponse = new SubscribeResponse();
		try {
			if (isSuccessHttpStatus(response)) {
					String genSubJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genSubJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genSubJsonResponse);
					logger.info("map: {}", map);
					if(map.get("status").equals("success")) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						subResponse.setReferenceId(subscribeRequest.getReferenceId());
						subResponse.setResultCode(String.valueOf(map.get("code")));
						subResponse.setResultDesc(String.valueOf(map.get("message")));
						
						// trigger download (if have pending)
						List<DownloadQueue> downloadQueue = 
								this.downloadQueueMapper.getDownloadQueueByMsisdnServiceCodeAndRecordStatus(
										Long.parseLong(subscribeRequest.getMsisdn()), serviceCode, 0);
						if(downloadQueue != null && !downloadQueue.isEmpty()){
							logger.info("Download queue entry : {}", downloadQueue);
							
							if(downloadQueue.size() > 1){
								logger.warn("Have more than 1 pending download, will only trigger the latest by create_date");
							}
							
							int queueIndex = 0;
							for (DownloadQueue queued : downloadQueue) {
								
								if(queueIndex == 0){
									int queueType = queued.getDownloadType();
									
									if(queueType == DownloadQueue.DOWNLOAD_TYPE_CONTENT){
										Form downloadRequest = new Form(); // details parameters
										downloadRequest.param("contentId", "" + queued.getContentId());						
										downloadRequest.param("charged", "" + (queued.getChargable() == 1));
										downloadRequest.param("servicePackageId", "" + queued.getServicePackageId());
										downloadRequest.param("autoSubscribe", "false"); // must be false to prevent potential infinite loop
										downloadRequest.param("renewable", ""  + (queued.getRenewable() == 1));
										downloadRequest.param("dayLifecycle", ""  + queued.getRenewalDayLifecycle());
										downloadRequest.param("_isRetriggerAfterAutoSub", "true");
										
										if(queued.getReserved1() != null && "true".equalsIgnoreCase(queued.getReserved1())){
											downloadRequest.param("setAsDefault", "true");
										}
										
										if(queued.getExpiryDate() != null){
											downloadRequest.param("expiryDate", expiryDateFormatter.format(queued.getExpiryDate())); 
										}						
										if(queued.getGifterMsisdn() > 0){
											downloadRequest.param("gifterMsisdn", "" + queued.getGifterMsisdn());
										}
										if(queued.getChannelId() > 0){
											downloadRequest.param("channelId", "" + queued.getChannelId());
										}
										if(queued.getCampaignId() > 0){
											downloadRequest.param("campaignId", "" + queued.getCampaignId());
										}
										
										if(queued.getReserved4() != null) {
											Profile profile = profileDAO.getProfileMapper().getById(Long.parseLong(queued.getReserved4()));
											queued.setMsisdn(Optional.ofNullable(profile).map(Profile::getMsisdn).orElse(queued.getMsisdn()));
										}
										if(queued.getReserved2() != null) {
											downloadRequest.param("copySourceMsisdn", queued.getReserved2());											
										}
										
										// for download, use channel from pending_download table instead of channel from UPS
										Response downloadResponse = this.httpClient.getDownloadedContentService().insertByService( downloadRequest, queued.getReferenceId(), queued.getServiceCode(), queued.getMsisdn() );
										downloadResponse.bufferEntity();
										ApiResponseBoolean msResponse = downloadResponse.readEntity(ApiResponseBoolean.class);
										
										logger.info("Content download response: {}", msResponse);
										
										this.downloadQueueMapper.updateDownloadQueueStatusById(queued.getId(), 2); // 2 -emitted
										
									}else{
										
										Form downloadRequest = new Form(); // details parameters
										
										downloadRequest.param("bundleId", "" + queued.getBundleId());						
										downloadRequest.param("charged", "" + (queued.getChargable() == 1));
										downloadRequest.param("servicePackageId", "" + queued.getServicePackageId());
										downloadRequest.param("autoSubscribe", "false"); // must be false to prevent potential infinite loop
										downloadRequest.param("renewable", ""  + (queued.getRenewable() == 1));
										downloadRequest.param("dayLifecycle", ""  + queued.getRenewalDayLifecycle());
										downloadRequest.param("_isRetriggerAfterAutoSub", "true");
										
										if(queued.getExpiryDate() != null){
											downloadRequest.param("expiryDate", expiryDateFormatter.format(queued.getExpiryDate())); 
										}						
										if(queued.getGifterMsisdn() > 0){
											downloadRequest.param("gifterMsisdn", "" + queued.getGifterMsisdn());
										}
										if(queued.getChannelId() > 0){
											downloadRequest.param("channelId", "" + queued.getChannelId());
										}
										if(queued.getCampaignId() > 0){
											downloadRequest.param("campaignId", "" + queued.getCampaignId());
										}
										
										if(queued.getReserved4() != null) {
											Profile profile = profileDAO.getProfileMapper().getById(Long.parseLong(queued.getReserved4()));
											queued.setMsisdn(Optional.ofNullable(profile).map(Profile::getMsisdn).orElse(queued.getMsisdn()));
										}
										
										// for download, use channel from pending_download table instead of channel from UPS
										Response downloadResponse = this.httpClient.getDownloadedBundleService().insert( downloadRequest, queued.getReferenceId(), queued.getMsisdn() );
										downloadResponse.bufferEntity();
										ApiResponseBoolean msResponse = downloadResponse.readEntity(ApiResponseBoolean.class);
										
										logger.info("Bundle download response: {}", msResponse);
										
										this.downloadQueueMapper.updateDownloadQueueStatusById(queued.getId(), 2); // 2 -emitted
									}
									
									
								}else{
									logger.info("Discard additional pending queue item: {}", queued);
									
									this.downloadQueueMapper.updateDownloadQueueStatusById(queued.getId(), 3); // 3 - cancelled
								}							

								queueIndex ++;								
							}
						}else{
							logger.info("No pending download for this subscriber. MSISDN: {}", subscribeRequest.getMsisdn());
						}
								
						
						return Response.ok(subResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						subResponse.setReferenceId(subscribeRequest.getReferenceId());
						subResponse.setResultCode(String.valueOf(map.get("code")));
						subResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(subResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("ServiceException: ", e);
		} catch (SQLException e){
			logger.error("SQLException: ", e);
		}
		
		return Response.ok(response).build();
	}
	
	@Override
	public Response renew(String authorization, String apiKey, RenewRequest renewRequest) {
		logger.info("Renewal: {}", JsonUtil.serialize(renewRequest));
		TerminateResponse terminateResponse = new TerminateResponse();
		SuspendResponse susResponse = new SuspendResponse();
		RenewResponse renewResponse = new RenewResponse();

        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(renewRequest.getBundleId(), null);
        Integer servicePackageId = this.bundleIdToServicePackageIdMap.get(renewRequest.getBundleId());

		Response response;
		if(BooleanUtils.isTrue(renewRequest.getTerminated())) {
    		response = httpClient.getProfileService(
    					new ChannelHeaderFilter(renewRequest.getChannel())
    				).deleteByService(renewRequest.getReferenceId(), serviceCode, Long.parseLong(renewRequest.getMsisdn()), false);
    		logger.info("Response: {}", response);
    		try {
    			if (isSuccessHttpStatus(response)) {
    					String genTerminateJsonResponse = response.readEntity(String.class);
    					logger.info("response: {}", genTerminateJsonResponse);
    					Map<Object, Object> map = JsonUtil.deserializeAsMap(genTerminateJsonResponse);
    					logger.info("map: {}", map);
    					if(map.get("status").equals("success")) {
    						logger.info("Status: {}", map.get("status"));
    						//to return response back to service adapter
    						terminateResponse.setReferenceId(renewRequest.getReferenceId());
    						terminateResponse.setResultCode(String.valueOf(map.get("code")));
    						terminateResponse.setResultDesc(String.valueOf(map.get("message")));
    						return Response.ok(terminateResponse).build();
    					} else {
    						//returns an error message from server
    						logger.info("Message: {}",map.get("message"));
    						terminateResponse.setReferenceId(renewRequest.getReferenceId());
    						terminateResponse.setResultCode(String.valueOf(map.get("code")));
    						terminateResponse.setResultDesc(String.valueOf(map.get("message")));
    						return Response.ok(terminateResponse).build();
    					}
    			} else {
    				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
    			}
    		} catch (ServiceException e) {
    			logger.error("Unexpected service exception", e);
    		}
		} else {
			if(BooleanUtils.isTrue(renewRequest.getSuspended())) {
				response = httpClient.getProfileService(
							new ChannelHeaderFilter(renewRequest.getChannel())
						).disableByService(renewRequest.getReferenceId(), serviceCode, Long.parseLong(renewRequest.getMsisdn()));
				
				logger.info("Response: {}", response);
				try {
					if (isSuccessHttpStatus(response)) {
							String genSusJsonResponse = response.readEntity(String.class);
							logger.info("response: {}", genSusJsonResponse);
							Map<Object, Object> map = JsonUtil.deserializeAsMap(genSusJsonResponse);
		  					logger.info("map: {}", map);
							if(map.get("status").equals("success")) {
								logger.info("Status: {}", map.get("status"));
								//to return response back to service adapter
	    						susResponse.setReferenceId(renewRequest.getReferenceId());
	    						susResponse.setResultCode(String.valueOf(map.get("code")));
	    						susResponse.setResultDesc(String.valueOf(map.get("message")));
								return Response.ok(susResponse).build();
							} else {
								//returns an error message from server
								logger.info("Message: {}",map.get("message"));
	    						susResponse.setReferenceId(renewRequest.getReferenceId());
	    						susResponse.setResultCode(String.valueOf(map.get("code")));
	    						susResponse.setResultDesc(String.valueOf(map.get("message")));
								return Response.ok(susResponse).build();
							}
					} else {
						throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
					}
				} catch (ServiceException e) {
					logger.error("Unexpected service exception", e);
				}
			} else {
				
				String servicePackageName = extractServicePackageName(servicePackageId);
				
				// renewal audit
				UserTransactionAudit audit = new UserTransactionAudit();
		        audit.setProfileMsisdn( Long.parseLong(renewRequest.getMsisdn()) );		        
		        audit.setActionCode(ActionCode.RENEW_SUBSCRIPTION.getCode());
		        audit.setActionItemId("" + servicePackageId);
		        audit.setActionItemName(servicePackageName);
		        audit.setPriceId(-1); // TODO map to price id in MusicSuite (might not required if customer service dont need this)
		        audit.setPriceAmount(renewRequest.getPrice());
			    audit.setServiceId(this.serviceCodeToServiceIdMap.get(serviceCode));
		        audit.setServicePackageId(servicePackageId);
		        audit.setReferenceId(renewRequest.getReferenceId());
		        audit.setResultCode(0);
		        audit.setResultDescription("success");
		        
		        if(renewRequest.getUserType() != null){
		        	audit.setSubType( renewRequest.getUserType() );	
		        }
		        
		        renewResponse.setReferenceId(renewRequest.getReferenceId());
				renewResponse.setResultCode("0");
				renewResponse.setResultDesc("success");
				
		        long idGenerated = this.userTransactionAuditMapper.insert(audit);	    						
		        logger.debug("User transaction audit logged id: {}, details: {}",idGenerated, audit);
				
				return Response.ok(renewResponse).build();
			}
		}
		return Response.ok(response).build();
	}

	private String extractServicePackageName(Integer servicePackageId) {
		String servicePackageName = "NA";
		try {
			ServicePackage servicePackage  = this.servicePackageMapper.getServicePackageById(servicePackageId);
			if(servicePackage != null){
				servicePackageName = servicePackage.getName();
			}
		} catch (SQLException e) {
			logger.error("Failed to retrieve service package with Id = {}", servicePackageId, e);
		}
		return servicePackageName;
	}

	@Override
	public Response activate(String authorization, String apiKey, UnsuspendRequest unsuspendRequest) {
		logger.info("Activate: {}", JsonUtil.serialize(unsuspendRequest));
		UnsuspendResponse unSusResponse = new UnsuspendResponse();
        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(unsuspendRequest.getBundleId(), null);

		Response response = httpClient.getProfileService(
					new ChannelHeaderFilter(unsuspendRequest.getChannel())
				).enableByService(unsuspendRequest.getReferenceId(), serviceCode, Long.parseLong(unsuspendRequest.getMsisdn()));

		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
					String genUnsusJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genUnsusJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genUnsusJsonResponse);
					logger.info("map: {}", map);
					if(map.get("status").equals("success")) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						unSusResponse.setReferenceId(unsuspendRequest.getReferenceId());
						unSusResponse.setResultCode(String.valueOf(map.get("code")));
						unSusResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(unSusResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						unSusResponse.setReferenceId(unsuspendRequest.getReferenceId());
						unSusResponse.setResultCode(String.valueOf(map.get("code")));
						unSusResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(unSusResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("Failed to activate: ", e);
		}
		
		return Response.ok(response).build();
	}

	@Override
	public Response deactivate(String authorization, String apiKey, SuspendRequest suspendRequest) {
		logger.info("Deactivate: {}", JsonUtil.serialize(suspendRequest));
		SuspendResponse susResponse = new SuspendResponse();
        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(suspendRequest.getBundleId(), null);
		Response response = httpClient.getProfileService(
					new ChannelHeaderFilter(suspendRequest.getChannel())
				).disableByService(suspendRequest.getReferenceId(), serviceCode, Long.parseLong(suspendRequest.getMsisdn()));

		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
					String genSusJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genSusJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genSusJsonResponse);
					logger.info("map: {}", map);
					if(map.get("status").equals("success")) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						susResponse.setReferenceId(suspendRequest.getReferenceId());
						susResponse.setResultCode(String.valueOf(map.get("code")));
						susResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(susResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						susResponse.setReferenceId(suspendRequest.getReferenceId());
						susResponse.setResultCode(String.valueOf(map.get("code")));
						susResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(susResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("Failed to deactivate: ", e);
		}
		
		return Response.ok(response).build();
	}

	@Override
	public Response terminate(String authorization, String apiKey, TerminateRequest terminateRequest) {
		logger.info("Terminate: {}", JsonUtil.serialize(terminateRequest));
		
		if("SWITCH_BUNDLE".equalsIgnoreCase(terminateRequest.getTerminateReason())){
			logger.info("Termination request for switchBundle, ignore and do nothing.");
			
			TerminateResponse terminateResponse = new TerminateResponse();
			terminateResponse.setReferenceId(terminateRequest.getReferenceId());
			terminateResponse.setResultCode("0");
			terminateResponse.setResultDesc("success");
			
			return Response.ok(terminateResponse).build();
		}else if("PORT_OUT".equalsIgnoreCase(terminateRequest.getTerminateReason())){
			logger.info("Termination request for PORT_OUT");
			
			TerminateResponse terminateResponse = new TerminateResponse();
			
			String serviceCode = bundleIdToServiceCodeMap.getOrDefault(terminateRequest.getBundleId(), null);
			Response response =
					httpClient.getProfileService(
								new ChannelHeaderFilter(terminateRequest.getChannel())
							).deleteByService( terminateRequest.getReferenceId(), serviceCode, Long.parseLong(terminateRequest.getMsisdn()), true); // true for recycle

			logger.info("Response: {}", response);
			try {
				if (isSuccessHttpStatus(response)) {
						String genTerminateJsonResponse = response.readEntity(String.class);
						logger.info("response: {}", genTerminateJsonResponse);
						Map<Object, Object> map = JsonUtil.deserializeAsMap(genTerminateJsonResponse);
						logger.info("map: {}", map);
						
						logger.info("Status: {}, Code: {}, Code-Type: {}", map.get("status"), map.get("code"), map.get("code").getClass());
						int code = -1;					
						if( map.get("code") != null){
							code = (Integer) map.get("code");
						}
						
						if(map.get("status").equals("success") || code == 20011 || code == 10041) {
							// 20011 - MSISDN no longer have profile, treat as success termination
							// 10041 - profile not found, treat as success termination
							logger.info("Status: {}", map.get("status"));
							//to return response back to service adapter
							terminateResponse.setReferenceId(terminateRequest.getReferenceId());
							terminateResponse.setResultCode("0");
							terminateResponse.setResultDesc("success");
							return Response.ok(terminateResponse).build();
						} else {
							//returns an error message from server
							logger.info("Message: {}",map.get("message"));
							terminateResponse.setReferenceId(terminateRequest.getReferenceId());
							terminateResponse.setResultCode(String.valueOf(map.get("code")));
							terminateResponse.setResultDesc(String.valueOf(map.get("message")));
							return Response.ok(terminateResponse).build();
						}
				} else {
					throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
				}
			} catch (ServiceException e) {
				logger.error("Failed to terminateGroup: ", e);
			}

			
			return Response.ok(terminateResponse).build();
		}else{
			
			TerminateResponse terminateResponse = new TerminateResponse();
	        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(terminateRequest.getBundleId(), null);
	        
	        Integer servicePackageId = this.bundleIdToServicePackageIdMap.get(terminateRequest.getBundleId());
	        
			Response response = httpClient.getProfileService(
						new ChannelHeaderFilter(terminateRequest.getChannel())
					).deleteByServicePackageId(
						terminateRequest.getReferenceId(), 
						serviceCode, 
						Long.parseLong(terminateRequest.getMsisdn()),
						Long.valueOf(servicePackageId)
					);

			logger.info("Response: {}", response);
			try {
				if (isSuccessHttpStatus(response)) {
						String genTerminateJsonResponse = response.readEntity(String.class);
						logger.info("response: {}", genTerminateJsonResponse);
						Map<Object, Object> map = JsonUtil.deserializeAsMap(genTerminateJsonResponse);
						logger.info("map: {}", map);
						
						logger.info("Status: {}, Code: {}, Code-Type: {}", map.get("status"), map.get("code"), map.get("code").getClass());
						int code = -1;					
						if( map.get("code") != null){
							code = (Integer) map.get("code");
						}
						
						if(map.get("status").equals("success") || code == 20011 || code == 10041) {
							// 20011 - MSISDN no longer have profile, treat as success termination
							// 10041 - profile not found, treat as success termination
							
							logger.info("Status: {}", map.get("status"));
							//to return response back to service adapter
							terminateResponse.setReferenceId(terminateRequest.getReferenceId());
							terminateResponse.setResultCode("0");
							terminateResponse.setResultDesc("success");
							return Response.ok(terminateResponse).build();
						} else {
							//returns an error message from server
							logger.info("Message: {}",map.get("message"));
							terminateResponse.setReferenceId(terminateRequest.getReferenceId());
							terminateResponse.setResultCode(String.valueOf(map.get("code")));
							terminateResponse.setResultDesc(String.valueOf(map.get("message")));
							return Response.ok(terminateResponse).build();
						}
				} else {
					throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
				}
			} catch (ServiceException e) {
				logger.error("Failed to terminate: ", e);
			}
			
			return Response.ok(response).build();
		}
		
		
	}

	@Override
	public Response terminateByGroup(String authorization, String apiKey, TerminateGroupRequest terminateRequest) {
		logger.info(JsonUtil.serialize(terminateRequest));
		TerminateResponse terminateResponse = new TerminateResponse();
		
        String serviceCode = this.groupIdToServiceCodeMap.getOrDefault(1, "rbt");
		Response response =
				httpClient.getProfileService(
							new ChannelHeaderFilter(terminateRequest.getChannel())
						).deleteByService(terminateRequest.getReferenceId(), serviceCode, Long.parseLong(terminateRequest.getMsisdn()), false);

		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
					String genTerminateJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genTerminateJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genTerminateJsonResponse);
					logger.info("map: {}", map);
					
					logger.info("Status: {}, Code: {}, Code-Type: {}", map.get("status"), map.get("code"), map.get("code").getClass());
					int code = -1;					
					if( map.get("code") != null){
						code = (Integer) map.get("code");
					}
					
					if(map.get("status").equals("success") || code == 20011) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						terminateResponse.setReferenceId(terminateRequest.getReferenceId());
						terminateResponse.setResultCode("0");
						terminateResponse.setResultDesc("success");
						return Response.ok(terminateResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						terminateResponse.setReferenceId(terminateRequest.getReferenceId());
						terminateResponse.setResultCode(String.valueOf(map.get("code")));
						terminateResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(terminateResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("Failed to terminateGroup: ", e);
		}
		
		return Response.ok(response).build();
	}

	@Override
	public Response switchProfileInfo(String authorization, String apiKey, SwitchProfileRequest request) {
		logger.info("switchProfileInfo: {}", JsonUtil.serialize(request));
		SwitchProfileResponse switchProfileResponse = new SwitchProfileResponse();
		
		String serviceCode = this.groupIdToServiceCodeMap.getOrDefault(1, "rbt");
		Form formBody = new Form()
					.param("subType", request.getSubType() == -1 ? null : request.getSubType().toString())
					.param("newMsisdn", request.getReplaceMsisdn() == null || request.getReplaceMsisdn().isEmpty() ? null : request.getReplaceMsisdn());
		
		Response response = httpClient.getProfileService(
					new ChannelHeaderFilter(request.getChannel())
				).updateByService(request.getReferenceId(), serviceCode, Long.parseLong(request.getOriMsisdn()), formBody);
		
		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
				String genTerminateJsonResponse = response.readEntity(String.class);
				logger.info("response: {}", genTerminateJsonResponse);
				Map<Object, Object> map = JsonUtil.deserializeAsMap(genTerminateJsonResponse);
				logger.info("map: {}", map);
				
				logger.info("Status: {}, Code: {}, Code-Type: {}", map.get("status"), map.get("code"), map.get("code").getClass());
				if(map.get("status").equals("success")) {
					logger.info("Status: {}", map.get("status"));
					//to return response back to service adapter
					switchProfileResponse.setReferenceId(request.getReferenceId());
					switchProfileResponse.setResultCode(String.valueOf(map.get("code")));
					switchProfileResponse.setResultDesc(String.valueOf(map.get("message")));
					return Response.ok(switchProfileResponse).build();
				} else {
					//returns an error message from server
					logger.info("Message: {}",map.get("message"));
					switchProfileResponse.setReferenceId(request.getReferenceId());
					switchProfileResponse.setResultCode(String.valueOf(map.get("code")));
					switchProfileResponse.setResultDesc(String.valueOf(map.get("message")));
					return Response.ok(switchProfileResponse).build();
				}
			}
			else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		}
		catch (ServiceException e) {
			logger.error("ServiceException: ", e);
		} 
		return Response.ok(response).build();
	}

	@Override
	public Response disable(String authorization, String apiKey, DisableRequest userDisableRequest) {
		logger.info("User Disable: {}", JsonUtil.serialize(userDisableRequest));
		DisableResponse userDisableResponse = new DisableResponse();
        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(userDisableRequest.getBundleId(), null);

		Response response = httpClient.getProfileService(
					new ChannelHeaderFilter(userDisableRequest.getChannel())
				).userDisableByService(userDisableRequest.getReferenceId(), serviceCode, Long.parseLong(userDisableRequest.getMsisdn()));

		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
					String genUserEnableJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genUserEnableJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genUserEnableJsonResponse);
					logger.info("map: {}", map);
					if(map.get("status").equals("success")) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						userDisableResponse.setReferenceId(userDisableRequest.getReferenceId());
						userDisableResponse.setResultCode(String.valueOf(map.get("code")));
						userDisableResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(userDisableResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						userDisableResponse.setReferenceId(userDisableRequest.getReferenceId());
						userDisableResponse.setResultCode(String.valueOf(map.get("code")));
						userDisableResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(userDisableResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("Failed at user disable: ", e);
		}
		
		return Response.ok(response).build();
	}

	@Override
	public Response enable(String authorizations, String apiKey, EnableRequest userEnableRequest) {
		logger.info("User Enable: {}", JsonUtil.serialize(userEnableRequest));
		EnableResponse userEnableResponse = new EnableResponse();
        String serviceCode = bundleIdToServiceCodeMap.getOrDefault(userEnableRequest.getBundleId(), null);
        
		Response response = 
				httpClient.getProfileService(
					new ChannelHeaderFilter(userEnableRequest.getChannel())
				).userEnableByService(userEnableRequest.getReferenceId(), serviceCode, Long.parseLong(userEnableRequest.getMsisdn()));

		logger.info("Response: {}", response);
		try {
			if (isSuccessHttpStatus(response)) {
					String genUserEnableJsonResponse = response.readEntity(String.class);
					logger.info("response: {}", genUserEnableJsonResponse);
					Map<Object, Object> map = JsonUtil.deserializeAsMap(genUserEnableJsonResponse);
					logger.info("map: {}", map);
					if(map.get("status").equals("success")) {
						logger.info("Status: {}", map.get("status"));
						//to return response back to service adapter
						userEnableResponse.setReferenceId(userEnableRequest.getReferenceId());
						userEnableResponse.setResultCode(String.valueOf(map.get("code")));
						userEnableResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(userEnableResponse).build();
					} else {
						//returns an error message from server
						logger.info("Message: {}",map.get("message"));
						userEnableResponse.setReferenceId(userEnableRequest.getReferenceId());
						userEnableResponse.setResultCode(String.valueOf(map.get("code")));
						userEnableResponse.setResultDesc(String.valueOf(map.get("message")));
						return Response.ok(userEnableResponse).build();
					}
			} else {
				throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
			}
		} catch (ServiceException e) {
			logger.error("Failed at user enable: ", e);
		}
		
		return Response.ok(response).build();
	}
	
	
	
	@JmsListener(destination = "${subscription.result.queue}", concurrency="${spring.activemq.jms-concurrency:5-10}")
    public void processSubscriptionFailureMessage(String subscriptionResultJson) {
        logger.info("Incoming message from ActiveMQ: {}",subscriptionResultJson);
        
        JsonResponse response = JsonUtil.deserialize(subscriptionResultJson, JsonResponse.class);
        if (response == null || response.getHeader() == null || response.getBody() == null) {
            logger.warn("Unable to deserialize json response, or it have no header/body, abort");
            return;
        }
        
        if(!this.isFailedSubscriptionOrHasPendingTransaction(response)){
        	logger.info("Not failed subscription or failed due to has pending subscription request, abort");
        	return;
        }
        
        try {
			List<DownloadQueue> downloadQueueList = this.profileDAO.getDownloadQueueMapper().getDownloadQueueByMsisdnServiceCodeAndRecordStatus(
					Long.parseLong(response.getHeader().getMsid()), "rbt", 0);
		
			for (DownloadQueue downloadQueue : downloadQueueList) {
				if(downloadQueue.getDownloadType() == DownloadQueue.DOWNLOAD_TYPE_CONTENT){
					Form cancelRequest = new Form(); 
					cancelRequest.param("contentId", "" + downloadQueue.getContentId());						
					cancelRequest.param("errorCode", "10041"); // ProfileNotFoundException
					cancelRequest.param("errorDescription", "MSISDN <msisdn> does not have a matching profile".replace("<msisdn>", "" + downloadQueue.getMsisdn()));
					
					Response cancelReponse = this.httpClient.getDownloadedContentService().cancelPendingDownload(
							cancelRequest, downloadQueue.getReferenceId(), downloadQueue.getServiceCode(), downloadQueue.getMsisdn());
					
					cancelReponse.bufferEntity();
					ApiResponseBoolean msResponse = cancelReponse.readEntity(ApiResponseBoolean.class);
					
					logger.info("Cancel Content download response: {}", msResponse);
				}else if (downloadQueue.getDownloadType() == DownloadQueue.DOWNLOAD_TYPE_BUNDLE){
					Form cancelRequest = new Form(); 
					cancelRequest.param("bundleId", "" + downloadQueue.getBundleId());						
					cancelRequest.param("errorCode", "10041"); // ProfileNotFoundException
					cancelRequest.param("errorDescription", "MSISDN <msisdn> does not have a matching profile".replace("<msisdn>", "" + downloadQueue.getMsisdn()));
					
					Response cancelReponse = this.httpClient.getDownloadedBundleService().cancelPendingDownload(
							cancelRequest, downloadQueue.getReferenceId(), downloadQueue.getServiceCode(), downloadQueue.getMsisdn());
					
					cancelReponse.bufferEntity();
					ApiResponseBoolean msResponse = cancelReponse.readEntity(ApiResponseBoolean.class);
					
					logger.info("Cancel Bundle download response: {}", msResponse);
				}
			}
        } catch (NumberFormatException e) {
			logger.error("Unable to parse MSISDN: {}", response.getHeader().getMsid(),e);
		} catch (SQLException e) {
			logger.error("Failed to query from download_queue table", e);
		}
        
	}
	
	
	private boolean isFailedSubscriptionOrHasPendingTransaction(JsonResponse response) {
		if(response.getHeader().getAction() == ActionCodes.SUBSCRIBE.getCode() && 
				response.getHeader().getSubAction() == SubActionCodes.END.getCode() && 
				!response.getHeader().getResultCode().equals(ResultCode.GENERIC_SUCCESS.getCode() ) &&
				!response.getHeader().getResultCode().equals(ResultCode.PRO_PENDING_TRANSACTION.getCode() ) &&  
				this.validUpsPackages.contains( "" + response.getBody().getParams().getPackageId() )){
			return true;
		}else{
			return false;
		}	
	}


	public class ChannelHeaderFilter implements ClientRequestFilter{
		
		private String channelName;
		
		public ChannelHeaderFilter(Integer channelId){
			
//			<entry key="MUSIC-API" value="10"/>
//			<entry key="MUSIC-WEB" value="3"/>
//			<entry key="MUSIC-ADMIN-UI" value="11"/>
//			<entry key="MUSIC-UMB" value="4"/>
//			<entry key="MUSIC-SMS" value="1"/>
//			<entry key="MUSIC-DAEMON" value="6"/>
//			<entry key="MUSIC-BATCH" value="9"/>
//			<entry key="MUSIC-API II" value="9"/>
//			<entry key="MUSIC-API III" value="9"/>
			
			if(channelId == null){
				channelId = 0;
			}
			
			channelName = upsChannelIdToMusicSuiteChannelNameMap.get(channelId);
			
			if(channelName == null){
				channelName = "MUSIC-API";
			}		
		}

		@Override
		public void filter(ClientRequestContext context) throws IOException {
			logger.debug("Header injected: _channel: {}", channelName);
			context.getHeaders().put("_channel", Arrays.asList(channelName));
		}
		
	}
	

}