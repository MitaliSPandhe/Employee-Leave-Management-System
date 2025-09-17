# Employee Leave Management System

This project is a **backend system** for managing employee leave requests.  
It is built with **Java Spring Boot** and **MySQL**.

---

## Technology Stack
- Java 8+
- Spring Boot
- MySQL
- Maven

---

## Setup Instructions

### 1. Clone or Download the Project
```bash
git clone https://github.com/MitaliSPandhe/Employee-Leave-Management-System.git
cd Employee-Leave-Management-System

```
### 2. Configure Database

```
Create a MySQL database employee_leave_management.

Update the file: src/main/resources/application.properties with your MySQL details:

spring.application.name=Employee-Leave-Management-System
spring.datasource.url=jdbc:mysql://localhost:3306/employee_leave_management
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

```
### 3. Build and Run the Application

```
#### Option 1: Run from Eclipse
- Open `EmployeeLeaveManagementSystemApplication.java`
- Right-click → **Run As → Java Application**
- Application will start at: http://localhost:8080

#### Option 2: Run from Command Line
```bash
mvn spring-boot:run

```
### 4. API Endpoints

```
### For Employees
- `POST /api/leaves/apply` → Apply for leave  
- `GET /api/leaves/mine` → View own leave history  

### For Admins
- `GET /api/leaves/pending` → View all pending leave requests  
- `PUT /api/leaves/{id}/approve` → Approve leave  
- `PUT /api/leaves/{id}/reject` → Reject leave  

---

**Important:** Add this header in every request:
```http
X-ROLE: EMPLOYEE   // for Employee APIs
X-ROLE: ADMIN      // for Admin APIs

