package com.postmanclone.postmanclone.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.postmanclone.postmanclone.Entity.UserEntity;
import com.postmanclone.postmanclone.Jwt.Jwtutill;
import com.postmanclone.postmanclone.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class LoginService {
	
	
	@Autowired
	private UserRepository repo;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private Jwtutill util;
	
	public UserEntity register(UserEntity user) {

	    // email already exist check (optional but best)
	    if (repo.findByEmail(user.getEmail()).isPresent()) {
	        throw new RuntimeException("Email already exists");
	    }

	    // password encrypt
	    user.setPassword(passwordEncoder.encode(user.getPassword()));

	    return repo.save(user);
	}
	
	public String login(UserEntity user) {

        UserEntity dbUser = repo
                .findByEmail(user.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return util.generateToken(dbUser.getEmail());
    }

}
