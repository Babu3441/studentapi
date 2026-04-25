# 🎓 Student Management System (Java + MySQL + JDBC)

A backend project built using Spring Boot that provides REST APIs to manage student records.This project demonstrate CRUD operations,
validation,exception handling,and database integration.

---

## 📌 Features

* ➕ Add new student records
* 📖 View all students
* ✏️ Update student details
* ❌ Delete student records
* 🔍 Search students by ID
* 🧩 Modular and scalable code structure
* 🔐 Exception handling and input validation
* Database integration(H2/MySQL)

---

## 🛠️ Tech Stack

* **Language:** Java
* **Spring Boot
* **Database:** MySQL
* **Connectivity:** JDBC (Java Database Connectivity)
* **IDE:** VS Code
* **Build Tool (optional):** Maven / Manual

---

## 📂 Project Structure

```
StudentManagementSystem/
│
├── src/
│   ├── dao/
│   │   └── StudentDAO.java
│   ├── model/
│   │   └── Student.java
│   ├── util/
│   │   └── DBConnection.java
│   └── main/
│       └── Main.java
│
├── lib/ (JDBC Driver)
├── README.md

```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/yourusername/student-management-system.git
cd student-management-system
```

### 2️⃣ Setup MySQL Database

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(50)
);
```

---

### 3️⃣ Add MySQL JDBC Driver

Download MySQL Connector/J and place it in the `lib/` folder.

---

### 4️⃣ Configure Database Connection

Update your credentials in:

```
DBConnection.java
```

```java
private static final String URL = "jdbc:mysql://localhost:8080/students";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```


### 5️⃣ Run the Project
*Clone the repository
*Open project in VS Code/intlliJ
*Run StudentapiApplication.java
*Open browser or API tool
*http://localhost:8080/students


## 💡 Key Concepts Demonstrated

* JDBC connection handling
* DAO (Data Access Object) pattern
* Object-Oriented Programming (OOP)
* Exception handling
* Clean and maintainable code

---

## 📸 Sample Console Output

```
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit



## 🚀 Future Enhancements

* GUI using JavaFX / Swing
* REST API using Spring Boot
* Authentication & role-based access
* Pagination & advanced search
* Deployment on cloud

---

## 🧑‍💻 Author

Ankit Priyadarshi
GitHub:
https://github.com/Babu3441
Email:ankitpriyadarshi690@gmail.com

---

## 📄 License

This project is open-source and available under the MIT License.

---

## ⭐ Why This Project Matters

This project is a strong foundation for:

* Backend developer roles
* Java developer interviews
* Understanding real-world database interaction

---
