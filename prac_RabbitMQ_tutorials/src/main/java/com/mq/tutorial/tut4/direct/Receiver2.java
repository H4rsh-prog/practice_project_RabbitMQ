package com.mq.tutorial.tut4.direct;


import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Receiver2 {
	
	
	@RabbitListener(queues = "#{queueToReceiver2.name}")
	public void receiveQueue(String in) {
		receive(in, 2);
	}
	
	public void receive(String in, int queue) {
		System.out.println(" Receiver ["+queue+"] Received '" + in + "' at "+new Date().toString());
	}
}
