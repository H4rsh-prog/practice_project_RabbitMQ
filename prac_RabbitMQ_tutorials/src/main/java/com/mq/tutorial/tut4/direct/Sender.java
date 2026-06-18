package com.mq.tutorial.tut4.direct;

import java.util.Date;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import jakarta.annotation.PostConstruct;

public class Sender {
	@Autowired
	private RabbitTemplate template;
	
	@Autowired
	private DirectExchange direct;
	
	@Value("${tut4.message}")
	String message;
	
	@Value("${tut4.route}")
	String routeKey;
		
	@PostConstruct
	public void Sender() {
		//DIRECT
		switch (routeKey) {
		case "r1":
		case "r2":
		case "r3":
			break;
		default:
			System.err.println("INVALID ROUTE-KEY : "+routeKey);
		}
		this.template.convertAndSend(direct.getName(), routeKey, message);
		System.out.println(" [x] Sent '" + message + "' to 'Receiver {"+routeKey+"}' at "+new Date().toString());
	}

}
