package com.codewithdurgesh.blog.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.codewithdurgesh.blog.security.CustomUserDetailService;
import com.codewithdurgesh.blog.security.JwtAuthenticationEntryPoint;
import com.codewithdurgesh.blog.security.JwtAuthenticationFilter;


 
@Configuration
@EnableWebSecurity  
@EnableWebMvc
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
	
	public static final String[] PUBLIC_URLS = {
		    "/api/v1/auth/**",
		    "/v3/api-docs/**",
		    "/v2/api-docs",
		    "/swagger-resources/**",
		    "/swagger-ui/**",
		    "/swagger-ui.html",
		    "/webjars/**"
		};

	@Autowired
	private CustomUserDetailService customUserDetailService;
	
	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth	        		
	        		
	        	.requestMatchers(PUBLIC_URLS).permitAll()
	            .requestMatchers(HttpMethod.GET).permitAll()
	            .anyRequest().authenticated())
	        
	        .exceptionHandling(ex -> ex
	            .authenticationEntryPoint(this.jwtAuthenticationEntryPoint))
	       
	        .sessionManagement(session -> session
	            .sessionCreationPolicy(SessionCreationPolicy.STATELESS));

	    http.addFilterBefore(this.jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
	    http.authenticationProvider(daoAuthenticationProvider());

	    
	    return http.build();
	}
	
	
	
	
    // ✅ Password Encoder
	@Bean
	public PasswordEncoder passwordEncoder() {
	return new BCryptPasswordEncoder();
	}
	
	
    // ✅ AuthenticationManagerBean
	@Bean
	public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}
	
	
	
    // ✅ Authentication Provider (instead of configure())

	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
	     
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	     provider.setUserDetailsService(this.customUserDetailService);
	     provider.setPasswordEncoder (passwordEncoder());
	     return provider;
	}

	
	
	
}
