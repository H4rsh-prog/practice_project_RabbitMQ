package com.mq.tutorial.tut4.direct;


import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Receiver1 {
		
	@RabbitListener(queues = "#{queueToReceiver1.name}")
	public void receiveQueue(String in) {
		receive(in, 1);
	}
	
	public void receive(String in, int queue) {
		System.out.println(" Receiver ["+queue+"] Received '" + in + "' at "+new Date().toString());
	}
}
