package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.db.AppUserRepository;
import com.example.demo.model.AppUser;

@Service
public class AppUserService implements UserDetailsService{

	@Autowired
	AppUserRepository repository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public AppUser addUser(AppUser appUser) {
		appUser.setPassword(this.passwordEncoder.encode(appUser.getPassword()));
		return this.repository.save(appUser);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		AppUser user = repository.findByUsername(username);
		return new UserDetailsImpl().build(user);
		
	}
	
	
	
	
}
