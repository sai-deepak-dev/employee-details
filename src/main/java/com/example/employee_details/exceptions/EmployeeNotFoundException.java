package com.example.employee_details.exceptions;

public class EmployeeNotFoundException extends RuntimeException {


    public EmployeeNotFoundException(String message){
        super(message);
    }
    
}
