package com.mq.tutorial.tut3.fanout;

import java.util.Date;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

public class Sender {
	@Autowired
	private RabbitTemplate template;
	
	@Autowired
	private FanoutExchange fanout;
	
	private int count = 0;
	
	@Scheduled(fixedDelay = 1000, initialDelay = 1000)
	public void send() {
		//FANOUT
		String message = "Message CTN :" + count++;
		this.template.convertAndSend(fanout.getName(), "", message);
		System.out.println(" [x] Sent '" + message + "' to '{"+fanout+"}' at "+new Date().toString());
	}

}
