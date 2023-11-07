package com.unified.music.ups.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.ups.model.MSRequest;
import com.unified.music.ups.model.mq.request.ReqActiveMq;
import com.unified.music.ups.model.mq.request.ReqActiveMqBody;
import com.unified.music.ups.model.mq.request.ReqActiveMqBodyParam;
import com.unified.music.ups.model.mq.request.ReqActiveMqHeader;
import com.unified.music.ups.model.mq.response.RespActiveMq;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/*
 * Note:
 * consider to break this class into a reusable class, inside a lib maybe?
 *
 * */
@RestController
@Api(value = "Operations to send charge")
public class MainController{

    private static Logger logger = LoggerFactory.getLogger(MainController.class);

    @Autowired
    private JmsTemplate jmsTemplate;

    @Autowired
    private ObjectMapper mapper;


    @Autowired
    private RestTemplate restTemplate;

    @Value("${req.address}")
    private String jmxDestination;

    @Value("${ms.url}")
    private String msUrl;    
    
    @Value("${performZeroCharge.toExternal.enabled:false}")
    private boolean performZeroChargeToExternalEnabled;
    
    @Value("${ms.callback.thread.count:5}")
    private int msCallbackThreadCount;
    
    private ScheduledExecutorService callbackExecutor;
    
    // for request header     
    @Value("${req.msidType}")
    private String msidType;
    @Value("${req.action}")
    private Integer action;
    @Value("${req.subaction}")
    private Integer subAction;
    @Value("${resp.address}")
    private String responseQ;
    @Value("${req.shortcode}")
    private String shortCode;
    
    @PostConstruct
    public void init(){
    	mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);
        
