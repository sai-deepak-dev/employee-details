Employee Details API
A Spring Boot application that manages employee details with JWT-based authentication.
Features
User registration and login
Password encryption using BCrypt
JWT token generation and validation
Secure REST API endpoints
Stateless session management
Technologies Used
Java 21
Spring Boot 3
Spring Security
Hibernate / JPA
H2 / MySQL (your choice)
Maven
Getting Started
Clone the repository


git clone https://github.com/sai-deepak-dev/employee-details.git
cd employee-details
Update application.properties with your database credentials.
Build and run the project
Bash

mvn clean install
mvn spring-boot:run
Access APIs using Postman or curl:
Register:


POST /register
Body: { "username": "yourname", "password": "yourpassword" }
Login:


POST /login
Body: { "username": "yourname", "password": "yourpassword" }
Response: JWT token
Secure endpoint example (requires token in Authorization header):


GET /employees
Header: Authorization: Bearer <token>
Notes
Passwords are encrypted using BCrypt.
JWT tokens expire after 4 hours 30 minutes.
The project uses stateless authentication.
License
This project is open-source and available under the MIT License.
