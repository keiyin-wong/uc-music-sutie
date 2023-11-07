package com.unified.music.api.config;

import javax.jms.Queue;

import org.apache.activemq.command.ActiveMQQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JmsConfig {
	
	@Value("${ups.event.outgoing.adapter.queue:q_ups_out_adapter_request}")
    private String queueName;
	
	@Bean(name="queueToUpsOutgoingAdapter")
	public Queue queueToUpsEventNotification(){
		return new ActiveMQQueue(this.queueName);
	}

}
