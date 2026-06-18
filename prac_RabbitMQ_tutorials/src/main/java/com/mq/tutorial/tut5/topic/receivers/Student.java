package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Student{
	final String id = "STUDENT_";
	
	@RabbitListener(queues = "#{queueToStudent.name}")
	public void listenToQueueToStudent(String in) {
		Receiver.receive(in, id);
	}
	public Student() {
		System.out.println("STUDENT INIT");
	}
}
