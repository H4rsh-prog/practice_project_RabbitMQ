package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class ScienceStudent extends Student{
	final String id = super.id + "SCIENCE";
	
	@RabbitListener(queues = "#{queueToScience.name}")
	public void listenToQueueToScience(String in) {
		Receiver.receive(in, id);
	}
	@RabbitListener(queues = "#{queueToScienceStudent.name}")
	public void listenToQueueToScienceStudent(String in) {
		Receiver.receive(in, id);
	}
	public ScienceStudent() {
		System.out.println("SCIENCE STUDENT INIT");
	}
}
