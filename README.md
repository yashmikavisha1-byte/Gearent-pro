# 🚧 GearRent Pro – Multi-Branch Equipment Rental System

GearRent Pro is a Java-based software application developed to manage business operations of a multi-branch professional equipment rental company.
The system supports renting cameras, lenses, drones, lighting kits, audio equipment, and more across multiple branches.

This project is developed as part of **Course Work 2 – Comprehensive Master Java Developer** at the **Institute of Software Engineering (IJSE)**.

---

## 📌 Features

### 🔹 Branch & Inventory Management
- Manage multiple branches (e.g., Panadura, Galle)
- Maintain branch-wise equipment inventory
- Track equipment status (Available, Reserved, Rented, Under Maintenance)

### 🔹 Equipment Categories & Pricing
- Categories: Camera, Lens, Drone, Lighting, Audio, etc.
- Category-based price factors
- Weekend price multipliers
- Automatic rental price calculation
- Long-rental discounts (7+ days)

### 🔹 Customer & Membership Management
- Register customers with full details
- Membership levels: Regular, Silver, Gold
- Membership-based discounts
- Security deposit limit validation per customer

### 🔹 Reservations & Rentals
- Equipment reservations with date validation
- Prevent overlapping reservations/rentals
- Convert reservations into rentals
- Maximum rental duration validation (30 days)

### 🔹 Returns, Damages & Penalties
- Late return fee calculation
- Damage charge handling
- Security deposit settlement (refund or extra payment)
- Automatic overdue rental detection

### 🔹 User Roles & Access Control
- Admin
- Branch Manager
- Staff
- Role-based access to system features

### 🔹 Reports
- Branch-wise revenue report
- Equipment utilization report

---

## 🛠 Technologies Used

- Java
- JavaFX (UI)
- MySQL
- JDBC
- IntelliJ IDEA
- Git & GitHub

---

## 🧱 System Architecture

The application follows a **Layered Architecture**:

- Presentation Layer (UI)
- Controller Layer
- Service / Business Layer
- DAO / Repository Layer
- Entity Layer

---

## ⚙ Database Configuration

1. Install **MySQL**
2. Create a database:
   ```sql
   CREATE DATABASE gear_rent_pro;
