package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	AppUserService userService;

	@PostMapping("/addUser")
	public AppUser f1(@RequestBody   AppUser user) {
		System.out.println("f1 in appuser controller");
		AppUser user1=this.userService.addUser(user);
		return user1;
	}
	
	@GetMapping("/findUser/{username}")
	public AppUser f2(@PathVariable String username) {
		return this.userService.findUser(username);
		
	}
}
