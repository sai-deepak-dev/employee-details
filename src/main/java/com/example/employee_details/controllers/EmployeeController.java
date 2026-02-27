package com.example.employee_details.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_details.Entity.Employee;
import com.example.employee_details.Responses.Response;
import com.example.employee_details.services.EmployeeService;





@RestController
@RequestMapping("/Employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;


@PostMapping("/add")
public ResponseEntity<Object> addEmployee(@RequestBody Employee emp){
     Employee e=service.addEmployee(emp);

     return Response.build("added", HttpStatus.OK,e);
}


@PutMapping("/update/{id}")
public ResponseEntity<Object> updateEmployee(@PathVariable Long id,@RequestBody Employee emp){
    Employee emp1=service.updateEmployee(id,emp);

    return Response.build("updated", HttpStatus.OK,emp1);
}


@GetMapping("/getbyid/{id}")
public ResponseEntity<Object> getbyid(@PathVariable Long id){
    Employee emp2=service.getbyid(id);
    return Response.build("fetched successfully", HttpStatus.OK, emp2);
}


@GetMapping("/getall")
public ResponseEntity<Object> getallEmployees(){
    List<Employee> emp3=service.getallEmployees();
    return Response.build("fetched successfully", HttpStatus.OK,emp3);
}
    

@DeleteMapping("/deleteId/{id}")
public ResponseEntity<Object> deletebyid(@PathVariable Long id){
    service.deletebyid(id);
    return Response.build("deleted successfully", HttpStatus.OK,null);

}
    
}
