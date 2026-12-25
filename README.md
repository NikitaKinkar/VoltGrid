VoltGrid ⚡

VoltGrid is an EV Charging Station Management System backend built with Java 21, Spring Boot, and a microservices architecture. It manages users, electric vehicles, charging stations, slot bookings, charging sessions, billing, and feedback across 7 domain microservices with centralized service discovery via Netflix Eureka and synchronous inter-service communication via Spring Cloud OpenFeign.

Tech Stack
Language: Java 21
Framework: Spring Boot 4.2.1 (Spring Web MVC, Spring Data JPA)
Cloud & Microservices: Spring Cloud 2026.0.1 (Netflix Eureka, OpenFeign)
Database: MySQL (Database-per-Service pattern)
Build Tool: Maven (with Maven Wrapper)
API Testing: Postman
Architecture Overview

VoltGrid follows the Database-per-Service pattern where each domain microservice manages its own isolated MySQL schema and registers itself with the Eureka Server.

Every domain microservice exposes standard CRUD endpoints using a layered architecture (Controller → Service → Repository → Entity/DTO) and returns standard HTTP status codes (200 OK, 201 Created, 204 No Content, 404 Not Found).
