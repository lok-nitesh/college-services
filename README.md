# college-services

# College Services API

Spring Boot REST API for managing Students and Departments.

---

## Features
- Create Department
- Create Student
- Many-to-One Relationship (Department → Students)
- CRUD operations
- H2 Database

---

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database

---

## API Endpoints

### Department
POST /departments  
GET /departments  

### Student
POST /students  
GET /students  
GET /students/{id}  
PUT /students/{id}/mobile  
DELETE /students/{id}  
GET /students/department/{deptId}

---

## Sample JSON

### Create Student
{
  "studentId": 101,
  "name": "Lok",
  "mobile": "9876543210",
  "address": "Hyd",
  "department": {
    "deptId": 1
  }
}

---

## Author
Built by Lok Nitesh 🚀
