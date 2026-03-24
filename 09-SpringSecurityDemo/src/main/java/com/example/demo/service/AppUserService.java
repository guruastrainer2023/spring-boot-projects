package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.db.AppUserRepository;
import com.example.demo.model.AppUser;

import jakarta.transaction.Transactional;

@Service
public class AppUserService implements UserDetailsService{
	
	
	
	
	@Autowired
	AppUserRepository repository;
	
	public AppUser addUser(AppUser user) {
		user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword())) ;
		AppUser user1=this.repository.save(user);
		return user1;
	}
	
	public AppUser findUser(String userName) {
		AppUser user=this.repository.findUserByUserName(userName);
		return user;
	}
	
	@Override
	@Transactional
	public UserDetails loadUserByUsername(String username) {
		AppUser user = repository.findUserByUserName(username);
		return new UserDetailsImpl().build(user);
	}

}
