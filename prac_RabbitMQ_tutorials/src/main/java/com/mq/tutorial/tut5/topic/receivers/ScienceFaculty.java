package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class ScienceFaculty extends Faculty{
	final String id = super.id + "SCIENCE";
	
	@RabbitListener(queues = "#{queueToScience.name}")
	public void listenToQueueToScience(String in) {
		Receiver.receive(in, id);
	}
	@RabbitListener(queues = "#{queueToScienceFaculty.name}")
	public void listenToQueueToScienceFaculty(String in) {
		Receiver.receive(in, id);
	}
	public ScienceFaculty() {
		System.out.println("SCIENCE FACULTY INIT");
	}
}
