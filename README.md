# Student Management System (Java | JDBC | File Handling)

A **menu-driven Java application** that demonstrates how to store student data using **File Handling**, read the data from a text file, and persist it into a **MySQL database using JDBC**.  
The project also supports **update, delete, and view operations** on student records.

---

## 📌 Features

- Add student details using console input
- Store student data in a text file (`Student.txt`)
- Read student data from file and insert into MySQL database
- Update student name using Student ID
- Delete student records by age
- View all students from database
- Uses JDBC transactions for data consistency

---

## 🛠️ Technologies Used

- **Java (Core Java)**
- **JDBC**
- **MySQL**
- **File Handling** (`BufferedReader`, `BufferedWriter`)
- **Collections** (`LinkedList`)
- **Exception Handling**
- **Try-with-resources**

---

## 📂 Project Structure

StudentManagement/
│
├── Student.java
├── Student.txt
└── README.md


---

## 🗄️ Database Configuration

### Database Name
StudentManagement

### Table Structure

sql
CREATE TABLE Student (
    Id INT PRIMARY KEY,
    Name VARCHAR(100),
    Age INT,
    Email VARCHAR(100),
    Department VARCHAR(50)
);

📋 Application Menu

1. Insert Student → File → Database
2. Update Student Name
3. Delete Student by Age
4. View All Students
5. Exit




🔄 Application Flow
1️⃣ Insert Student (File → DB)

User enters student details

Data is written into Student.txt

File data is read using BufferedReader

Data is inserted into MySQL using JDBC batch processing

2️⃣ Update Student Name

Updates student name using student ID

3️⃣ Delete Student

Deletes students based on age

4️⃣ View Students

Fetches and displays all students from database



📁 File Format (Student.txt)
Id,Name,Age,Email,Department


Example:

101,Amar,21,amar@gmail.com,CSE
102,Ravi,22,ravi@gmail.com,IT



🔐 JDBC Concepts Implemented

DriverManager.getConnection()

PreparedStatement

Batch Processing (addBatch())

Transaction Management (setAutoCommit(false), commit())

Try-with-resources

SQL Injection prevention




▶️ How to Run the Project

Install MySQL

Create database and table using the SQL provided

Update database credentials in Student.java

Compile and run the program

Use the menu to perform operations



⚠️ Important Notes

Auto-commit is disabled to ensure transactional safety

File acts as intermediate storage before DB insertion

Batch processing improves performance



