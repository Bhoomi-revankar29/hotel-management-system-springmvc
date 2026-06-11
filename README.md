# Hotel Management System - Spring MVC

## Overview

The Hotel Management System (HMS) is a web-based application developed using the Spring MVC architecture. The project was originally built using Jakarta Servlets and JSP following the MVC pattern and was later migrated to Spring MVC to leverage dependency injection, annotation-based configuration, centralized request handling, and improved maintainability.

The application manages hotel operations including room management, customer registration, room booking, payment processing, and administrative reporting.

---

## Migration Summary

### Original Architecture

* Jakarta Servlets
* JSP
* JDBC / JPA Repository Layer
* Manual Dependency Management
* Manual Transaction Handling
* Servlet-based Controllers

### Migrated Architecture

* Spring MVC
* DispatcherServlet
* Annotation-Based Controllers
* Dependency Injection using Spring IoC Container
* Declarative Transaction Management
* Global Exception Handling
* Spring Component Scanning
* Improved UI and Navigation

---

## Technology Stack

### Backend

* Java 17
* Spring MVC
* Spring Context
* Spring Web MVC
* Spring Transaction Management
* Hibernate / JPA
* MySQL

### Frontend

* JSP
* JSTL
* HTML5
* CSS3
* JavaScript

### Server

* Apache Tomcat 10+

### Build Tool

* Maven

---

## Project Architecture

```text
com.hotelmanagement
│
├── config
│   ├── JPAUtil
│
├── controller
│   └── Legacy Servlet Controllers
│
├── springcontroller
│   ├── LoginController
│   ├── RegisterController
│   ├── AdminSpringController
│   ├── CustomerSpringController
│   └── ReceptionistSpringController
│
├── dto
│
├── model
│
├── repository
│   ├── interfaces
│   └── impl
│
├── service
│   ├── interfaces
│   └── impl
│
├── exception
│   └── GlobalExceptionHandler
│
└── WEB-INF
    └── views
```

---

## User Roles

### Admin

* Add Rooms
* Edit Rooms
* Soft Delete Rooms
* View Reports
* Monitor System Statistics

### Receptionist

* View Customers
* View Available Rooms
* Check-In Customer
* Check-Out Customer
* Generate Payments
* Accept Payments

### Customer

* Register
* Login
* View Available Rooms
* Book Rooms
* View Booking History

---

## Features

### Authentication

* Login
* Registration
* Session Management
* Role-Based Navigation

### Room Management

* Add Room
* Update Room
* View Room List
* Soft Delete Room
* Room Availability Management

### Booking Management

* Book Room
* View Bookings
* Check-In
* Check-Out

### Payment Management

* Generate Payment
* Accept Payment
* Payment Status Tracking

### Reports

* Total Rooms
* Available Rooms
* Booked Rooms
* Total Customers
* Total Bookings
* Total Revenue

### Exception Handling

* Global Exception Handler using:

```java
@ControllerAdvice
@ExceptionHandler
```

### Transaction Management

Implemented using:

```java
@Transactional
```

---

## Spring MVC Flow

```text
Client Request
      |
      v
DispatcherServlet
      |
      v
Spring Controller
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
Database
      |
      v
JSP View
```

---

## Configuration

### Spring MVC Configuration

```xml
<context:component-scan base-package="com.hotelmanagement"/>

<mvc:annotation-driven/>
```

### View Resolver

```xml
<bean class="org.springframework.web.servlet.view.InternalResourceViewResolver">
    <property name="prefix" value="/WEB-INF/views/"/>
    <property name="suffix" value=".jsp"/>
</bean>
```

---

## Database

Database Name:

```sql
hotelservlet
```

Tables:

```text
roles
users
rooms
bookings
payments
```

---

## Future Enhancements

### Phase 12

* Bean Validation
* @Valid
* BindingResult
* @NotBlank
* @Email
* @Pattern

### Phase 13

* Spring Security
* BCrypt Password Encryption
* Role-Based Authorization
* Session Security
* Remember-Me Functionality

### Additional Improvements

* REST APIs
* AJAX Integration
* Dashboard Analytics
* Email Notifications
* PDF Invoice Generation

---

## How To Run

### Clone Repository

```bash
git clone <repository-url>
```

### Configure Database

Update:

```xml
persistence.xml
```

with MySQL credentials.

### Build Project

```bash
mvn clean install
```

### Deploy

Deploy generated WAR file to:

```text
Apache Tomcat 10+
```

### Access Application

```text
http://localhost:8085/hotel-management-system
```

---

## Learning Objectives

This project demonstrates:

* MVC Architecture
* Spring MVC
* Dependency Injection
* Transaction Management
* Repository Pattern
* Service Layer Pattern
* Session Management
* Global Exception Handling
* Hibernate/JPA Integration
* Enterprise Application Development

---

## Author

Developed as part of enterprise Java and Spring MVC learning and migration from Servlet-based MVC architecture to Spring MVC architecture.
