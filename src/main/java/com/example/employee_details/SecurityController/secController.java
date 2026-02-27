
package com.example.employee_details.SecurityController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_details.SecurityApiService.SecurityService;


import com.example.employee_details.Responses.Response;
    import com.example.employee_details.SecurityModel.Credentials;
import com.example.employee_details.Responses.Response;




import jakarta.validation.Valid;








@RestController
public class secController{


    @Autowired
    private SecurityService service;

    


   @PostMapping("/register")
    public ResponseEntity<Object> usersregister(@Valid @RequestBody Credentials user){

        Credentials dto = service.usersregister(user);

         
           

        return Response.build("user registered successfully", HttpStatus.OK, dto);

    }

   @PostMapping("/login")
   public ResponseEntity<Object> loginuser(@RequestBody Credentials users){
       String token =service.verify(users);

       return Response.build("login successfull token generated",HttpStatus.OK,token);   
   }



    
}
