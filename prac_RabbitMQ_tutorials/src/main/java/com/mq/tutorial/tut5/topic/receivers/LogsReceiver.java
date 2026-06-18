package com.mq.tutorial.tut5.topic.receivers;

import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class LogsReceiver{
	@RabbitListener(queues = "#{queueToLogs.name}")
	public void listenToQueueToLogs(String in) {
		this.receive(in, "LOGS_");
	}
	public void receive(String in, String receiver_id) {
		System.out.println(" LOG-ENTRY Received '" + in + "' at "+new Date().toString());
	}
	public LogsReceiver() {
		System.out.println("LOGS INIT");
	}
}
