

   package com.example.employee_details.VerifyJwtToken;

import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.employee_details.GenerateJwtToken.jwtservice;
import com.example.employee_details.SecurityService.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private jwtservice service;
     
    @Autowired
    private ApplicationContext context;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
	



            String authHeader=request.getHeader("Authorization");
            String token=null;
            String employeename=null;

            if(authHeader !=null && authHeader.startsWith("Bearer ")){
                token=authHeader.substring(7);
                employeename=service.extractUsername(token);
            }
            if(employeename !=null && SecurityContextHolder.getContext().getAuthentication()==null){

                UserDetails userdetails=context.getBean(MyUserDetailsService.class).loadUserByUsername(employeename);

                if(service.validateToken(token,userdetails)){

                       UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(userdetails, null, userdetails.getAuthorities());

                       authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                       SecurityContextHolder.getContext().setAuthentication(authToken);
                }

            }

          filterChain.doFilter(request, response);
	}


}
