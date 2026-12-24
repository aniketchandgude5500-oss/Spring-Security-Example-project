
package com.SpringSecEx.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.SpringSecEx.model.Users;
import com.SpringSecEx.repo.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    @Autowired
    private JWTService jwtService;
    
    @Autowired
    AuthenticationManager authManager;

    private BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder(12);

    public Users register(Users user) {

        System.out.println("SERVICE METHOD CALLED");

        user.setPassword(encoder.encode(user.getPassword()));

        System.out.println("PASSWORD ENCODED");

        Users savedUser = repo.save(user);

        System.out.println("USER SAVED WITH ID: " + savedUser.getId());

        return savedUser;
    
    
    }

	public String verify(Users user) {
		
		Authentication authentication = 
				authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		
		if(authentication.isAuthenticated())
			return jwtService.generateToken(user.getUsername());
		
		else
		return "fail";
		
	}
}
