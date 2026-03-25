package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/goodbye")
public class GoodByeController {

	@GetMapping("/api1")
	public String f1() {
		return "/Goodbye1";
	}

	@GetMapping("/api2")
	public String f2() {
		return "Goodbye2";
	}
	
	@GetMapping("/api3")
	public String f3() {
		return "Goodbye3";
	}
	@GetMapping("/api4")
	public String f4() {
		return "Goodbye4";
	}
}
