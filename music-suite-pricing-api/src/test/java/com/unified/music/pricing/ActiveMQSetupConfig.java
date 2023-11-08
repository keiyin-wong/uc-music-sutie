package com.unified.music.pricing;

import javax.jms.ConnectionFactory;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import org.springframework.test.util.ReflectionTestUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.pricing.adapter.UpsSubqueryAdapter;

public class ActiveMQSetupConfig {
	
	private static Logger logger = LoggerFactory.getLogger(ActiveMQSetupConfig.class);
	
	static ObjectMapper mapper = new ObjectMapper();
	
	private static JmsTemplate jmsTemplate;
	
	private static UpsSubqueryAdapter queryBalanceAdapter;
	
	private static String jmsDestination = "ups_request";
	private static String jmxListeningAddress = "ups_response";
	private static Long jmxReceiveTimeoutInMs = 2000L;
	
	static {
		ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("vm://localhost?broker.persistent=false");
		jmsTemplate = new JmsTemplate(connectionFactory);
		queryBalanceAdapter = new UpsSubqueryAdapter(jmsTemplate);
		ReflectionTestUtils.setField(queryBalanceAdapter, "jmsDestination", jmsDestination);
		ReflectionTestUtils.setField(queryBalanceAdapter, "jmxListeningAddress", jmxListeningAddress);
		ReflectionTestUtils.setField(queryBalanceAdapter, "jmxReceiveTimeoutInMs", jmxReceiveTimeoutInMs);
	}
	public static String getJmsDestination() {
		return jmsDestination;
	}

	public static String getJmxListeningAddress() {
		return jmxListeningAddress;
	}

	public static JmsTemplate getJmsTemplate() {
		return jmsTemplate;
	}
	
	public static UpsSubqueryAdapter getQueryBalanceAdapter() {
		return queryBalanceAdapter;
	}
}
