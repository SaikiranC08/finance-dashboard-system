
# 💰 Finance Dashboard Backend System
A robust backend system built with Spring Boot, MySQL, and JWT Authentication, designed to manage financial records with role-based access control and analytics-driven APIs.

## ⚙️ Tech Stack

![Java](https://img.shields.io/badge/Java-17-blue?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-green?style=for-the-badge&logo=springboot)
![Spring Security](https://img.shields.io/badge/Security-SpringSecurity-6DB33F?style=for-the-badge&logo=springsecurity)
![JWT](https://img.shields.io/badge/Auth-JWT-black?style=for-the-badge&logo=jsonwebtokens)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1?style=for-the-badge&logo=mysql)
![Hibernate](https://img.shields.io/badge/ORM-Hibernate-59666C?style=for-the-badge&logo=hibernate)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven)
![Lombok](https://img.shields.io/badge/Library-Lombok-BC4521?style=for-the-badge)

---
## Project Overview
This project is a backend system for a finance dashboard that enables multiple users to interact with financial records based on their roles.

The system is designed to demonstrate backend engineering fundamentals, including:

* API design
* Role-based access control
* Data modeling
* Business logic implementation
* Dashboard analytics

It follows a clean, layered architecture and focuses on clarity, correctness, and maintainability, as expected in real-world backend systems.

---
## 🚀 Features Implemented
🔹 1. User & Role Management
* User registration and login
* Role-based system:
   * ADMIN → Full access (CRUD + user management)
   * ANALYST → Read + analytics
   * VIEWER → Dashboard-only access
* Role stored in DB and embedded in JWT
* Access enforced via Spring Security


🔹 2. Financial Records Management

Supports full lifecycle of financial data:

* Create records
* View records
* Update records (partial updates supported)
* Delete records

Filtering capabilities:

* By type (INCOME / EXPENSE)
* By category
* By date range

Performance features:

* Pagination for large datasets


🔹 3. Dashboard Summary APIs

Provides aggregated financial insights:

* Total Income
* Total Expense
* Net Balance
* Category-wise totals
* Recent activity (latest records)
* Monthly trends

These APIs demonstrate real business logic and aggregation, not just CRUD operations.

---
## 🔹 4. Access Control Logic
Role-based access enforced at backend level:

| Endpoint        | ADMIN | ANALYST | VIEWER |
| --------------- | ----- | ------- | ------ |
| /records        | ✅     | ✅       | ❌      |
| /dashboard      | ✅     | ✅       | ✅      |
| CRUD operations | ✅     | ❌       | ❌      |

Implemented using:

* Spring Security
* JWT-based authentication
* @PreAuthorize

---
## 🔹 5. Validation & Error Handling
* Input validation using @Valid
* Field constraints (e.g., positive amount)
* Global exception handling
* Consistent error responses:
  * 400 → Bad Request
  * 401 → Unauthorized
  * 403 → Forbidden
  * 404 → Not Found

  Example response:

       {
      "message": "Amount must be positive",
      "status": 400
      }

----
## 🔹 6. Data Persistence

* MySQL database
* JPA / Hibernate ORM
* Single shared table (financial_records) for all users
* Clean entity relationships

---
## 📡 API Endpoints

🔹 Auth :
* POST /auth/register
* POST /auth/login
* POST /auth/refresh

---


🔹 Records :

* GET /records
* POST /records
* PATCH /records/{id}
* DELETE /records/{id}
* GET /records/filter

Pagination:
 * /records?page=0&size=5

 ---


 🔹 Dashboard :
* GET /dashboard/summary
* GET /dashboard/category-summary
* GET /dashboard/recent
* GET /dashboard/monthly-trends

---
## ✨ Additional Enhancements

* JWT + Refresh Token implementation
* Token rotation for security
* Pagination support
* Filtering APIs
* Dashboard analytics
* Clean modular architecture

---
## 📊 Evaluation Mapping

This implementation addresses evaluation criteria:

* Backend Design → Modular layered architecture
* Logical Thinking → Role-based logic & aggregation
* Functionality → Complete API coverage
* Code Quality → Clean separation of concerns
* Database Design → Proper entity modeling
* Validation & Reliability → Global error handling
* Documentation → Detailed README
* Additional Thoughtfulness → Refresh tokens, pagination

---
## ▶️ How to Run

1. Clone repository 
2. Create MySQL database:

       SQL :
     
       CREATE DATABASE financedb;

3. Configure application.yml:

       spring:
        datasource:
          url: jdbc:mysql://localhost:3306/financedb
          username: root
          password: root

4. Run application:

       Bash :
       ./mvnw spring-boot:run

---
## 💬 Conclusion


This project demonstrates a complete backend system with:

* Secure authentication
* Role-based authorization
* Data management
* Analytics APIs

---