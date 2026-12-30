# WorkNest – Employee & Address Management System

## 📌 Project Overview

WorkNest is a **Microservices-based Employee and Address Management System** developed using Java and Spring Boot.

The project follows a microservices architecture in which Employee and Address functionalities are developed as two independent Spring Boot applications.

The Employee Microservice retrieves employee information from the MySQL database and communicates with the Address Microservice using `RestTemplate` to fetch the corresponding address details.

Both responses are combined into a single EmployeeResponse object and returned to the client.

The main objective of this project is to demonstrate microservices communication, REST API development, database integration, and DTO-based response handling.

## 🚀 Technologies Used

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Spring WebFlux dependency
- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Maven
- RestTemplate
- ModelMapper
- RESTful APIs
- Jakarta Persistence API

## 🏗️ Microservices Architecture

This project consists of two independent microservices.

### 1. Employee Microservice

The Employee Microservice manages employee information and communicates with the Address Microservice to retrieve address details.

**Responsibilities:**
- Retrieve employee details using employee ID.
- Fetch employee information from MySQL.
- Communicate with the Address Microservice.
- Combine employee and address information.
- Return a consolidated employee response.

**Port:** `8181`

### 2. Address Microservice

The Address Microservice provides address information associated with an employee.

**Responsibilities:**
- Retrieve address information.
- Fetch address details from MySQL.
- Return address information through a REST API.

**Port:** `8182`

## 🔄 Microservices Communication

The application uses synchronous REST communication through Spring's `RestTemplate`.

### Communication Flow

1. Client sends a request to the Employee Microservice.
2. Employee Microservice retrieves employee details from the database.
3. Employee Microservice calls the Address Microservice using RestTemplate.
4. Address Microservice retrieves address information.
5. Address information is returned to the Employee Microservice.
6. Employee and address details are combined using EmployeeResponse.
7. The final response is returned to the client.

### Architecture Diagram

             CLIENT / POSTMAN
                    |
                    |
                    v
       +-------------------------+
       |   Employee Microservice |
       |                         |
       |      Port: 8181         |
       +-------------------------+
                    |
                    |
             EmployeeRepo
                    |
                    v
              MySQL Database
                    |
                    |
                    v
          RestTemplate Request
                    |
                    |
                    v
       +-------------------------+
       |   Address Microservice  |
       |                         |
       |      Port: 8182         |
       +-------------------------+
                    |
                    |
               AddressRepo
                    |
                    v
              MySQL Database
                    |
                    |
                    v
             Address Response
                    |
                    v
       EmployeeResponse DTO
                    |
                    v
             CLIENT / POSTMAN

## 📂 Project Structure

WorkNest/
│
├── AddressMicroserviceEx/
│   │
│   ├── src/main/java/
│   │   └── com/example/AddressMicroserviceEx/
│   │       │
│   │       ├── config/
│   │       │   └── AddressConfig.java
│   │       │
│   │       ├── controller/
│   │       │   └── AddressController.java
│   │       │
│   │       ├── model/
│   │       │   └── Address.java
│   │       │
│   │       ├── repository/
│   │       │   └── AddressRepo.java
│   │       │
│   │       ├── response/
│   │       │   └── AddressResponse.java
│   │       │
│   │       ├── service/
│   │       │   └── AddressService.java
│   │       │
│   │       └── AddressMicroserviceExApplication.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
├── EmployeeMicroserviceEx/
│   │
│   ├── src/main/java/
│   │   └── com/example/EmployeeMicroserviceEx/
│   │       │
│   │       ├── config/
│   │       │   └── EmployeeConfig.java
│   │       │
│   │       ├── controller/
│   │       │   └── EmployeeController.java
│   │       │
│   │       ├── model/
│   │       │   └── Employee.java
│   │       │
│   │       ├── repository/
│   │       │   └── EmployeeRepo.java
│   │       │
│   │       ├── response/
│   │       │   ├── AddressResponse.java
│   │       │   └── EmployeeResponse.java
│   │       │
│   │       ├── service/
│   │       │   └── EmployeeService.java
│   │       │
│   │       └── EmployeeMicroserviceExApplication.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
└── README.md

## 🗄️ Database Design

The project uses MySQL as its database.

Database Name: `microserviceEx`

### 1. Employee Table

The Employee entity represents employee information.

| Field | Data Type |
|---|---|
| id | Integer |
| name | String |
| email | String |
| age | String |

Table Name: `employee2`

### 2. Address Table

