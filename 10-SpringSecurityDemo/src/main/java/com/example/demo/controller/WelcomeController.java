package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class WelcomeController {
	
	@GetMapping("/api1")
	public String f1() {
		return "Welcome1";
	}

	@GetMapping("/api2")
	public String f2() {
		return "Welcome2";
	}
	
	@GetMapping("/api3")
	public String f3() {
		return "Welcome3";
	}
	@GetMapping("/api4")
	public String f4() {
		return "Welcome4";
	}
}
