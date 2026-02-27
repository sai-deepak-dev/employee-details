package com.example.employee_details.Configuration;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.employee_details.SecurityService.MyUserDetailsService;
import com.example.employee_details.VerifyJwtToken.JwtFilter;

@Configuration
@EnableWebSecurity
public class config {
       

     @Autowired
     private JwtFilter jwtfilter;

    @Autowired
    private MyUserDetailsService userservice;

    @Bean
    public SecurityFilterChain filterchain(HttpSecurity http)throws Exception{
       


        http.csrf(custumizer-> custumizer.disable());
      http.authorizeHttpRequests(request -> request.requestMatchers("/register","/login").permitAll().anyRequest().      
              authenticated());
     // http.formLogin(Customizer.withDefaults());
      http.httpBasic(Customizer.withDefaults());
       http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
       http.addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);
      
          



        return http.build();



    }


        
		@Bean
        public AuthenticationProvider authprovider(){
            DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
            provider.setPasswordEncoder(new BCryptPasswordEncoder(13));
            provider.setUserDetailsService(userservice);



                     return provider;





    }


    @Bean
    public AuthenticationManager authmanager(AuthenticationConfiguration config) throws Exception{
         return config.getAuthenticationManager();
    }
    

    
}
    

