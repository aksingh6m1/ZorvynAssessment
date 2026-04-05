# 💰 Finance Data Processing & Access Control Backend

## 📌 Overview

This project is a backend system for a finance dashboard that manages financial records, user roles, and access control. It is designed to demonstrate backend architecture, API design, business logic, and secure role-based access.

The system allows different types of users (Admin, Analyst, Viewer) to interact with financial data based on their permissions.

---

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Data JPA**
* **Spring Security (Basic Auth + Role-Based Access)**
* **MySQL**
* **Maven**

---

## 🎯 Features

### 👤 User & Role Management

* Create and manage users
* Assign roles:

  * **ADMIN** → Full access
  * **ANALYST** → Read + insights
  * **VIEWER** → Read-only dashboard
* Role-based API access control

---

### 💰 Financial Records Management

* Create, update, delete financial records
* Fields:

  * Amount
  * Type (INCOME / EXPENSE)
  * Category
  * Date
  * Description
* Filtering support:

  * By type
  * By category
  * By date range

---

### 📊 Dashboard APIs

* Total Income
* Total Expense
* Net Balance
* Category-wise summary
* Monthly trends (optional enhancement)

---

### 🔐 Access Control

Implemented using **Spring Security**

| Role    | Permissions                   |
| ------- | ----------------------------- |
| VIEWER  | View dashboard only           |
| ANALYST | View records + dashboard      |
| ADMIN   | Full access (users + records) |

---

### ✅ Validation & Error Handling

* Input validation using annotations
* Global exception handling
* Proper HTTP status codes

---

## 🧱 Project Structure

```
com.example.zorvyn
│── controller
│── service
│── repository
│── entity
│── config
│── exception
```

---

## 🔗 API Endpoints

### 👤 User APIs

```
POST   /api/users
GET    /api/users
```

---

### 💰 Records APIs

```
POST   /api/records
GET    /api/records
PUT    /api/records/{id}
DELETE /api/records/{id}
```

---

### 🔍 Filtering APIs

```
GET /api/records/filter?type=INCOME
GET /api/records/filter?category=Food
GET /api/records/filterByDate?start=2026-01-01&end=2026-01-31
```

---

### 📊 Dashboard APIs

```
GET /api/dashboard/summary
GET /api/dashboard/category
```

---

## 🔐 Authentication

Using **Basic Authentication**

Example:

```
Username: admin
Password: 1234
```

Configured in:

```
application.properties
```

---

## ⚙️ Setup & Run

### 1️⃣ Clone Repository

```
git clone https://github.com/your-username/finance-backend.git
```

---

### 2️⃣ Configure Database

Update in `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

---

### 3️⃣ Run Application

```
mvn spring-boot:run
```

---

### 4️⃣ Test APIs

Use:

* Postman
* cURL

---

## 🧪 Sample Data

### Create Record

```json
{
  "amount": 50000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-01-05",
  "description": "Monthly Salary"
}
```

---

## 🧠 Design Decisions

* Used layered architecture (Controller → Service → Repository)
* Implemented role-based access using Spring Security
* Focused on clean and maintainable code structure
* Added aggregation APIs for real-world dashboard use

---

## ⚠️ Assumptions

* Authentication is simplified using Basic Auth
* Single-user financial scope (no multi-tenant support)
* Categories are free-text (not a separate table)

---

## ⭐ Future Improvements

* JWT Authentication
* Pagination & Sorting
* Swagger API Documentation
* Unit & Integration Testing
* Soft delete support

---

## 👨‍💻 Author

**Tuntun Kumar**

---

## 📌 Note

This project is built as part of a backend assessment to demonstrate backend engineering skills including API design, access control, and data processing.
