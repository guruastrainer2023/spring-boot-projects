package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.db.AppUserRepository;
import com.example.demo.dto.LoginResponse;
import com.example.demo.model.AppUser;
import com.example.demo.service.AppUserService;
import com.example.demo.service.JwtService;
import com.example.demo.service.UserDetailsImpl;

@RestController
@RequestMapping("/loginapi")
public class LoginController {
	
	 @Autowired
	  AuthenticationManager authenticationManager;

	  @Autowired
	  AppUserRepository userRepository;
	
	@Autowired
	  JwtService jwtService;
	
	@Autowired
	AppUserService appUserService;
	
	

	
	
/*	@GetMapping("/login")
	public ResponseEntity<?> f1(@RequestBody AppUser user) {
		return this.service.authenticateUser(user);
	}
	*/
	
	@GetMapping("/login")
	  public ResponseEntity<?> authenticateUser(@RequestBody AppUser appuser) {
		System.out.println(appuser);
		System.out.println("aaa");
	    Authentication authentication = authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(appuser.getUserName(), appuser.getPassword()));
        System.out.println("authentication success"); 
	    SecurityContextHolder.getContext().setAuthentication(authentication);
	    String jwt = jwtService.generateToken(this.appUserService.loadUserByUsername(appuser.getUserName()));
	    System.out.println(jwt);
	    UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();    
	    List<String> roles = userDetails.getAuthorities().stream()
	        .map(item -> item.getAuthority())
	        .collect(Collectors.toList());
	    
	    LoginResponse response=new LoginResponse(appuser.getUserName(), appuser.getPassword(), jwt);
	    

	    return ResponseEntity.ok(response);
	  }
}
