package com.mq.tutorial.tut2.delayed_queue;


import java.util.Date;

import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.util.StopWatch;

@RabbitListener(queues = "hello")
public class Receiver {
	@RabbitHandler
	public void receive(String in) {
		StopWatch stopwatch = new StopWatch();
		stopwatch.start();
		System.out.println(" Receiver [x] Received '" + in + "' at "+new Date().toString());
		doWork();
		stopwatch.stop();
		System.out.println(" Receiver [x] Done Processesing '" + in + "' at "+new Date().toString()+", Processed in "+stopwatch.getTotalTimeMillis()+"ms");
		
	}
	
	private void doWork() {
		int duration = (int) (Math.random()*(10000-500)+500);
		try {
			Thread.sleep(duration);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
