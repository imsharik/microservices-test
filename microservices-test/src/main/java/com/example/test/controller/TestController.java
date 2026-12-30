package com.example.test.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {
	
	@GetMapping("/test/{str}")
	public ResponseEntity<String> testMe(@PathVariable String str) {
		return new ResponseEntity<>("Hello "+str, HttpStatus.OK);
		
	}

	@GetMapping("/testing")
	public ResponseEntity<String> testing() {
		return new ResponseEntity<>("Hello, testing only  ", HttpStatus.OK);
		
	}

}
