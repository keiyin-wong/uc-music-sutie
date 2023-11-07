package com.unified.music.api.services;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import javax.annotation.PostConstruct;
import javax.jms.ConnectionFactory;
import javax.jms.Queue;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.pool.PooledConnection;
import org.apache.activemq.pool.PooledConnectionFactory;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.common.util.JsonUtil;

/**
 * Cross cutting services with no specific category.
 * @author ym_low
 *
 */
@Service
public class CommonServices {
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;
	
	// Downloaded content / downloaded bundle
	
    @Value("${music-suite.url:http://localhost:18081/music-suite/}") 
    private String musicSuiteApiUrl;

	@Value("${renewal.content.stepdown.threads.count:5}")
	private int contentRenewalThreadCount;
	
    @Value("${renewal.bundle.stepdown.threads.count:5}")
	private int bundleRenewalThreadCount;
    
    @Value("${renewal.greeting.stepdown.threads.count:5}")
	private int greetingRenewalThreadCount;
    
    public ScheduledExecutorService contentStepdownExecutor = null;
    public com.unified.music.api.interfaces.DownloadedContentResource musicSuiteDownloadedContentEndpoint;
    
    public int defaultServicePackageIdForBundle = 0;
    public ScheduledExecutorService bundleStepdownExecutor = null;
    public com.unified.music.api.interfaces.DownloadedBundleResource musicSuiteDownloadedBundleEndpoint;
    
    public ScheduledExecutorService greetingStepdownExecutor = null;
    public com.unified.music.api.interfaces.GreetingResource musicSuiteGreetingEndpoint;
    
	// SMS
    @Autowired
    @Qualifier("upsOutgoingJmsTemplate")
    private JmsTemplate jmsTemplateToOutgoing;
	
//	@Autowired
//	@Qualifier("queueToUpsOutgoingAdapter")
//	private Queue queueToUpsOutgoingAdapter;
	
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private Logger tdrLogger = LoggerFactory.getLogger("TDR");
    
    private static final String TDR_DELIMITER = "|";
	
    @PostConstruct
    public void init(){
    	// TODO more configuration
    	Client client = ClientBuilder.newBuilder().register(MultiPartFeature.class).build();    	
    	WebTarget target = client.target(this.musicSuiteApiUrl);
    	
    	// DownloadedContent
    	this.contentStepdownExecutor = Executors.newScheduledThreadPool(contentRenewalThreadCount);
    	this.musicSuiteDownloadedContentEndpoint = WebResourceFactory.newResource(
    			com.unified.music.api.interfaces.DownloadedContentResource.class, target);

    	// DownloadedBundle
    	try{
    		defaultServicePackageIdForBundle = MusicSuiteConstants.getValueInt("DEFAULT_SERVICE_PACKAGE_ID");
    	}catch(Exception e){
    		logger.warn("Failed to load DEFAULT_SERVICE_PACKAGE_ID", e);
    	}   	
    	this.bundleStepdownExecutor = Executors.newScheduledThreadPool(bundleRenewalThreadCount);
    	this.musicSuiteDownloadedBundleEndpoint = WebResourceFactory.newResource(
    			com.unified.music.api.interfaces.DownloadedBundleResource.class, target);
    	
    	// Greeting
    	this.greetingStepdownExecutor = Executors.newScheduledThreadPool(greetingRenewalThreadCount);
    	this.musicSuiteGreetingEndpoint = WebResourceFactory.newResource(
    			com.unified.music.api.interfaces.GreetingResource.class, target);
    }
	
	/**
	 * Typically used when one HTTP request is received but require log audit and send JSON twice or more 
	 * with different action codes.
	 * 
	 */
	public void manualInsertAuditAndSendJson(HttpServletRequest httpServletRequest) {
		
		logger.debug("Entering ApiUserAuditAndNotificationFilter.");
		String channelStr = httpServletRequest.getHeader("_channel");
		if(channelStr == null || channelStr.isEmpty()){
			channelStr = MusicSuiteConstants.DEFAULT_CHANNEL.getCode();
		}
		
		if(httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT) instanceof UserTransactionAudit){
			UserTransactionAudit audit = (UserTransactionAudit) httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT);
			
			if(audit.getChannel() == null || audit.getChannel().isEmpty()){
				audit.setChannel(channelStr);
			}
			
			Profile profile = null;
			try {
				profile = this.profileDAO.getProfileMapper().getByMsisdn(audit.getProfileMsisdn());
			} catch (SQLException e) {
				logger.warn("Failed to find profile of msisdn: {}", audit.getProfileMsisdn(), e);
			}
			logger.info("Profile found: {}", profile);
			if(profile != null){
				audit.setProfileId(profile.getId());
				audit.setSubType(profile.getSubType());
			}
			
			if(audit.getReferenceId() == null || audit.getReferenceId().isEmpty()) {
				String referenceId = httpServletRequest.getHeader("referenceId");
				if(referenceId == null || referenceId.isEmpty()){
					referenceId = MusicSuiteConstants.DEFAULT_CHANNEL.getCode();
				}
				
				audit.setReferenceId(referenceId);
			}
			
			
			// To move data from virtual fields to remark1, remark2, ...
			ActionCode actionCode = ActionCode.getActionCode(audit.getActionCode());
			if(actionCode != null){
				actionCode.unmarshallToRemarks(audit);
			}
			
			if(tdrLogger.isInfoEnabled()){
				tdrLogger.info(audit.toDelimitedString(TDR_DELIMITER));
			}
			
			logger.debug("User transaction audit found, logging into table: {}", audit);
			try{
				long idGenerated = this.profileDAO.getUserTransactionAuditMapper().insert(audit);
				
				logger.debug("User transaction audit logged {}", audit);
			}catch(Exception e){
				logger.error("Failed to logged user transaction audit to table: " + audit, e);
			}
		}
		
		if(httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_EVENT) instanceof JsonRequest){
			JsonRequest event = (JsonRequest) httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_EVENT);
			
			String languageStr = httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG);
			if(languageStr != null && !languageStr.isEmpty()) {
				event.params().setLanguage(Integer.parseInt(languageStr));	
			}
			
			try {
				if(event.params().getChannel() == -1){
					event.params().setChannel(UpsMappingHelper.getByChannelCode(channelStr));
				}	
			} catch (SQLException e) {
				logger.error("Failed to map channel code: {} to UPS channel Id", channelStr, e);
			}
			
			String msg = JsonUtil.serialize(event);
			
			logger.info("Sending event to ups-outgoing-adapter: {}", msg);
			
			this.jmsTemplateToOutgoing.convertAndSend(msg);
		}
	}
	
    /**
     * Checks whether msisdn is subscriber in Music Suite
     * @param msisdn
     * @return
     */
    public boolean verifySubscriberByMsisdnAndServiceId(long msisdn, int serviceId) throws Exception {
    	ProfileExtension profileExtension = 
    			profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId);
    	
    	return profileExtension != null && profileExtension.getServicePackageId() != -1;
    }
    
    
	
}
