package com.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import com.model.RefreshToken;
import com.model.Validate;
import com.repository.AdminRepository;
import com.repository.RefreshTokenRepository;
import com.repository.ValidateRepository;
import com.security.JwtUtils;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ValidateService {

	@Autowired
	ValidateRepository repo;
	
	@Autowired
	BCryptPasswordEncoder bcrypt;
	
	@Autowired
	JwtUtils jwtutils;
	
	@Autowired
	AdminRepository adminRepo;
	
	
	@Autowired
	RefreshTokenRepository refreshrepo;
	
	public Validate signup(Validate validate) {
		validate.setPassword(bcrypt.encode(validate.getPassword()));
		return repo.save(validate);
	}

	public boolean signin(String name, String password) {
	    Validate validate = repo.findByName(name).orElseThrow(()-> new RuntimeException("User Not Found"));
	    
	    return bcrypt.matches(password, validate.getPassword());
	}
	
	// Generate access token
	public String Accesstoken(String name) {
		Validate validate = repo.findByName(name).orElseThrow(() -> new RuntimeException("User not found"));
        
		String token = jwtutils.generateToken(validate.getName());
		return token;
	
	}
	
	// Generate & Save Refresh token in DB
	
	public String SaveRefreshtoken(String name) {
		
		Validate validate = repo.findByName(name).orElseThrow(() -> new RuntimeException("User not found"));
		
		String refreshToken = jwtutils.generateRefreshToken(validate.getName());
		RefreshToken refreshtoken = new RefreshToken();

		refreshtoken.setExpirydate(LocalDateTime.now().plusDays(7));
		refreshtoken.setToken(refreshToken);
		refreshtoken.setValidate(validate);
		refreshtoken.setActive(true);

	       
      refreshrepo.save(refreshtoken);
      return refreshToken;
	}
    
	// Send Refresh token to HTTP Cookie
	   public void addcookies(String token,HttpServletResponse response) {
		   Cookie cookie = new Cookie("refreshToken",token);
		   cookie.setHttpOnly(true);
		   cookie.setSecure(false);
		   cookie.setPath("/auth/refresh");
		   cookie.setMaxAge(7 * 24 * 60 * 60);
		   
		   response.addCookie(cookie); 
	   
	   }
	   
	   // Extract token from HTTP cookie
	   public String extractCookie(HttpServletRequest request, String cookieName) {
		   if(request.getCookies() == null) {
			   return null;
		   }
		   for(Cookie cookie : request.getCookies()) {
			   if(cookie.getName().equals(cookieName)) {
				   return cookie.getValue();
			   }
		   }
		   return null;
		   
	   }
	   
	   public ResponseEntity<Map<String,String>> RefreshTokenRotation(HttpServletRequest request, HttpServletResponse response) {
		   
		  String refreshTokenvalue =  extractCookie(request,"refreshToken");
		  
		  if(refreshTokenvalue == null) {
			  return ResponseEntity.status(401).build();
		  }
		  
		  RefreshToken oldToken = refreshrepo.findByToken(refreshTokenvalue);
		  
		  if(oldToken.isActive() == false) {
			  return ResponseEntity.status(401).body(Map.of("Message ","It is not an Active"));
		  }
		  
		  if(oldToken.getExpirydate().isBefore(LocalDateTime.now())) {
			  return ResponseEntity.status(401).body(Map.of("Message ","Expired token"));
		  }
		  
		  // Deactivate old token
		  oldToken.setActive(false);
		  refreshrepo.save(oldToken);
		  
		  // Generate new refresh token
		  String newRefreshToken = jwtutils.generateRefreshToken(oldToken.getValidate().getName());
		  
			RefreshToken newRefreshtoken = new RefreshToken();

			newRefreshtoken.setExpirydate(LocalDateTime.now().plusDays(7));
			newRefreshtoken.setToken(newRefreshToken);
			newRefreshtoken.setValidate(oldToken.getValidate());

		       
	      refreshrepo.save(newRefreshtoken);
		  
	      // Update cookie
	      Cookie cookie = new Cookie("refreshToken",newRefreshToken);
	      cookie.setHttpOnly(true);
	      cookie.setSecure(false);
	      cookie.setPath("/auth/refresh");
	      cookie.setMaxAge(7 * 24 * 60 * 60);
		   
		   response.addCookie(cookie); 
		   
		   // Generate new access token
		   String newtoken = jwtutils.generateToken(oldToken.getValidate().getName());
		   return   ResponseEntity.ok(Map.of("Access token ",newtoken));
		   
	   }



	
}
