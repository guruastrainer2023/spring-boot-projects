package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/helloapi")
public class HelloController {
	
	@GetMapping("/hello1")
	public String f1() {
		return "Hello";
	}
	
	@PostMapping("/hello2/{nm}")
	public String f2(@PathVariable(name="nm")  String name) {
		return "Hello " + name.toUpperCase();
	}

}
