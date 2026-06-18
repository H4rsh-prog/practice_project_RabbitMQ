package com.mq.tutorial.tut4.direct;


import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Receiver3 {
	
	
	@RabbitListener(queues = "#{queueToReceiver3.name}")
	public void receiveQueue(String in) {
		receive(in, 3);
	}
	
	public void receive(String in, int queue) {
		System.out.println(" Receiver ["+queue+"] Received '" + in + "' at "+new Date().toString());
	}
}
