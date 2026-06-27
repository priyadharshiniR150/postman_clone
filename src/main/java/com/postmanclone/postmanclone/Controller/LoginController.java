package com.postmanclone.postmanclone.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.postmanclone.postmanclone.Entity.UserEntity;
import com.postmanclone.postmanclone.Repository.UserRepository;
import com.postmanclone.postmanclone.Service.LoginService;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
	
	
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private LoginService service;
	
	@PostMapping("/register")
	public UserEntity register(@RequestBody UserEntity user) {
	    return service.register(user);
	}	
	
	@PostMapping("/login")
	 public String login(@RequestBody UserEntity user) {

	        return service.login(user);
	    }
	

}
