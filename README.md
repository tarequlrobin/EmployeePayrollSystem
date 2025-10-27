# Employee Payroll System (Spring Boot Microservices)

A simple **microservices-based Employee Payroll System** built using **Spring Boot 3.5.7**.  
This project demonstrates clean REST API design, inter-service communication, event-driven architecture, and integration with Spring Data JPA.

---

## Features

- **Employee Service (Port: 8080)**
  - Manage employees (CRUD)
  - Publishes `EmployeeCreatedEvent` when a new employee is created
  - Automatically triggers Salary creation in the Salary Service via REST call or event fallback

- **Salary Service (Port: 8081)**
  - Creates and retrieves salary records
  - Ensures idempotent salary creation per employee
  - Returns salary information to the Employee Service

- **Event-driven architecture**
  - `ApplicationEventPublisher` & `@EventListener` used for decoupled async communication

- **Technologies Used**
  - Spring Boot 3.5.7
  - Spring Web, Validation, Spring Data JPA
  - H2 / PostgreSQL (configurable)
  - RestTemplate (inter-service communication)
  - Lombok, Jakarta Validation
  - Maven

---

## Project Structure

EmployeePayrollSystem/
├── employee-service/
│ ├── src/main/java/com/tryneweveryweek/employeeservice/
│ ├── pom.xml
│ └── application.properties
│
└── salary-service/
├── src/main/java/com/tryneweveryweek/salaryservice/
├── pom.xml
└── application.properties

---

## How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.9+
- (Optional) PostgreSQL if not using H2
- Postman / Curl for testing

---

### Run the Services

#### Run Salary Service (start first)
```bash
cd salary-service
mvn spring-boot:run
cd ../employee-service
mvn spring-boot:run

## Test Using Postman
POST http://localhost:8080/employees
{
  "name": "Alice",
  "email": "alice@example.com",
  "department": "Engineering"
}
Get All Employees
GET http://localhost:8080/employees
Get Salary by ID
GET http://localhost:8081/salaries/1

[ Employee Service ] ---> (REST POST) ---> [ Salary Service ]
        |                                       |
   Publishes Event                        Stores Salary
        |
        --> [ EmployeeCreatedListener ] triggers Salary creation

Author
S. M. Tarequl Hasan Robin
Java Developer | Spring Boot | PostgreSQL | Microservices
