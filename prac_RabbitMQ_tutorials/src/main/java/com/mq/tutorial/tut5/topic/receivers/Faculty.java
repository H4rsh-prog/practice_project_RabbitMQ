package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Faculty{
	final String id = "FACULTY_";
	
	@RabbitListener(queues = "#{queueToFaculty.name}")
	public void listenToQueueToFaculty(String in) {
		Receiver.receive(in, id);
	}
	public Faculty() {
		System.out.println("FACULTY INIT");
	}
}
