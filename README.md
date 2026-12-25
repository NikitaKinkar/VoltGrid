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

text
                    ┌─────────────────────────┐
                    │      Eureka Server      │
                    │       (Port 8761)       │
                    └────────────┬────────────┘
                                 │
      ┌────────────┬─────────────┼─────────────┬────────────┐
      ▼            ▼             ▼             ▼            ▼
 user-service  vehicle-svc  station-svc  slot-booking  charging-session
  (8081)        (8082)       (8083)        (8084)          (8085)
 ev_user_db  ev_vehicle_db ev_station_db ev_slot_booking_db ev_session_db
                         ┌───────────────┬────────────────┐
                         ▼               ▼
                  billing-service  feedback-service
                      (8086)           (8087)
                  ev_billing_db    ev_feedback_db
Inter-Service Communication (OpenFeign)
Service	Calls via Feign Client
vehicle-service	user-service
slot-booking-service	user-service, vehicle-service, station-service
charging-session-service	slot-booking-service, station-service, vehicle-service
billing-service	user-service, charging-session-service
feedback-service	user-service, charging-session-service, station-service
Microservices & Ports
Service	Port	Base Path	Database
eureka-server	8761	/ (Dashboard)	—
user-service	8081	/user	ev_user_db
vehicle-service	8082	/vehicle	ev_vehicle_db
station-service	8083	/station	ev_station_db
slot-booking-service	8084	/slotbooking	ev_slot_booking_db
charging-session-service	8085	/session	ev_session_db
billing-service	8086	/billing	ev_billing_db
feedback-service	8087	/feedback	ev_feedback_db
REST API Endpoints

Every domain microservice exposes standard CRUD endpoints using a layered architecture (Controller → Service → Repository → Entity/DTO) and returns standard HTTP status codes (200 OK, 201 Created, 204 No Content, 404 Not Found).

Method	Endpoint	Description
POST	/{basePath}	Create a new record (validates linked IDs via OpenFeign)
GET	/{basePath}	Retrieve all records
GET	/{basePath}/{id}	Retrieve a record by ID
PUT	/{basePath}/{id}	Update an existing record by ID
DELETE	/{basePath}/{id}	Delete a record by ID

(Replace {basePath} with /user, /vehicle, /station, /slotbooking, /session, /billing, or /feedback.)
