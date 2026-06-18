package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class HistoryStudent extends Student{
	final String id = super.id + "HISTORY";
	
	@RabbitListener(queues = "#{queueToHistory.name}")
	public void listenToQueueToHistory(String in) {
		Receiver.receive(in, id);
	}
	@RabbitListener(queues = "#{queueToHistoryStudent.name}")
	public void listenToQueueToHistoryStudent(String in) {
		Receiver.receive(in, id);
	}
	public HistoryStudent() {
		System.out.println("HISTORY STUDENT INIT");
	}
}
