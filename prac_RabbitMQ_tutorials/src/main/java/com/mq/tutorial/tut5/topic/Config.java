package com.mq.tutorial.tut5.topic;


import org.springframework.amqp.core.AnonymousQueue;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.mq.tutorial.tut5.topic.receivers.Faculty;
import com.mq.tutorial.tut5.topic.receivers.HistoryFaculty;
import com.mq.tutorial.tut5.topic.receivers.HistoryStudent;
import com.mq.tutorial.tut5.topic.receivers.LogsReceiver;
import com.mq.tutorial.tut5.topic.receivers.Receiver;
import com.mq.tutorial.tut5.topic.receivers.ScienceFaculty;
import com.mq.tutorial.tut5.topic.receivers.ScienceStudent;
import com.mq.tutorial.tut5.topic.receivers.Student;

@Profile("topic")
@Configuration
public class Config {
	static {
		System.out.println("CONFIG LOADED");
	}
	
	@Bean
	TopicExchange topicExchange() {
		return new TopicExchange("topic", true, true);
	}

	@Profile("receiver")
	@Configuration
	public static class receiverConfig {
		static {
			System.out.println("RECEIVER CONFIG LOADED");
		}
		@Profile({"student", "faculty", "history", "science"})
		@Configuration
		public static class schoolConfig {
			static {
				System.out.println("SCHOOL CONFIG LOADED");
			}
			@Profile("student")
			@Configuration
			public static class schoolStudentsConfig {
				@Bean
				Queue queueToStudent() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToAllStudent(TopicExchange topic, Queue queueToStudent) {
					return BindingBuilder.bind(queueToStudent).to(topic).with("school.all.student");
				}
				@Bean
				Student student() {
					return new Student();
				}
			}
			@Profile("faculty")
			@Configuration
			public static class schoolFacultyConfig {
				@Bean
				Queue queueToFaculty() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToAllFaculty(TopicExchange topic, Queue queueToFaculty) {
					return BindingBuilder.bind(queueToFaculty).to(topic).with("school.all.faculty");
				}
				@Bean
				Faculty faculty() {
					return new Faculty();
				}
			}
			@Profile("history")
			@Configuration
			public static class schoolHistoryConfig {
				@Bean
				Queue queueToHistory() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToAllHistory(TopicExchange topic, Queue queueToHistory) {
					return BindingBuilder.bind(queueToHistory).to(topic).with("school.history");
				}
			}
			@Profile("science")
			@Configuration
			public static class schoolScienceConfig {
				@Bean
				Queue queueToScience() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToAllScience(TopicExchange topic, Queue queueToScience) {
					return BindingBuilder.bind(queueToScience).to(topic).with("school.science");
				}
			}
			@Profile("student & history")
			@Configuration
			public static class schooHistoryStudentConfig {
				@Bean
				Queue queueToHistoryStudent() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToHistoryStudent(TopicExchange topic, Queue queueToHistoryStudent) {
					return BindingBuilder.bind(queueToHistoryStudent).to(topic).with("school.history.student");
				}
				@Bean
				HistoryStudent historyStudent() {
					return new HistoryStudent();
				}
			}
			@Profile("student & science")
			@Configuration
			public static class schoolScienceStudentConfig {
				@Bean
				Queue queueToScienceStudent() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToScienceStudent(TopicExchange topic, Queue queueToScienceStudent) {
					return BindingBuilder.bind(queueToScienceStudent).to(topic).with("school.science.student");
				}
				@Bean
				ScienceStudent scienceStudent() {
					return new ScienceStudent();
				}
			}
			@Profile("faculty & history")
			@Configuration
			public static class schooHistoryFacultyConfig {
				@Bean
				Queue queueToHistoryFaculty() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToHistoryFaculty(TopicExchange topic, Queue queueToHistoryFaculty) {
					return BindingBuilder.bind(queueToHistoryFaculty).to(topic).with("school.history.faculty");
				}
				@Bean
				HistoryFaculty historyFaculty() {
					return new HistoryFaculty();
				}
			}
			@Profile("faculty & science")
			@Configuration
			public static class schoolScienceFacultyConfig {
				@Bean
				Queue queueToScienceFaculty() {
					return new AnonymousQueue();
				}
				@Bean
				Binding routeToScienceFaculty(TopicExchange topic, Queue queueToScienceFaculty) {
					return BindingBuilder.bind(queueToScienceFaculty).to(topic).with("school.science.faculty");
				}
				@Bean
				ScienceFaculty scienceFaculty() {
					return new ScienceFaculty();
				}
			}
		}
		@Profile("logs")
		@Configuration
		public static class schoolLogsConfig {
			@Bean
			Queue queueToLogs() {
				return new AnonymousQueue();
			}
			@Bean
			Binding routeToLogs(TopicExchange topic, Queue queueToLogs) {
				return BindingBuilder.bind(queueToLogs).to(topic).with("#");
			}
			@Bean
			LogsReceiver logsReceiver() {
				return new LogsReceiver();
			}
		}
		@Bean
		Queue queueToAll() {
			return new AnonymousQueue();
		}
		@Bean
		Binding routeToAll(TopicExchange topic, Queue queueToAll) {
			return BindingBuilder.bind(queueToAll).to(topic).with("school");
		}
		@Bean
		Receiver receiver() {
			return new Receiver();
		}
	}
	
	@Profile("sender")
	@Bean
	Sender sender() {
		System.out.println("SENDER INIT");
		return new Sender();
	}
}