
package com.example.employee_details.SecurityRepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_details.SecurityModel.Credentials;
import com.example.employee_details.SecurityModel.Credentials;

@Repository

public interface SecurityRepository extends JpaRepository<Credentials,Long> {

	Credentials findByUsername(String username);



    
}
