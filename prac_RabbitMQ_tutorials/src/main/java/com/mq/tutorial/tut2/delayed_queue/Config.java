package com.mq.tutorial.tut2.delayed_queue;


import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("delay-queue")
@Configuration
public class Config {
	@Bean
	Queue hello() {
		return QueueBuilder.durable("hello").quorum().build();
	}
	
	@Profile("receiver")
	@Bean
	Receiver receiver() {
		return new Receiver();
	}
	
	@Profile("sender")
	@Bean
	Sender sender() {
		return new Sender();
	}
}