# 🏨 Ocean View Resort - Room Reservation System

> **CIS6003 Advanced Programming — Cardiff Metropolitan University**  
> Online Room Reservation System for Ocean View Resort, Galle, Sri Lanka

![Java](https://img.shields.io/badge/Java-11-orange?logo=java)
![Servlet](https://img.shields.io/badge/Jakarta_Servlet-5.0-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-purple?logo=bootstrap)
![Build](https://img.shields.io/badge/Maven-Build-green?logo=apachemaven)

---

## 📋 Project Overview

Ocean View Resort is a popular beachside hotel in Galle, Sri Lanka. This system is a **distributed web application** that manages room reservations, guest records, and billing. It replaces the manual booking process to eliminate booking conflicts and delays.

### Key Features

| Feature | Description |
|---|---|
| 🔐 **Authentication** | Secure login with role-based access (Admin/Staff) |
| 👤 **Staff Management** | Admin can add, edit, and delete staff members |
| 🛏️ **Room Management** | Add, edit, delete rooms with types and pricing |
| 👥 **Guest Management** | Register and search hotel guests |
| 📋 **Reservations** | Create, edit, check-in, check-out, cancel reservations |
| 💰 **Billing** | Auto-generate bills on checkout with tax calculation |
| 🔍 **Search** | Search reservations, guests, and bills |
| 🖨️ **Print Bills** | Professional print-ready bill format |
| ❓ **Help Section** | In-app guide for new staff members |

---

## 🏗️ Architecture

This project follows a **3-Tier Architecture** with MVC design pattern:

```
┌─────────────────────────────────────┐
│          Presentation Layer         │
│   (JSP Views + Bootstrap 5 UI)     │
├─────────────────────────────────────┤
│          Business Logic Layer       │
│  (Controllers + Services + Models)  │
├─────────────────────────────────────┤
│          Data Access Layer          │
│     (DAO Classes + MySQL DB)        │
└─────────────────────────────────────┘
```

### Design Patterns Used

- **MVC Pattern** — Controller-Service-DAO separation
- **Singleton Pattern** — Service classes (UserService, RoomService, etc.)
- **DAO Pattern** — Data Access Objects for database operations
- **Factory Pattern** — DBConnectionFactory for database connections

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 11 | Backend programming language |
| Jakarta Servlet 5.0 | Web request handling |
| JSP + JSTL | Server-side view rendering |
| MySQL 8.0 | Relational database |
| Bootstrap 5.3 | Responsive modern UI |
| Bootstrap Icons | UI iconography |
| Maven | Build automation & dependency management |
| JUnit 5 | Unit testing framework |
| GitHub Actions | CI/CD pipeline |

---

## 📦 Project Structure

```
src/main/java/oceanview/
├── controller/          # Servlet controllers (MVC)
│   ├── AuthController.java
│   ├── DashboardController.java
│   ├── StaffController.java
│   ├── RoomController.java
│   ├── GuestController.java
│   ├── ReservationController.java
│   └── BillController.java
├── service/             # Business logic (Singleton)
│   ├── UserService.java
│   ├── RoomService.java
│   ├── GuestService.java
│   ├── ReservationService.java
│   └── BillService.java
├── dao/                 # Data Access Objects
│   ├── UserDAO.java
│   ├── RoomDAO.java
│   ├── RoomTypeDAO.java
│   ├── GuestDAO.java
│   ├── ReservationDAO.java
│   ├── BillDAO.java
│   ├── DBConnection.java
│   └── DBConnectionFactory.java
└── model/               # POJO models
    ├── User.java
    ├── Room.java
    ├── RoomType.java
    ├── Guest.java
    ├── Reservation.java
    └── Bill.java
```

---

## 🗄️ Database Design

The system uses **MySQL** with 6 tables, stored procedures, and triggers:

| Table | Description |
|---|---|
| `users` | Staff/admin authentication and profiles |
| `room_types` | Room categories with rates |
| `rooms` | Individual rooms with status tracking |
| `guests` | Hotel guest records |
| `reservations` | Room bookings with lifecycle management |
| `bills` | Generated invoices after checkout |

### Database Features
- **Stored Procedures** — `generate_reservation_number`, `calculate_bill`
- **Triggers** — Auto-update room status on check-in/check-out
- **Foreign Keys** — Referential integrity across all tables

---

## 🚀 Setup & Running

### Prerequisites
- Java JDK 11+
- Apache Tomcat 10+
- MySQL 8.0+
- Maven 3.6+

### Steps

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd PahanaEDU
   ```

2. **Create database and run SQL script:**
   ```bash
   mysql -u root -p < DB.sql
   ```

3. **Update database connection** in `src/main/java/oceanview/dao/DBConnection.java`:
   ```java
   private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/oceanview";
   private static final String DB_USER = "root";
   private static final String DB_PASSWORD = "your_password";
   ```

4. **Build the project:**
   ```bash
   mvn clean package
   ```

5. **Deploy** the generated WAR file (`target/oceanview-resort.war`) to Tomcat.

6. **Access the application:** `http://localhost:8080/oceanview-resort/`

### Default Login
| Username | Password | Role |
|---|---|---|
| admin | admin123 | Admin |
| staff1 | staff123 | Staff |
| staff2 | staff123 | Staff |

---

## 🧪 Testing

### Running Tests
```bash
mvn test
```

### Test Classes
- `oceanview.model.UserTest` — User model tests
- `oceanview.model.RoomTest` — Room and RoomType model tests
- `oceanview.model.GuestTest` — Guest model tests
- `oceanview.model.ReservationTest` — Reservation model and night calculation tests
- `oceanview.model.BillTest` — Bill model and calculation tests
- `oceanview.service.UserServiceTest` — User service integration tests

---

## 🔄 CI/CD Pipeline

The project uses **GitHub Actions** for continuous integration:

1. **Build** — Compile Java source code
2. **Test** — Run JUnit 5 unit tests
3. **Package** — Generate WAR file
4. **Artifact** — Upload WAR and test reports

Workflow file: `.github/workflows/ci-cd.yml`

---

## 📝 License

This project is developed for educational purposes as part of the CIS6003 Advanced Programming module at Cardiff Metropolitan University.

---

© 2025 Ocean View Resort, Galle, Sri Lanka
