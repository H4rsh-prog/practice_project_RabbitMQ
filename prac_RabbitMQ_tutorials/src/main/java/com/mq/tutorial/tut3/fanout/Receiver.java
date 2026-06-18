package com.mq.tutorial.tut3.fanout;


import java.util.Date;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;

public class Receiver {
	
	@Autowired(required = false) private Queue queue;
	
	@RabbitListener(queues = "#{queue.name}")
	public void receiveQueue(String in) {
		receive(in, (queue!=null)?queue.getName():"unknown");
	}
	
	public void receive(String in, String queue) {
		System.out.println(" Receiver ["+queue+"] Received '" + in + "' at "+new Date().toString());
		
	}
}
