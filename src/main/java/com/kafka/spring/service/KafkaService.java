package com.kafka.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.kafka.spring.model.Course;

@Service
public class KafkaService {

	@Autowired
	private KafkaTemplate<String, Course> kafkaTemplate;
	
	public String sendMessage(Course course) {
		
		kafkaTemplate.send("course-topic", "course-key", course);
		
		return course + " sent to kafka server";
	}
	
}
