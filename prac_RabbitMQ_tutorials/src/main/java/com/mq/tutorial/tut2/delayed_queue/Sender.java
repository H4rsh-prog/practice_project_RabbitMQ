package com.mq.tutorial.tut2.delayed_queue;

import java.util.Date;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

public class Sender {
	@Autowired
	private RabbitTemplate template;
	
	@Autowired
	private Queue queue;
	
	private int count = 0;
	
	@Scheduled(fixedDelay = 1000, initialDelay = 1000)
	public void send() {
		//FANOUT
		String message = "Message CTN :" + count++;
		this.template.convertAndSend(queue.getName(), message);
		System.out.println(" [x] Sent '" + message + "' at "+new Date().toString());
	}

}