        this.callbackExecutor = Executors.newScheduledThreadPool(this.msCallbackThreadCount);
    }

    
    @ApiOperation(value = "Music Suite send charge endpoint", response = Boolean.class)
    @PostMapping(value = "/charge")
    public Boolean sendCharge(@RequestHeader("refId") String refId, @ModelAttribute MSRequest req) throws Exception {
        
    	MDC.put("msisdn", req.getMsisdn());
        MDC.put("referenceId", refId);
        
        logger.info("Receive charging request: refId: {}, req: {}", refId, req);
        
        ReqActiveMq reqActiveMq = new ReqActiveMq();
        
        
        // static parameters
        ReqActiveMqHeader reqActiveMqHeader = new ReqActiveMqHeader();
        reqActiveMqHeader.setAction(action);
        reqActiveMqHeader.setMsidType(msidType);
        reqActiveMqHeader.setSubAction(subAction);
        reqActiveMqHeader.setResponseQ(responseQ);        
        
        ReqActiveMqBodyParam reqActiveMqBodyParam = new ReqActiveMqBodyParam();
        reqActiveMqBodyParam.setShortCode(shortCode);
        
        ReqActiveMqBody reqActiveMqBody = new ReqActiveMqBody();
        reqActiveMqBody.setParam(reqActiveMqBodyParam);
        
    	// dynamic parameter    	
        reqActiveMqHeader.setRefId(refId);
        reqActiveMqHeader.setMsid(req.getMsisdn());
        reqActiveMqHeader.setRequestId(req.getRequestId());
        reqActiveMqHeader.setAction(Integer.parseInt(req.getActionCode()));
        reqActiveMqBody.getParam().setBillId(req.getBillId());
        reqActiveMqBody.getParam().setPrice(Integer.valueOf(req.getPrice()));
        reqActiveMqBody.getParam().setPriceDescription(req.getPriceDescription());
        reqActiveMqBody.getParam().setTax(req.getTax() != null ? Integer.parseInt( req.getTax() ): 0);
        
        reqActiveMqBody.getParam().getExtraParams().put("contentId", req.getItemId());
        reqActiveMqBody.getParam().getExtraParams().put("contentName", req.getItemDesc());
        
        reqActiveMqBody.getParam().getExtraParams().put("musicLabelName", 
        		req.getAdditionalData1() == null ? "NA": req.getAdditionalData1());
        reqActiveMqBody.getParam().getExtraParams().put("cpCode", 
        		req.getAdditionalData2() == null ? "NA": req.getAdditionalData2());
        reqActiveMqBody.getParam().getExtraParams().put("channelId",
        		req.getAdditionalData3() == null ? "NA": req.getAdditionalData3());
        reqActiveMqBody.getParam().getExtraParams().put("subType",
        		req.getAdditionalData4() == null ? "NA": req.getAdditionalData4());
        reqActiveMqBody.getParam().getExtraParams().put("gifteeMsisdn",
        		req.getAdditionalData5() == null ? "NA": req.getAdditionalData5());
        reqActiveMqBody.getParam().getExtraParams().put("isGlobalSchedule",
        		req.getAdditionalData6() == null ? "false": req.getAdditionalData6());
        reqActiveMqBody.getParam().getExtraParams().put("isOriginalPrice",
        		req.getAdditionalData7() == null ? "true": req.getAdditionalData7());
        
        if(req.getItemId() != null && !req.getItemId().isEmpty()){
        	reqActiveMqBody.getParam().getExtraParams().put("contentId-zain-kuwait", req.getItemId());
        }
        
        String cpCode = req.getAdditionalData2() ; 
        if(cpCode != null){
        	reqActiveMqBody.getParam().getExtraParams().put("cpCode-zain-kuwait", cpCode);
        }
        
        if((cpCode == null || cpCode.isEmpty()) && ("10130".equals(req.getActionCode()) || "10137".equals(req.getActionCode())) ){
        	// greeting
        	cpCode = "601999";  // default value expected by Zain Kuwait
        	reqActiveMqBody.getParam().getExtraParams().put("cpCode-zain-kuwait", cpCode);
        }else if(("10051".equals(req.getActionCode()) || "10071".equals(req.getActionCode())) // download & renewal 
        		&& "true".equals(req.getAdditionalData6())){
        	// Pray RBT
        	cpCode = "601601"; // default value expected by Zain Kuwait
        	reqActiveMqBody.getParam().getExtraParams().put("cpCode-zain-kuwait", cpCode);
        	reqActiveMqBody.getParam().getExtraParams().put("contentId-zain-kuwait", "PRAY");
        	reqActiveMqBody.getParam().getExtraParams().put("contentName-zain-kuwait", "PRAY");
        }else{
        	reqActiveMqBody.getParam().getExtraParams().put("contentName-zain-kuwait", req.getItemDesc());
        }
        
        
        String isOriginalPrice = req.getAdditionalData7();
        if("false".equalsIgnoreCase(isOriginalPrice)){
        	reqActiveMqBody.getParam().getExtraParams().put("specialCode-zain-kuwait", "9999"); // stepdown / smart charge required this
        }else{
        	reqActiveMqBody.getParam().getExtraParams().put("specialCode-zain-kuwait", req.getPrice());
        }
                      
        
        reqActiveMq.setBody(reqActiveMqBody);
        reqActiveMq.setHeader(reqActiveMqHeader);
        
        if(performZeroChargeToExternalEnabled || Integer.valueOf(req.getPrice()) > 0){
        	try {
                final String message = mapper.writeValueAsString(reqActiveMq);
                jmsTemplate.convertAndSend(jmxDestination, message);
                logger.info("Send to ActiveMQ: {}", message);
            } catch (Exception e) {
            	logger.error("Error while send to ActiveMQ.", e);
                return false;
            }
        }else{
        	logger.info("performZeroChargeToExternalEnabled NOT enabled and price is zero, skip external charging and callback with OK");
        	            
            this.callbackExecutor.schedule(new Runnable() {				
				@Override
				public void run() {
					try{
						Map<String, Object> params = new HashMap<>();
			        	
			        	String msisdn = req.getMsisdn();
			            params.put("msisdn", msisdn);            
			            
			            final HttpEntity<MultiValueMap<String, String>> multiValueMapHttpEntity = 
			            		constructHttpCallbackRequestFromReq(reqActiveMq); 
			            
			            final String s = restTemplate.postForObject(msUrl, multiValueMapHttpEntity, String.class, params);
			            logger.info("Request parameters: [{}], resultCode: [{}]", multiValueMapHttpEntity, s);
					}catch(Exception e){
						logger.info("Exception during charging callback.", e);
					}
				}
			}, 500, TimeUnit.MILLISECONDS);
        	
        }
        
        return true;
    }


    @JmsListener(destination = "${resp.address}", concurrency="${spring.activemq.jms-concurrency:5-10}")
    public void processMessage(String content) {
        logger.info("Incoming result from ActiveMQ :: [{}]",content);
        try {
            final RespActiveMq respActiveMq = mapper.readValue(content, RespActiveMq.class);
            
            String msisdn = respActiveMq.getRespActiveMqHeader().getMsid();
            
            Map<String, Object> params = new HashMap<>();
            params.put("msisdn", msisdn);            
            
            final HttpEntity<MultiValueMap<String, String>> multiValueMapHttpEntity = 
            		this.constructHttpCallbackRequestFromResp(respActiveMq);             
            
            final String s = restTemplate.postForObject(msUrl, multiValueMapHttpEntity, String.class, params);
            logger.info("Request parameters: [{}], resultCode: [{}]", multiValueMapHttpEntity, s);
            
            // TODO failed callback shall trigger refund at API
        } catch (IOException e) {
            logger.error("Error parsing content: {}", content, e);
        } catch (Exception e){
        	logger.error("Failed to callback to music-suite-api", e);
        }


    }
    
    private HttpEntity<MultiValueMap<String, String>> constructHttpCallbackRequestFromResp(RespActiveMq respActiveMq){
    	 
         HttpHeaders headers = new HttpHeaders();
         headers.set("referenceId", respActiveMq.getRespActiveMqHeader().getRefId());
         headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
         MultiValueMap<String, String> parameters = new LinkedMultiValueMap<>();
         parameters.add("transactionId", respActiveMq.getRespActiveMqHeader().getRequestId());
         parameters.add("billId", respActiveMq.getRespActiveMqBody().getRespActiveMqBodyParam().getBillId());
         parameters.add("errorCode", String.valueOf(respActiveMq.getRespActiveMqHeader().getResultCode()));
         parameters.add("errorDescription", respActiveMq.getRespActiveMqHeader().getResultDesc());
         
         final HttpEntity<MultiValueMap<String, String>> multiValueMapHttpEntity = new HttpEntity<>(parameters, headers);
         
         return multiValueMapHttpEntity;
    }
    
    
    private HttpEntity<MultiValueMap<String, String>> constructHttpCallbackRequestFromReq(ReqActiveMq reqActiveMq){
   	 
        HttpHeaders headers = new HttpHeaders();
        headers.set("referenceId", reqActiveMq.getHeader().getRefId());
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        MultiValueMap<String, String> parameters = new LinkedMultiValueMap<>();
        parameters.add("transactionId", reqActiveMq.getHeader().getRequestId());
        parameters.add("billId", reqActiveMq.getBody().getParam().getBillId());
        
        parameters.add("errorCode", "0");
        parameters.add("errorDescription", "success");
        
        final HttpEntity<MultiValueMap<String, String>> multiValueMapHttpEntity = new HttpEntity<>(parameters, headers);
        
        return multiValueMapHttpEntity;
   }

}
