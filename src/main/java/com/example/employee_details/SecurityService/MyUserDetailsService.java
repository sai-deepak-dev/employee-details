package com.example.employee_details.SecurityService;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.employee_details.SecurityModel.Credentials;
import com.example.employee_details.SecurityModel.MyUserDetails;

import com.example.employee_details.SecurityRepo.SecurityRepository;


@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    SecurityRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Credentials user = repo.findByUsername(username);

             if(user ==null ){
                 throw new UsernameNotFoundException("user not found");
             }

		
		return new MyUserDetails(user);

	}



    
}
