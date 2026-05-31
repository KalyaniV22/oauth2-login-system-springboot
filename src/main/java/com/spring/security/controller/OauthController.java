package com.spring.security.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OauthController {
	
	
	@GetMapping("/registration")
	public ResponseEntity<String> Api(){
		return new ResponseEntity<>("AUTHENTICATED",HttpStatus.OK);
	}

	@GetMapping("/login")
	public ResponseEntity<String> Apiii(){
		return new ResponseEntity<>("OAUTH",HttpStatus.OK);
	}

}
