# Skill Gap Finder API

The Skill Gap Finder API is a Spring Boot application that helps organizations identify employees’ weak skills through self-ratings and generate personalized learning recommendations.
It provides role-based access for HR and employees, making skill management and gap analysis seamless.

---


##  Key Features

**JWT Authentication & Role-based Access Control**

- *HR*: Manage employees, skills, job roles, and assessments

- *Employees*: Rate skills and view personalized gap reports

**Skill Management**

- Add, update, and remove skills required for different roles

**Employee Ratings**

- Employees can rate their skills on a 1–5 scale
- Ratings help identify skill gaps automatically

**Gap Report Generation**
- Highlights weak skills (ratings < 3)
- Provides learning resources (Udemy, YouTube, etc.)

**RESTful Endpoints**
- Secure JSON-based API for easy integration
 ---


## Tech Stack

- Java 17

- Spring Boot

- Spring Security (JWT)

- Hibernate/JPA

- MySQL

- Maven

- Lombok
 ---


  
## Project Structure

***controllers/ – Handles HTTP requests***

- EmployeeController.java

- GapReportController.java

- JobRoleController.java

- RatingController.java

- SkillController.java

- TestController.java



---



***services/ – Business logic***

- EmployeeService.java

- GapReportService.java

- JobRoleService.java

- RatingService.java

- SkillService.java

---
***models/ – Database entities***

- Employee.java

- GapReport.java

- JobRole.java

- Rating.java

- Skill.java


---
***repository/ – Database access layer***

- EmployeeRepository.java

- JobRoleRepository.java

- RatingRepository.java

- SkillRepository.java

---
***security/ – JWT & authentication***

- CustomUserDetails.java

- CustomUserDetailsService.java

- JwtFilter.java

- JwtUtil.java

- SecurityConfig.java

---
***dto/ – Data Transfer Objects***

- LoginDto.java

- UserDto.java

- ***app.java / server.java*** – Main Spring Boot application

- ***package.json*** – Node dependencies (if frontend exists)

- ***README.md*** – Project documentation

---
## API Endpoints Overview

***Employee***

POST /employees/register – Register a new user

POST /employees/login – Login and receive JWT

GET /employees/all – Get all employees (HR only)

GET /employees/{id} – Get employee by ID

PUT /employees/{id} – Update employee details

DELETE /employees/{id} – Delete employee

---

***Skills***


POST /skills – Add a new skill (HR only)

GET /skills/all – Get all skills

GET /skills/{id} – Get skill by ID

GET /skills/search?name=skillName – Get skill by name

DELETE /skills/{id} – Delete skill (HR only)

---

*Job Roles*

POST /jobroles/add – Add a new job role (HR only)

GET /jobroles/all – Get all job roles

GET /jobroles/{id} – Get job role by ID

PUT /jobroles/{id} – Update job role (HR only)

DELETE /jobroles/{id} – Delete job role (HR only)

---

***Ratings***

POST /ratings/submit – Submit skill rating

GET /ratings/skill/{skillId} – Get all ratings for a skill

GET /ratings/skill/{skillId}/average – Get average rating for a skill

---

***Gap Reports***

GET /gapreport/{employeeId} – Generate gap report for employee

---

***Test***

GET /test – Health check endpoint

---
## Example Flow

1. HR adds skills (e.g., Java, Spring Boot, SQL) and job roles

2. Employee registers and logs in

3. Employee rates their skills

4. System generates a Gap Report highlighting weak skills with recommended resources
