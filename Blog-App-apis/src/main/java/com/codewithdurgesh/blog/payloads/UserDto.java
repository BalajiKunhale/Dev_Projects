package com.codewithdurgesh.blog.payloads;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	
	private int id ;
	
	@NotEmpty
	@Size(min=4, message="must be 4 characters !!")
    private String name ;	
	
	@Email(message="Email addr is not valid !!")
	private String email;
	
	@NotEmpty
	@Size(min=4,  max = 10, message="Password must be min 4 chars & max 10 chars !!")
	private String password;	

	
	@NotEmpty
	private String about;
	
	private Set <RoleDto> roles = new HashSet<>();

}
 