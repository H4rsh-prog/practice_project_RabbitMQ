package com.mq.tutorial.tut5.topic;

import java.util.Date;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import jakarta.annotation.PostConstruct;

public class Sender {
	@Autowired
	private RabbitTemplate template;
	
	@Autowired
	private TopicExchange topic;
	
	@Value("${topic.message}")
	String message;
	
	@Value("${topic.route}")
	String routeKey;
		
	@PostConstruct
	public void Send() {
		this.template.convertAndSend(topic.getName(), routeKey, message);
		System.out.println(" [x] Sent '" + message + "' to 'Receiver {"+routeKey+"}' at "+new Date().toString());
	}

}
