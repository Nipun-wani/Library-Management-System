# 📚 Library Management System

A **Library Management System** built using **Spring Boot**, **Spring Security**, **Hibernate (JPA)**, and **MySQL**. The application streamlines library operations by allowing administrators to manage books, users, and book issuing/returning through a secure authentication system.

---

## 🚀 Features

- 🔐 Secure Admin Authentication using Spring Security
- 📖 Add, Update, Delete, and View Books
- 👤 Manage Library Users
- 📚 Issue and Return Books
- 🗄️ MySQL Database Integration using Spring Data JPA
- 🌐 RESTful API Architecture
- ✅ Input Validation
- ⚡ Layered Architecture (Controller → Service → Repository)

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- HTML
- CSS
- Thymeleaf

---

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── entity
│   │   ├── config
│   │   └── security
│   └── resources
│       ├── templates
│       ├── static
│       └── application.properties
```

---

## ⚙️ How to Run

1. Clone the repository

```bash
git clone https://github.com/Nipun-wani/Library-Management-System.git
```

2. Open the project in IntelliJ IDEA or Eclipse.

3. Configure the MySQL database in `application.properties`.

4. Create the required database.

5. Install Maven dependencies.

6. Run the Spring Boot application.

7. Open your browser and access the application.

---

## 🗄️ Database

**Database:** MySQL

The application stores data related to:

- Books
- Users
- Issued Books

Spring Data JPA is used for database operations.

---

## 📌 Project Highlights

- Built using Spring Boot following Layered Architecture.
- Uses Spring Security for secure authentication.
- Implements CRUD operations for books and users.
- Uses Hibernate ORM for database mapping.
- RESTful design with clean project organization.
- Easy to extend with additional features.

---

## 🔮 Future Enhancements

- JWT Authentication
- Role-Based Access Control (Admin/User)
- Book Reservation System
- Fine Calculation
- Email Notifications
- Search and Filtering
- Pagination and Sorting
- Dashboard Analytics

---

## 👨‍💻 Developer

**Nipun Wani**

- GitHub: https://github.com/Nipun-wani

---
