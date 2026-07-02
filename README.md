# 🍽️ CraveX - Full Stack Food Delivery Web Application

CraveX is a full-stack food delivery web application that allows users to discover restaurants, browse menus, place food orders, and manage their account through a simple and responsive interface. The project follows the MVC architecture and demonstrates the implementation of Java Full Stack technologies along with cloud deployment on AWS.

---

## 🚀 Live Demo

🌐 **Application:** http://15.206.211.244:8080/CraveX/

---

## 📌 Features

### 👤 User Module

- User Registration & Login
- Secure Session Management
- Browse Restaurants
- Restaurant Search
- View Restaurant Menus
- Add Items to Cart
- Update Cart Quantity
- Checkout Process
- Cash on Delivery Payment
- Order Confirmation
- Order History
- User Profile Management

---

### 👨‍💼 Admin Module

- Admin Login
- Restaurant Management
- Menu Management
- User Management
- Order Management
- Dashboard Overview

---

## 🛠️ Tech Stack

### Frontend
- HTML5
- CSS3
- JavaScript
- JSP

### Backend
- Java
- Java Servlets
- JDBC

### Database
- MySQL
- MariaDB

### Server
- Apache Tomcat 10

### Cloud
- AWS EC2

### Development Tools
- Eclipse IDE
- Git
- GitHub
- MySQL Workbench
- WinSCP
- PuTTY

---

## 🏗️ Project Architecture

The application follows the **MVC (Model-View-Controller)** architecture.

```
User
   │
   ▼
JSP Pages (View)
   │
   ▼
Servlets (Controller)
   │
   ▼
DAO Layer
   │
   ▼
MySQL Database
```

---

## 📂 Project Structure

```
CraveX
│
├── src
│   ├── controller
│   ├── dao
│   ├── imp
│   ├── model
│   └── utility
│
├── WebContent
│   ├── css
│   ├── images
│   ├── js
│   └── *.jsp
│
├── WEB-INF
│
└── database
```

---

## 🔑 Modules

### Authentication

- User Registration
- Login
- Logout
- HTTP Session Management

### Restaurant

- Restaurant Listing
- Restaurant Details
- Search Functionality

### Menu

- Food Categories
- Menu Listing
- Item Details

### Cart

- Add to Cart
- Update Quantity
- Remove Items
- Price Calculation

### Checkout

- Delivery Address
- Payment Selection
- Order Placement

### Orders

- Order History
- Order Confirmation

---

## 💻 Installation

### Clone Repository

```bash
git clone https://github.com/Naveenraj990/CraveX.git
```

---

### Import into Eclipse

Import as a **Dynamic Web Project**.

---

### Configure Database

Create a database named:

```
food_delivery_app
```

Import the SQL file into MySQL or MariaDB.

Update your database credentials inside:

```
src/com/Firstapp/utility/DBConnection.java
```

Example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/food_delivery_app";
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```

---

### Deploy

- Apache Tomcat 10
- Java 21
- Start Tomcat
- Open

```
http://localhost:8080/CraveX/
```

---

## ☁️ AWS Deployment

The application has been successfully deployed on:

- Amazon EC2
- Apache Tomcat 10
- MariaDB
- Linux (Amazon Linux)

Deployment included:

- WAR Packaging
- Tomcat Configuration
- Database Migration
- GitHub Version Control
- Cloud Hosting

---

## 📸 Screenshots

### Home Page

(Add Screenshot)

### Restaurant Listing

(Add Screenshot)

### Menu

(Add Screenshot)

### Cart

(Add Screenshot)

### Checkout

(Add Screenshot)

### Order History

(Add Screenshot)

### Admin Dashboard

(Add Screenshot)

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java Full Stack Development
- MVC Architecture
- Java Servlets
- JSP
- JDBC
- CRUD Operations
- Authentication
- Session Management
- MySQL Database Design
- Responsive UI Design
- Apache Tomcat Deployment
- AWS EC2 Hosting
- Git & GitHub Version Control

---

## 🔮 Future Enhancements

- Online Payment Gateway
- Razorpay / Stripe Integration
- Real-time Order Tracking
- Email Notifications
- Push Notifications
- AI-based Food Recommendations
- Docker Deployment
- CI/CD Pipeline using GitHub Actions

---

## 👨‍💻 Author

**Naveenraj M**

📧 Email:
naveen102037@gmail.com

🔗 LinkedIn:
https://linkedin.com/in/naveenrajmicheal

💻 GitHub:
https://github.com/Naveenraj990

---

## ⭐ Support

If you found this project useful, please consider giving it a ⭐ on GitHub.

It motivates me to build more real-world projects.
