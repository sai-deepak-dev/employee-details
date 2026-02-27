package com.example.employee_details.Responses;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class Response {



    public static ResponseEntity<Object> build(String message,HttpStatus httpstatus,Object obj){

        Map<String,Object> respo=new LinkedHashMap<>();

        respo.put("status",httpstatus);
        respo.put("message",message);
        respo.put("data",obj);
     
        return new ResponseEntity<>(respo,httpstatus);
    }

    
}
