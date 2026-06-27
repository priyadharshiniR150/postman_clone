package com.postmanclone.postmanclone.SecurityConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.postmanclone.postmanclone.Jwt.JwtFilter;

@Configuration
public class Securityconfig {

	
    @Autowired
    private JwtFilter jwtFilter;
    
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


	  @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http)
	            throws Exception {
		  
		
		    
		  http
		    .csrf(csrf -> csrf.disable())
		    .formLogin(form -> form.disable())
		    .httpBasic(httpBasic -> httpBasic.disable())
		    .authorizeHttpRequests(auth -> auth
		            .requestMatchers("/api/auth/**").permitAll()
		            .requestMatchers("/api/collections/**").authenticated()
		            .requestMatchers("/requests/**").authenticated()
		            .requestMatchers("/history").authenticated()
		           
		            .anyRequest().authenticated())
		    .addFilterBefore(jwtFilter,
		            UsernamePasswordAuthenticationFilter.class);

		    return http.build();
		   
		   
	    }
	}
