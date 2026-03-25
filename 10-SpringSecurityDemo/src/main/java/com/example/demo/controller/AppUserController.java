package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AppUser;
import com.example.demo.service.AppUserService;

@RestController
@RequestMapping("/appuserapi")
public class AppUserController {
	
	@Autowired
	AppUserService service;
	
	@PostMapping("/addUser")
	public AppUser f1(@RequestBody  AppUser appuser) {
		return this.service.addUser(appuser);
	}

}
