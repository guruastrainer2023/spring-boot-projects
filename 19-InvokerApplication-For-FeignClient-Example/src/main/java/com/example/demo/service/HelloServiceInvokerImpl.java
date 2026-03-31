package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloServiceInvokerImpl {
	
	@Autowired
	HelloServiceInvokerInterface invoker;
	
	public String hello1() {
		return this.invoker.sayHello();
	}
	
	public String hello2(String name) {
		return this.invoker.sayHelloWithName(name);
	}
	
}
