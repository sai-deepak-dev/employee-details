package com.example.employee_details.exceptions;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;



public class GlobalExceptionHandler {


  @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<?> Employeetnotfound(EmployeeNotFoundException exp){


        ZonedDateTime time=ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        String formattedtime=time.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm:ss a"));

        ExceptionEntity exc=new ExceptionEntity(formattedtime,exp.getMessage(),"Employee Not Found");

        return new ResponseEntity<>(exc, HttpStatus.NOT_FOUND);
    }
     
     @ExceptionHandler(MethodArgumentNotValidException.class)
       public ResponseEntity<?> methodargumentnotvalid(MethodArgumentNotValidException
         ex){
  
          Map<String,String> valid=new LinkedHashMap<>();                                       ex.getBindingResult().getFieldErrors().forEach(error-> valid.put(error. getField(),error.getDefaultMessage()));

        return new ResponseEntity<>(valid,HttpStatus.BAD_REQUEST);                                                                                                         }                                                                                                                                                                   


}
