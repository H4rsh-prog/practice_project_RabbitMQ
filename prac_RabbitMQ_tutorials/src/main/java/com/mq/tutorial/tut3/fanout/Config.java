package com.mq.tutorial.tut3.fanout;


import org.springframework.amqp.core.AnonymousQueue;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("fanout")
@Configuration
public class Config {
	
	@Bean
	FanoutExchange fanoutExchange() {
		return new FanoutExchange("fanout", true, true);
	}

	@Profile("receiver")
	private static class receiverConfig {
		
		@Bean
		Queue queue() {
			return new AnonymousQueue();
		}
		
		@Bean
		Binding binding(FanoutExchange fanout, Queue queue) {
			return BindingBuilder.bind(queue).to(fanout);
		}
		
		@Bean
		Receiver receiver() {
			return new Receiver();
		}
	}
	
	@Profile("sender")
	@Bean
	Sender sender() {
		return new Sender();
	}
}