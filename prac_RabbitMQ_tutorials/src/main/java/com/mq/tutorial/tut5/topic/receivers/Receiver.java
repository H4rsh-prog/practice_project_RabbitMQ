package com.mq.tutorial.tut5.topic.receivers;


import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitListener;


public class Receiver {
	@RabbitListener(queues = "#{queueToAll.name}")
	public void listenToQueueToAll(String in) {
		receive(in, "ALL_");
	}
	public static void receive(String in, String receiver_id) {
		System.out.println(" Receiver ["+receiver_id+"] Received '" + in + "' at "+new Date().toString());
	}
	public Receiver() {
		System.out.println("RECEIVER INIT");
	}
}