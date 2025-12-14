package com.CN.FitFusion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.JwtRequest;
import com.CN.FitFusion.dto.JwtResponse;
import com.CN.FitFusion.jwt.JwtAuthenticationHelper;

@Service
public class AuthService {
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	UserDetailsService userDetailsService;
	
	@Autowired
	JwtAuthenticationHelper jwtAuthenticationHelper;

	public JwtResponse login(JwtRequest jwtRequest) {
		
		this.doAthenticate(jwtRequest.getUsername(),jwtRequest.getPassword());
		
		UserDetails userDetails = userDetailsService.loadUserByUsername(jwtRequest.getUsername());
		
		String token = jwtAuthenticationHelper.generateToken(userDetails);
		
		JwtResponse response = JwtResponse.builder().jwtToken(token).build();
		return response;
	}

	private void doAthenticate(String username, String password) {
		
		UsernamePasswordAuthenticationToken userToken = new UsernamePasswordAuthenticationToken(username, password);
		
		try {
			
			authenticationManager.authenticate(userToken);
			
		} catch (BadCredentialsException e) {

			throw new BadCredentialsException("Invalid Username or Password");
		}
		
	}
	
	
	

}
