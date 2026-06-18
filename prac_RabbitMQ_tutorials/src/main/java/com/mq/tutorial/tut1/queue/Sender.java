package com.mq.tutorial.tut1.queue;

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
	
	@Scheduled(fixedDelay = 1000, initialDelay = 1000)
	public void send() {
		System.out.println("sending message");
		String message = "Hello World!";
		this.template.convertAndSend(queue.getName(), message);
		System.out.println(" [x] Sent '" + message + "' at "+new Date().toString());
	}

}
