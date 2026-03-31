package com.example.demo.ui;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcomeapi")
public class WelcomeController {

		@GetMapping("/welcome")
		public String f1() {
			return "WELCOME";
		}
}
