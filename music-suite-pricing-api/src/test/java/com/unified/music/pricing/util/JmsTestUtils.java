package com.unified.music.pricing.util;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

import javax.jms.Message;

import org.awaitility.Awaitility;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.pricing.ActiveMQSetupConfig;
import com.unified.music.pricing.adapter.UpsSubqueryAdapter;
import com.unified.ups.common.jms.model.JsonResponse;
import com.unified.ups.common.jms.model.Parameter;
import com.unified.ups.common.jms.model.ResponseBody;
import com.unified.ups.common.jms.model.ResponseHeader;

public class JmsTestUtils {
	
	private static Logger logger = LoggerFactory.getLogger(ActiveMQSetupConfig.class);
	
	private static UpsSubqueryAdapter queryBalanceAdapter = ActiveMQSetupConfig.getQueryBalanceAdapter();
	
	static ObjectMapper mapper = new ObjectMapper();
	
	private static JmsTemplate jmsTemplate = ActiveMQSetupConfig.getJmsTemplate();
	private static String jmxListeningAddress = ActiveMQSetupConfig.getJmxListeningAddress();
	
	private static Long dummyMsisdn = 60120000004L;
	private static int dummyAction = 51;
	private static int dummySubAction = 323;
	private static String dummyMsidType = "MSISDN";
	private static String dummyResultCode = "0";
	private static String dummyResultDesc = "SUCCESS";
	private static String dummyBalance = String.valueOf(Integer.MAX_VALUE);
	
	private JmsTestUtils() {
	}

	public static void scheduledResponseBeforeQueryUserBalance(String refId, JsonResponse customResponse) throws JsonProcessingException{
		
		Thread t1 = new Thread() {
			public void run (){
				Awaitility.await().pollInterval(Duration.ofSeconds(1)).until(waitingForResponse());
				
				try {
					
					String jmsCorrelationID = (String) ReflectionTestUtils.getField(queryBalanceAdapter, "jmsCorrelationID");
					logger.info("jmsCorrelationID reflected: {}", jmsCorrelationID);
					
					String messageInfo = mapper.writeValueAsString(customResponse);
					
					final AtomicReference<Message> message = new AtomicReference<>();
					final String jmsCorrelationIDFinal = jmsCorrelationID;
					jmsTemplate.convertAndSend(jmxListeningAddress, messageInfo, messagePostProcessor -> {
						messagePostProcessor.setJMSCorrelationID(jmsCorrelationIDFinal);
						message.set(messagePostProcessor);
						return messagePostProcessor;
					});
					logger.info("message by test: {}", message);
					
				} catch (JsonProcessingException e) {
					logger.error("Error at test: {}",e);
				}
			}
		};
		t1.start();
	}
	
	public static void scheduledDummySuccessResponseBeforeQueryUserBalance(String refId, String balance) throws JsonProcessingException{
		scheduledResponseBeforeQueryUserBalance(refId, createDummySuccessJmsResponse(refId, balance));
	}

	private static JsonResponse createDummySuccessJmsResponse(String refId, String balance) {
		JsonResponse response = new JsonResponse();
		ResponseHeader header = new ResponseHeader();
		ResponseBody body = new ResponseBody();
		Parameter params = new Parameter();
		
        params.setBalance(balance);
        params.setSubStatus(1);
        body.setParams(params);
        
        header.setRefId(refId);
        header.setRequestId(UUID.randomUUID().toString());
        header.setMsid(String.valueOf(dummyMsisdn));
        header.setMsidType(dummyMsidType);
        header.setSubAction(dummySubAction);
        header.setAction(dummyAction);
        header.setResultCode(dummyResultCode);
        header.setResultDesc(dummyResultDesc);
        
		response.setHeader(header);
		response.setBody(body);
		
		return response;
	}
	
	private static Callable<Boolean> waitingForResponse(){
		return new Callable<Boolean>() {

			@Override
			public Boolean call() throws Exception {
				final String jmsCorrelationID = (String) ReflectionTestUtils.getField(queryBalanceAdapter, "jmsCorrelationID");
				logger.info("jmsCorrelationID in callable:{}", jmsCorrelationID);
				if(jmsCorrelationID != null && !jmsCorrelationID.isEmpty()) {
					
					logger.info("jmsCorrelationID reflected: {}", jmsCorrelationID);
					return true;
				}
				return false;
			}
		};
	}

	public static ObjectMapper getMapper() {
		return mapper;
	}

	public static Long getDummyMsisdn() {
		return dummyMsisdn;
	}

	public static int getDummyAction() {
		return dummyAction;
	}

	public static int getDummySubAction() {
		return dummySubAction;
	}

	public static String getDummyMsidType() {
		return dummyMsidType;
	}

	public static String getDummyResultCode() {
		return dummyResultCode;
	}

	public static String getDummyResultDesc() {
		return dummyResultDesc;
	}

	public static String getDummyBalance() {
		return dummyBalance;
	}
}
