package com.unified.music.pricing.adapter;

import java.util.OptionalLong;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import javax.jms.Message;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.pricing.stepdown.UserStepdownRequest;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.common.jms.model.JsonResponse;
import com.unified.ups.common.jms.model.Parameter;
import com.unified.ups.common.jms.model.RequestBody;
import com.unified.ups.common.jms.model.RequestHeader;

@Component
public class UpsSubqueryAdapter{
	
	private ObjectMapper mapper = new ObjectMapper();
	
	@Autowired
	private JmsTemplate jmsTemplate;
	
    @Value("${req.address}")
    private String jmsDestination;
    
    @Value("${resp.address}")
    private String jmxListeningAddress;
    
    @Value("${resp.timeout:10000}")
    private Long jmxReceiveTimeoutInMs;
    
    @Value("${spring.activemq.broker-url}")
    private String activeMqBrokerUrl;
	
	public UpsSubqueryAdapter(JmsTemplate jmsTemplate) {
		this.jmsTemplate = jmsTemplate;
	}
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	public OptionalLong queryUserBalance(String refId, UserStepdownRequest userStepdownRequest) throws JsonProcessingException {
		JsonResponse response = query(refId, userStepdownRequest.getMsisdn());
		// Validations
		if(response != null && response.getHeader().getResultCode().equals("0")) {
			Long balance = Long.parseLong(response.getBody().getParams().getBalance());
			logger.info("balance: {}", balance);
			return OptionalLong.of(balance);
		} else {
			return OptionalLong.empty();
		}
	}
	
	public JsonResponse query(String refId, Long msisdn) throws JsonProcessingException {
		mapper.setSerializationInclusion(Include.NON_NULL);
        mapper.setSerializationInclusion(Include.NON_EMPTY);
        final String messageInfo = mapper.writeValueAsString(createJsonRequestObject(refId, msisdn));
        final AtomicReference<Message> message = new AtomicReference<>();
        String jmsCorrelationID = UUID.randomUUID().toString();
		logger.info("jmsCorrelationID: {}",jmsCorrelationID);
		logger.debug("jmsDestination: {}", jmsDestination);
		
		jmsTemplate.convertAndSend(jmsDestination, messageInfo, messagePostProcessor -> {
			messagePostProcessor.setJMSCorrelationID(jmsCorrelationID);
			message.set(messagePostProcessor);
			return messagePostProcessor;
		});
		logger.info("Sending message: {}", message);
		
		jmsTemplate.setReceiveTimeout(jmxReceiveTimeoutInMs);
		logger.info("Waiting for {} milliseconds, if 0 means blocking wait until response is given", jmsTemplate.getReceiveTimeout());
		String responseString = (String) jmsTemplate.receiveSelectedAndConvert(jmxListeningAddress, 
				"JMSCorrelationID = '" + jmsCorrelationID + "'");
		
		if(responseString != null) {
			JsonResponse response = mapper.readValue(responseString, JsonResponse.class); 
	    	logger.info("Response is : [{}]", response);	
	    	return response;
		}
		
		
		logger.info("Query balance failed!");
    	return null;
	}
	
	private JsonRequest createJsonRequestObject(String refId, Long msisdn) {
		RequestHeader header = new RequestHeader();
        header.setRefId(refId);
        header.setRequestId(UUID.randomUUID().toString());
        header.setMsid(String.valueOf(msisdn));
        header.setMsidType("MSISDN");
        header.setSubAction(323);
        header.setResponseQ(jmxListeningAddress);
        
        RequestBody body = new RequestBody();
        body.setParams(new Parameter());
        
        JsonRequest jsonRequest = new JsonRequest();
        jsonRequest.setHeader(header);
        jsonRequest.setBody(body);
        logger.info("Request: {}", jsonRequest);
        
        return jsonRequest;
	}
}
