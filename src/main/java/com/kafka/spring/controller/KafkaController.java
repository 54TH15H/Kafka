package com.kafka.spring.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.spring.model.Course;
import com.kafka.spring.service.KafkaService;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

	private KafkaService service;
	
	public KafkaController(KafkaService service) {
		this.service = service;
	}
	
	@GetMapping("/getCourse")
	public ResponseEntity<String> getCourse() {

		return new ResponseEntity<>(service.getMessage(), HttpStatus.OK);
		
	}

}
