package com.example.employee_details.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_details.Entity.Employee;

import com.example.employee_details.exceptions.EmployeeNotFoundException;
import com.example.employee_details.repository.EmployeeRepo;

@Service
public class EmployeeService{

    @Autowired 
    private EmployeeRepo repo;

	public Employee addEmployee(Employee emp) {
		Employee employ=new Employee();
         employ.setName(emp.getName());
         employ.setRole(emp.getRole());
         employ.setSalary(emp.getSalary());
          

         return repo.save(employ);


	}

	public Employee updateEmployee(Long id, Employee emp) {
		
        Employee emp1=repo.findById(id).orElseThrow(() ->  new EmployeeNotFoundException("employee not found with id "+id));

        emp1.setName(emp.getName());
        emp1.setRole(emp.getRole());
        emp1.setSalary(emp.getSalary());

        return repo.save(emp1);


        


	}

	public Employee getbyid(Long id) {
		Employee emp2=repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException("employee not found"));
	
        return emp2;



    }

	public List<Employee> getallEmployees() {
		List<Employee> emp3=repo.findAll();

        if(emp3==null || emp3.isEmpty()){
            throw new EmployeeNotFoundException("Currently Empty");
         }
        return emp3;

	}

	public void deletebyid(Long id) {
	      Employee emp4=repo.findById(id).orElseThrow(() -> 
            new EmployeeNotFoundException("Employee not found"));

         repo.delete(emp4);




	}

	

	
	
    
}
