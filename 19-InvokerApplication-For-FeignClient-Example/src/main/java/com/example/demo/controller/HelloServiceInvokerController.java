package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.HelloServiceInvokerImpl;

@RestController
@RequestMapping("/")
public class HelloServiceInvokerController {
	
	@Autowired
	HelloServiceInvokerImpl impl;
	
	@GetMapping("/hello1")
	public String f1() {
		return this.impl.hello1();
	}
	
	@GetMapping("/hello2/{nm}")
	public String f2(@PathVariable(name="nm")  String name) {
		return this.impl.hello2(name);
	}
	
}