The Address entity represents employee address information.

| Field | Data Type |
|---|---|
| id | Integer |
| city | String |
| state | String |

Table Name: `address`

## 🔗 REST API Endpoints

### Employee Microservice

Base URL: `http://localhost:8181`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/employee-service/employees/{id}` | Retrieve employee and corresponding address details |

Example:

```http
GET http://localhost:8181/employee-service/employees/1
```

### Address Microservice

Base URL: `http://localhost:8182`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/address-service/address/{employeeId}` | Retrieve address information |

Example:

```http
GET http://localhost:8182/address-service/address/1
```

## 📝 Sample API Response

### Employee Details with Address

**Request:**

```http
GET http://localhost:8181/employee-service/employees/1
```

**Sample JSON Response:**

{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "age": "25",
  "addressResponse": {
    "id": 1,
    "city": "Hyderabad",
    "state": "Telangana"
  }
}

The response combines employee information and address information into one object.

## ⚙️ Database Configuration

Both microservices use the same MySQL database named `microserviceEx`.

Create the database:

```sql
CREATE DATABASE microserviceEx;
```

### Employee Microservice Configuration

File: `EmployeeMicroserviceEx/src/main/resources/application.properties`

spring.application.name=EmployeeMicroserviceEx

server.port=8181

spring.datasource.url=jdbc:mysql://localhost:3306/microserviceEx
spring.datasource.username=root
spring.datasource.password=root

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

### Address Microservice Configuration

File: `AddressMicroserviceEx/src/main/resources/application.properties`

```properties
spring.application.name=AddressMicroserviceEx

server.port=8182

spring.datasource.url=jdbc:mysql://localhost:3306/microserviceEx
spring.datasource.username=root
spring.datasource.password=root

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Update the MySQL username and password according to your local configuration.

## ▶️ How to Run the Project

### Prerequisites

- Java JDK 25
- MySQL Server
- Maven
- IntelliJ IDEA / Eclipse / Spring Tool Suite
- Postman

### Step 1: Clone the Repository

```bash
git clone <your-github-repository-url>
```

### Step 2: Import the Projects

Import both projects separately into your IDE as Maven projects:

1. AddressMicroserviceEx
2. EmployeeMicroserviceEx

### Step 3: Configure MySQL

Create the `microserviceEx` database and configure the database credentials in both applications.

### Step 4: Start Address Microservice

Run the following command inside the AddressMicroserviceEx directory:

```bash
mvn spring-boot:run
```

Address Microservice will start on:

```text
http://localhost:8182
```

### Step 5: Start Employee Microservice

Run the following command inside the EmployeeMicroserviceEx directory:

```bash
mvn spring-boot:run
```

Employee Microservice will start on:

```text
http://localhost:8181
```

### Step 6: Test Using Postman

Send the following request:

```http
GET http://localhost:8181/employee-service/employees/1
```

Make sure both microservices are running before testing the employee endpoint.

## ✨ Key Features

- Microservices-based architecture.
- Independent Employee and Address Spring Boot applications.
- RESTful API development.
- Inter-service communication using RestTemplate.
- MySQL database integration.
- Spring Data JPA repository implementation.
- DTO-based response handling.
- ModelMapper integration.
- Employee and address data aggregation.
- Separate application configurations and server ports.

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Building microservices using Spring Boot.
- Understanding microservices architecture.
- Creating independent Spring Boot applications.
- Implementing REST API communication between microservices.
- Using RestTemplate for service-to-service communication.
- Integrating MySQL using Spring Data JPA.
- Implementing Repository and Service layers.
- Mapping entities to response DTOs using ModelMapper.
- Combining data from multiple microservices.
- Configuring multiple applications with separate server ports.

## 🔮 Future Enhancements

- Implement Spring Cloud Service Discovery using Eureka.
- Introduce an API Gateway.
- Implement centralized exception handling.
- Add service-to-service fault tolerance using Resilience4j.
- Implement centralized configuration using Spring Cloud Config.
- Add Docker support for containerization.
- Implement authentication and authorization using Spring Security.

## 👨‍💻 Conclusion

WorkNest demonstrates the implementation of an Employee and Address Management System using Spring Boot Microservices.

The project showcases how two independent services communicate through REST APIs and combine information from separate database operations.

It provides practical exposure to microservices architecture, inter-service communication, Spring Data JPA, RestTemplate, and DTO-based response handling.

**WorkNest – Connecting Employee Information with Address Management.**
