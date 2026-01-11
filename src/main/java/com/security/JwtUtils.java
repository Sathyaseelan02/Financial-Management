package com.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {
	
	// ACCESS TOKEN GENERATION

	private final String SECRET_KEY_STRING = "06a99f152268d0af55745e03c35f6c1c577203a13e37437a257cc2da54fc3dee";
	private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
	
	public String generateToken(String name) {
		return Jwts.builder().subject(name).claim("type", "access").issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(SECRET_KEY, Jwts.SIG.HS256)
				.compact();
	}

	public String extractname(String token) {
		return Jwts.parser().verifyWith(SECRET_KEY).build().parseSignedClaims(token).getPayload().getSubject();
	}

	// ACCESS TOKEN VALIDATION
	
	public boolean validateToken(String token, UserDetails userdetails) {
		return extractname(token).equals(userdetails.getUsername());
	}
	
	// REFRESH TOKEN GENERATION 
	
	public String generateRefreshToken(String name) {
		return Jwts.builder()
				.subject(name)
				.claim("type", "refresh")
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + 1000*60*60*24*7))
				.signWith(SECRET_KEY, Jwts.SIG.HS256)
				.compact();
	}

}
