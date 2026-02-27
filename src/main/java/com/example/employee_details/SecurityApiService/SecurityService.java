
package com.example.employee_details.SecurityApiService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.employee_details.GenerateJwtToken.jwtservice;
import com.example.employee_details.SecurityModel.Credentials;
import com.example.employee_details.SecurityRepo.SecurityRepository;





@Service
public class SecurityService {

    @Autowired
    private AuthenticationManager authmanager;

    @Autowired
    private jwtservice service;


    @Autowired
  private  SecurityRepository repo;

    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();

	public Credentials usersregister(Credentials user) {

        Credentials user1 =new Credentials();

        user1.setUsername(user.getUsername());
        user1.setPassword(encoder.encode(user.getPassword()));



         Credentials u=repo.save(user1);

         return  u;

	        
	}

	public String verify(Credentials users) {

        Authentication authentication = authmanager.authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(), users.getPassword()));

        if(authentication.isAuthenticated()){


            return service.generateToken(users.getUsername());
        }
        else{


        
        
            return "fail";
        }
        

		
	}



    
}
