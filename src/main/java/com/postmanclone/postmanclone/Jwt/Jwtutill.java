
package com.postmanclone.postmanclone.Jwt;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class Jwtutill {

	private static final String SECRET="mysecretkeywaspersonalpersonal123";
	private static final long EXPIRATION = 1000 * 60 * 60 * 24;
	
	
	private Key getKey() {
		
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}
	
	public String generateToken(String email) {
		
		return Jwts.builder()
				.setSubject(email)
		        .setIssuedAt(new Date())
		        .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION))
		        .signWith(getKey(), SignatureAlgorithm.HS256)
		        .compact();
		     	
	}
	
	
	
	public boolean validateToken(String token) {

	    try {

	        Jwts.parserBuilder()
	                .setSigningKey(getKey())
	                .build()
	                .parseClaimsJws(token);

	        return true;
	    }

	    catch(Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
public String extractEmail(String token) {
		
		return Jwts.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
				
	}

	
	
	
	
}
