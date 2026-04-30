# 🎉 Smart Event Management System (College)

A simple **Smart Event Management System** built using **Java Swing, JDBC, and MySQL**.
This application helps colleges manage event details efficiently through a user-friendly GUI.

---

## 🚀 Features

* ➕ Add Event
* 📋 View Events
* ✏️ Update Event
* ❌ Delete Event
* 🏫 Manage college events digitally
* 💻 GUI using Java Swing

---

## 🛠️ Technologies Used

* Java (Swing)
* JDBC (Java Database Connectivity)
* MySQL (Database)

---

## 🗄️ Database Setup

Run the following SQL commands:

```sql id="j3u9z2"
CREATE DATABASE event_db;

USE event_db;

CREATE TABLE events (
    id INT PRIMARY KEY AUTO_INCREMENT,
    event_name VARCHAR(100),
    event_date VARCHAR(20),
    venue VARCHAR(100)
);
```

---

## ⚙️ Setup Instructions

### 1. Clone Repository

```bash id="x1mzqv"
git clone https://github.com/your-username/smart-event-management.git
cd smart-event-management
```

---

### 2. Add MySQL Connector

Download **MySQL Connector JAR** and place it in the project folder.

---

### 3. Update Database Credentials

Open `EventManagementApp.java` and update:

```java id="5s8k4n"
"root",
"your_password"
```

---

### 4. Compile and Run

#### 👉 Windows (PowerShell)

```bash id="6tw9r1"
javac -cp ".;mysql-connector-j-9.6.0.jar" EventManagementApp.java
java -cp ".;mysql-connector-j-9.6.0.jar" EventManagementApp
```

#### 👉 Linux/Mac

```bash id="q9t8bx"
javac -cp ".:mysql-connector-j-9.6.0.jar" EventManagementApp.java
java -cp ".:mysql-connector-j-9.6.0.jar" EventManagementApp
```

---

## 📂 Project Structure

```id="s8t5k1"
smart-event-management/
│── EventManagementApp.java
│── mysql-connector-j-9.6.0.jar
```

---

## 📸 Output

A GUI window with buttons:

* Add Event
* View Events
* Update Event
* Delete Event

---

## 📌 Notes

* Ensure MySQL server is running
* Database name: `event_db`
* Table name: `events`

---

## 👩‍💻 Author
Priya SL

Priya S Patil
