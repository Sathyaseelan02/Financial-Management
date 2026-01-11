
package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.model.Validate;
import com.repository.ValidateRepository;


@Component
@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	ValidateRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
		
		Validate val = repo.findByName(name).orElseThrow(() -> new RuntimeException("User Not found"));
		
		return new User(
				val.getName(),
				val.getPassword(),
				 List.of(new SimpleGrantedAuthority("ROLE_"+val.getRole()))
				);
	}


}
