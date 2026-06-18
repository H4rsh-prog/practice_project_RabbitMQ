package com.mq.tutorial.tut4.direct;


import org.springframework.amqp.core.AnonymousQueue;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("direct")
@Configuration
public class Config {
	
	@Bean
	DirectExchange directExchange() {
		return new DirectExchange("direct", true, true);
	}

	@Profile("receiver")
	private static class receiverConfig {
		
		@Bean
		Queue queueToReceiver1() {
			return new AnonymousQueue();
		}
		
		@Bean
		Queue queueToReceiver2() {
			return new AnonymousQueue();
		}
		
		@Bean
		Queue queueToReceiver3() {
			return new AnonymousQueue();
		}
		
		@Bean
		Binding bindingToReceiver1(DirectExchange direct, Queue queueToReceiver1) {
			return BindingBuilder.bind(queueToReceiver1).to(direct).with("r1");
		}
		
		@Bean
		Binding bindingToReceiver2(DirectExchange direct, Queue queueToReceiver2) {
			return BindingBuilder.bind(queueToReceiver2).to(direct).with("r2");
		}
		
		@Bean
		Binding bindingToReceiver3(DirectExchange direct, Queue queueToReceiver3) {
			return BindingBuilder.bind(queueToReceiver3).to(direct).with("r3");
		}

		@Profile("r1")
		@Bean
		Receiver1 r1() {
			System.out.println("RECEIVER 1 INIT");
			return new Receiver1();
		}

		@Profile("r2")
		@Bean
		Receiver2 r2() {
			System.out.println("RECEIVER 1 INIT");
			return new Receiver2();
		}

		@Profile("r3")
		@Bean
		Receiver3 r3() {
			System.out.println("RECEIVER 1 INIT");
			return new Receiver3();
		}
	}
	
	@Profile("sender")
	@Bean
	Sender sender() {
		System.out.println("SENDER INIT");
		return new Sender();
	}
}