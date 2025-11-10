package com.codewithdurgesh.blog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.codewithdurgesh.blog.config.SecurityConfig;
import com.codewithdurgesh.blog.exceptions.ApiException;
import com.codewithdurgesh.blog.payloads.JwtAuthRequest;
import com.codewithdurgesh.blog.payloads.JwtAuthResponse;
import com.codewithdurgesh.blog.payloads.UserDto;
import com.codewithdurgesh.blog.security.JwtAuthenticationFilter;
import com.codewithdurgesh.blog.security.JwtTokenHelper;
import com.codewithdurgesh.blog.services.UserService;


@RestController
@RequestMapping("/api/v1/auth/") 
public class AuthController {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final SecurityConfig securityConfig;
	
	
	@Autowired
	private JwtTokenHelper jwtTokenHelper;
	
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserService userService;

    AuthController(SecurityConfig securityConfig, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.securityConfig = securityConfig;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }
	
    
     // 🔑 Login API
    
	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> createToken(
	@RequestBody JwtAuthRequest request
     ) throws Exception

	{
		this.authenticate( request.getUsername(),request.getPassword());
		
	    UserDetails userDetails =	this.userDetailsService.loadUserByUsername(request.getUsername());
		
		String token = this.jwtTokenHelper.generateToken(userDetails);
		
		JwtAuthResponse response= new JwtAuthResponse();
		response.setToken(token);
		return new ResponseEntity<JwtAuthResponse>(response,HttpStatus.OK);
		
		
    }
	
	private void authenticate(String username, String password)  throws Exception {
		
		UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(username,password );
		
		try {
		    	this.authenticationManager.authenticate(authenticationToken);
	
		} catch (BadCredentialsException e) {
			System.out.println("Invalid Detials !!");
			throw new ApiException("Invalid username or password !!!");
		} catch (DisabledException e) {
            throw new ApiException("User account is disabled !!!");
        
	    }		
		
	}
	
	// 📝 Register  new user API
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> registerUser (@RequestBody UserDto userDto) {
	    UserDto registeredUser = this.userService.registerNewUser(userDto);
	        return new ResponseEntity<UserDto>(registeredUser, HttpStatus.CREATED);
	}

}
	
	
