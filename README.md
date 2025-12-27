# Online Course Platform (Spring Boot)

## 📌 Project Description
This project is a Spring Boot REST API for an online course platform.
The system allows administrators, teachers, and students to manage courses, lessons, and enrollments.

## 🚀 How to Run the Project
1. Install Java 17
2. Install PostgreSQL
3. Create a database
4. Configure `application.properties`
5. Run the application:
   or start `FinalApplication.java` from IntelliJ IDEA

## 🔐 Roles
The system uses Spring Security with session-based authentication.

Available roles:
- **ADMIN** — manages users, courses, lessons
- **TEACHER** — creates courses and lessons
- **USER (STUDENT)** — enrolls in courses and views lessons

## 📬 API Testing (Postman)
Postman is used to test all endpoints.

Main endpoints:
- `POST /api/auth/login` — login
- `POST /api/auth/register` — register student
- `POST /api/courses` — create course (ADMIN, TEACHER)
- `POST /api/lessons` — create lesson (ADMIN, TEACHER)
- `GET /api/courses` — get all courses
- `GET /api/lessons/course/{id}` — get lessons by course

## 🧱 Project Architecture
The project follows layered architecture:
- controller
- service
- repository
- dto (request / response)
- mapper (MapStruct)
- entity
- security
