package com.kafka.spring.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kafka.spring.model.Course;

@Service
public class KafkaService {
	
	private String message = null;
	
	@KafkaListener(topics = "course-topic", groupId = "course-group")
	public void consume(Course course) {
		
		message = course + " received from kafka server";
		
		System.out.println(message);
	}
	
	public String getMessage() {
		
		if(message == null) {
			return "no messages available!";
		}
		
		return message;
	}
	
}
