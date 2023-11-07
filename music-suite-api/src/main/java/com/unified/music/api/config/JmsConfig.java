package com.unified.music.api.config;

import java.util.Arrays;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.pool.PooledConnectionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.core.JmsTemplate;

@Configuration
public class JmsConfig {
	
	@Value("${ups.event.outgoing.adapter.queue:q_ups_out_adapter_request}")
    private String upsOutgoingQueueName;
	
    @Value("${spring.activemq.broker-url}")
    private String upsOutgoingAdapterUrl;
    
    @Value("${generic-template.adapter.queue}")
    private String genericTemplateQueueName;
    
    @Value("${generic-template.activemq.broker-url}")
    private String genericTemplateBrokerUrl;
    
    @Value("${spring.activemq.pool.max-connections:3}")
    private int jmsPoolConnectionCount;

	@Bean("upsOutgoingJmsTemplate")
	public JmsTemplate upsOutgoingJmsTemplate() {
		ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(upsOutgoingAdapterUrl);
    	connectionFactory.setTrustedPackages(Arrays.asList("com.unified.ups.outadapter"));
    	PooledConnectionFactory pooledConnectionFactory = new PooledConnectionFactory(connectionFactory); 
    	pooledConnectionFactory.setMaxConnections(jmsPoolConnectionCount);
    	JmsTemplate jmsTemplate = new JmsTemplate(pooledConnectionFactory);
    	jmsTemplate.setDefaultDestinationName(upsOutgoingQueueName);
		return jmsTemplate;
	}

	@Bean("genericTemplateJmsTemplate")
	public JmsTemplate genericTemplateJmsTemplate() {
		ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(genericTemplateBrokerUrl);
    	connectionFactory.setTrustedPackages(Arrays.asList("com.unified.template"));
    	PooledConnectionFactory pooledConnectionFactory = new PooledConnectionFactory(connectionFactory);
    	pooledConnectionFactory.setMaxConnections(jmsPoolConnectionCount);
    	JmsTemplate jmsTemplate = new JmsTemplate(pooledConnectionFactory);
    	jmsTemplate.setDefaultDestination(null);
    	jmsTemplate.setDefaultDestinationName(genericTemplateQueueName);
		return jmsTemplate;
	}
}
