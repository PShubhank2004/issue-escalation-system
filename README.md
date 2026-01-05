# 🚀 Issue Escalation & SLA Management System

A backend-driven enterprise application built using **Spring Boot** to manage issue tracking, SLA enforcement, and automated escalation workflows across departments.

This project models a **real-world IT Service Desk system**, focusing on clean architecture, realistic workflows, and extensibility for future enhancements such as security, audit logs, and frontend dashboards.

---

## 📌 Key Highlights

- Department-based SLA policies
- Automatic issue escalation logic
- Clean layered architecture
- RESTful API design
- Frontend-ready (React compatible)
- Scalable and extensible backend

---

## 🏗️ Architecture Overview

The application follows a **Layered Architecture** pattern:

Controller Layer → REST APIs
Service Layer → Business Logic & Escalation Rules
Repository Layer → Data Persistence (JPA/Hibernate)
Entity Layer → Domain Models


### Tech Stack
- **Backend**: Spring Boot
- **ORM**: Spring Data JPA (Hibernate)
- **Database**: MySQL / PostgreSQL
- **API Style**: REST
- **Build Tool**: Maven
- **Frontend Support**: React (CORS enabled)

---

## 👥 System Actors

### 1. Employee / End User
- Creates an account
- Raises issues
- Views issue status

### 2. Technician (Generic Role)
- Views all open issues
- Updates issue status
- Resolves issues

### 3. System (Automated)
- Applies SLA rules
- Escalates issues when SLA breaches occur

### 4. Admin (Future Scope)
- Views audit logs
- Monitors SLA and escalation metrics

---

## 🔄 End-to-End Workflow

1. User is created and linked to a department
2. User raises an issue
3. Issue is created with:
   - Status = OPEN
   - Escalation Level = NONE
   - SLA from department policy
4. Technicians view and work on issues
5. If SLA is breached → system escalates issue
6. Issue is resolved and closed

---

## 📦 Domain Entities

- **User** → belongs to a department
- **Department** → owns SLA policies
- **SLA Policy** → defines escalation timelines
- **Issue** → tracks problem, status, escalation

---

## 🔗 REST API Endpoints

### User APIs
POST /api/users
GET /api/users


### Department APIs
POST /api/departments
GET /api/departments


### SLA Policy APIs
POST /api/sla-policies


### Issue APIs
POST /api/issues
GET /api/issues
GET /api/issues/{id}
PUT /api/issues/{id}/status
PUT /api/issues/{id}/escalate


---

## 🎯 Features Implemented

- Issue creation & tracking
- Department-based SLA enforcement
- Automatic escalation logic
- Clean REST API contracts
- Separation of concerns
- Frontend-ready APIs

---

## 🚫 Current Assumptions & Limitations

- No authentication or authorization
- No individual technician assignment
- No audit log persistence
- All technicians can resolve all issues
- Entity-based API responses (no DTOs for responses)

---

## 🚀 Future Enhancements

- Spring Security (JWT, RBAC)
- Technician assignment & queues
- Audit logs & activity timeline
- DTO-based API responses
- Notifications (Email / Slack)
- Admin dashboard
- Analytics & SLA reports

---

## 🧪 Ideal Use Cases

- IT Service Desk Systems
- Internal Support Platforms
- SLA Monitoring Tools
- Enterprise Backend Demonstrations

---

## 📄 License
This project is for learning and portfolio purposes.

2️⃣ API Documentation 
👤 User API
Create User

POST /api/users

Request Body
{
  "name": "Alice",
  "email": "alice@example.com",
  "department": {
    "id": 1
  }
}
---

Response
{
  "id": 10,
  "name": "Alice",
  "department": {
    "id": 1,
    "name": "IT"
  }
}
---
🏢 Department API
Create Department

POST /api/departments
{
  "name": "IT Support"
}
---
⏱️ SLA Policy API
Create SLA Policy

POST /api/sla-policies
{
  "level1Minutes": 60,
  "level2Minutes": 120,
  "department": {
    "id": 1
  }
}
---
🐞 Issue API
Create Issue

POST /api/issues
{
  "title": "Monitor not working",
  "description": "Screen is blank",
  "departmentId": 1,
  "createdByUserId": 10
}
---
Update Issue Status

PUT /api/issues/{id}/status?status=RESOLVED
---
Escalate Issue

PUT /api/issues/{id}/escalate

System checks SLA and updates escalation level if required.
