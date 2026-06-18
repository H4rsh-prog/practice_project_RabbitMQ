package com.mq.tutorial.tut5.topic.receivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class HistoryFaculty extends Faculty{
	final String id = super.id + "HISTORY";
	
	@RabbitListener(queues = "#{queueToHistory.name}")
	public void listenToQueueToHistory(String in) {
		Receiver.receive(in, id);
	}
	@RabbitListener(queues = "#{queueToHistoryFaculty.name}")
	public void listenToQueueToHistoryFaculty(String in) {
		Receiver.receive(in, id);
	}
	public HistoryFaculty() {
		System.out.println("SCIENCE FACULTY INIT");
	}
}
