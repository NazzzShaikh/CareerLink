# 🚀 CareerLink – Smart Recruitment & Networking System

## 📌 Overview
**CareerLink** is a Java-based console application designed to connect **Admins, Companies, and Users** in a single recruitment ecosystem.

It allows:
- Admins to manage the system
- Companies to hire candidates
- Users to apply for jobs and build professional networks

---

## 🎯 Features

### 🔐 Admin Module
- Admin Login / Logout
- Add, Update, Delete Companies
- View All Companies & Users
- Delete Users
- Generate Reports (User & Company)
- View Login History

---

### 🏢 Company Module
- Company Login & Registration
- View Company Details
- Update Company Information
- Delete Company Account
- View Job Applications
- Accept / Reject Candidates
- Manage Application Status

---

### 👤 User Module
- User Signup (with validation)
- User Login
- Apply for Jobs
- View Applied Jobs & Status
- Search Companies (by name & field)
- Create Resume (stored in DB using CLOB)
- Profile & Bio Management

---

## 🤝 Networking System (Custom Data Structure 🔥)

This project includes a **manual implementation of a Stack using Linked List** to manage user connections (followers).

### 📌 Concept
- Each user can follow/unfollow others
- Profiles are stored in a stack
- Implemented using:
  - Node class
  - Profile class
  - StackProfile class

### ⚙️ Operations Implemented
- push() → Add follower
- delete() → Remove follower
- display_YourFlo() → View followers
- set() → Load followers from database

### 💡 Why it's special?
✔ Real-world use of Data Structures  
✔ Stack implemented manually (no Java Collections)  
✔ Integrated with database (JDBC)

---

## 🛠️ Technologies Used
- Java (Core + OOP)
- JDBC
- MySQL
- File Handling (FileReader, FileWriter)
- Data Structures (Stack using Linked List)
- Stored Procedures

---

## 🗄️ Database Tables
- admin
- user
- company
- job_applied_to
- accepted_user
- rejected_user
- login_history
- bio
- following

---

## 📂 Project Structure

```
CareerLink
├── AdminManagement
│   └── Admin.java
│
├── CompanyManagement
│   └── Company.java
│
├── UserManagement
│   ├── User.java
│   ├── StackProfile.java
│   ├── Node.java
│   └── Profile.java
│
├── DataConnect1
│   └── DataConnect.java
│
├── Menu.java
└── README.md
```

## ⚙️ How to Run

1. Clone Repository
git clone https://github.com/your-username/CareerLink.git

2. Setup Database
- Create MySQL database
- Add required tables
- Update DB connection in DataConnect.java

3. Run Project
- Open in IntelliJ / Eclipse
- Run Menu.java

---

## 🔑 Core Functionalities

### Admin
- adminLogin()
- addCompany()
- updateCompany()
- deleteCompany()
- generateReports()

### Company
- companyLogin()
- viewApplication()
- acceptUser()
- rejectUser()
- updateCompanyDetails()

### User
- userLogin()
- userSignUp()
- applyForJob()
- createResume()
- viewApplication()

### Networking (Data Structure)
- push() (Follow user)
- delete() (Unfollow user)
- display_YourFlo()

---

## ⚠️ Known Issues
- Passwords stored in plain text
- SQL Injection risk (string concatenation used)
- Minor table naming inconsistencies
- Console-based UI only

---

## 🚀 Future Enhancements
- Password Encryption (BCrypt)
- Web Version (Spring Boot + React)
- Admin Dashboard
- Resume Upload (PDF)
- Notification System

---

## 💡 Highlights
✔ Combines Job Portal + Social Network  
✔ Uses Custom Data Structures in real project  
✔ Implements JDBC + Stored Procedures  
✔ Includes File Handling + Database Integration  

---

## 👨‍💻 Author
Naznin Shaikh (Nezuko)  
Computer Engineering Student  

---

## ⭐ Final Note
This project demonstrates strong understanding of:
- Java Backend Development
- Database Management
- Data Structures in Real Applications
