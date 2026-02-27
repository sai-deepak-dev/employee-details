package com.example.employee_details.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_details.Entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long>  {
    
}
