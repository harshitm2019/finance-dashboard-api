# Finance Dashboard API

A backend application for managing personal financial records, built using Spring Boot and secured with JWT-based authentication. The system ensures that users can only access their own data, while administrators are limited to user management.

---

## Features

* JWT-based authentication and authorization
* User registration and login
* Role-based access control (USER / ADMIN)
* Financial record management (income and expense)
* Dashboard calculations (total income, expense, net balance)
* Data isolation per user
* Soft delete implementation
* Centralized exception handling

---

## Architecture

Controller → Service → Repository → Database
Security handled via custom JWT filter and Spring Security

---

## Tech Stack

* Java 17+
* Spring Boot
* Spring Security
* JWT (io.jsonwebtoken)
* MySQL
* Maven

---

## Project Structure

```
controller/
service/
serviceImpl/
repository/
entity/
dto/
security/
config/
exception/
constants/
util/
```

---

## Setup Instructions

### 1. Clone the repository

```
git clone <your-repo-url>
cd finance-dashboard-api
```

---

### 2. Create database

```sql
CREATE DATABASE finance_dashboard;
```

---

### 3. Configure application.properties

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_dashboard
spring.datasource.username=
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4. Run the application

```
mvn spring-boot:run
```

---

## API Endpoints

### Authentication

| Method | Endpoint    | Description       |
| ------ | ----------- | ----------------- |
| POST   | /auth/login | Login and get JWT |

---

### Users

| Method | Endpoint | Access            |
| ------ | -------- | ----------------- |
| POST   | /users   | Public (Register) |
| GET    | /users   | ADMIN             |

---

### Financial Records

| Method | Endpoint             | Access |
| ------ | -------------------- | ------ |
| POST   | /records             | USER   |
| GET    | /records             | USER   |
| GET    | /records/type/{type} | USER   |
| DELETE | /records/{id}        | USER   |

---

### Dashboard

| Endpoint                       | Description   |
| ------------------------------ | ------------- |
| /records/dashboard/income      | Total income  |
| /records/dashboard/expense     | Total expense |
| /records/dashboard/net-balance | Net balance   |

---

## Authorization Header

```
Authorization: Bearer <token>
```

---

## Security Design

* Stateless authentication using JWT
* SecurityContext rebuilt on every request
* Role-based access using annotations
* Data-level filtering enforced in service layer
* Admin restricted from accessing user financial data

---

## Key Concepts Implemented

* ThreadLocal-based SecurityContext handling
* Custom JWT filter
* Global exception handling
* Soft delete pattern
* Clean layered architecture

---

## Future Improvements

* Refresh token implementation
* API documentation using Swagger
* Pagination and sorting
* Docker deployment

---

## Author

Harshit Mittal
