# 🏨 Hotel Management System

A simple **Hotel Management System** developed in **Java** to manage hotel room bookings, customer details, room searches, billing, and customer checkouts.

This project is a **console-based application** designed to demonstrate practical Java programming concepts such as **classes, objects, constructors, methods, ArrayList, loops, conditional statements, switch-case, and user input handling**.

---

## 📌 Project Overview

The Hotel Management System allows hotel staff to perform basic hotel operations through a simple menu-driven interface.

The system provides options to:

- 🛏️ Book a hotel room
- 👤 Store customer information
- 📋 Display customer details
- 🔍 Search for a room
- 💰 Calculate the total room bill
- 🚪 Check out a customer
- ❌ Exit the application

The application stores active room records using Java's `ArrayList`.

---

## ✨ Features

### 1. 🛏️ Book Room
Users can book a room by entering:

- Room Number
- Customer Name
- Number of Days

The system automatically calculates the total bill based on the number of days.

**Room Rent:** ₹2000 per day.

### 2. 📋 Display Customer Details

Displays information about all currently booked rooms, including:

- Room Number
- Customer Name
- Number of Days Stayed
- Total Bill

### 3. 🔍 Search Room

Users can enter a room number to search for a specific customer's booking.

If the room exists, its complete details are displayed.

### 4. 🚪 Customer Checkout

Users can enter a room number to check out a customer.

After successful checkout, the room record is removed from the active booking list.

### 5. 💰 Automatic Bill Calculation

```text
Total Bill = Number of Days × ₹2000
```

For example:

```text
Days Stayed = 3
Room Rent = ₹2000/day

Total Bill = 3 × 2000
           = ₹6000
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| ☕ Java | Main programming language |
| 📦 ArrayList | Store hotel room records |
| ⌨️ Scanner | Take input from the user |
| 🧱 OOP | Classes, objects, constructors and methods |
| 🔀 Switch-Case | Menu selection |
| 🔁 Loops | Repeated menu operations |

---

## 🧠 Java Concepts Used

This project demonstrates:

- Classes and Objects
- Constructors
- Encapsulation
- Methods
- ArrayList
- Scanner
- `if-else` statements
- `switch-case`
- `do-while` loop
- Enhanced `for` loop
- Lambda expression with `removeIf()`
- Variables and data types
- User input handling

---

## 📂 Project Structure

```text
HotelManagementSystem/
│
├── HotelManagementSystem.java
├── HotelManagementSystem.class
└── HotelRoom.class
```

### `HotelRoom`

The `HotelRoom` class represents a hotel room booking.

It stores:

```text
Room Number
Customer Name
Number of Days
Bill
```

The bill is automatically calculated when a room object is created.

### `HotelManagementSystem`

This is the main class of the application.

It provides the menu and handles:

```text
1. Book Room
2. Display Customer Details
3. Search Room
4. Checkout Customer
5. Exit
```

---

## 🚀 How to Run

### Prerequisites

Make sure Java is installed on your computer.

Check the Java version:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

### Step 1: Clone the Repository

```bash
git clone https://github.com/pawanidhiman712/HotelManagementSystem.git
```

### Step 2: Open the Project

```bash
cd HotelManagementSystem
```

### Step 3: Compile the Program

```bash
javac HotelManagementSystem.java
```

### Step 4: Run the Program

```bash
java HotelManagementSystem
```

---

## 💻 Sample Menu

```text
===== Hotel Management System =====
1. Book Room
2. Display Customer Details
3. Search Room
4. Checkout Customer
5. Exit

Enter your choice:
```

---

## 📊 Example

### Booking a Room

```text
Enter Room Number: 101
Enter Customer Name: Pawani
Enter Number of Days: 3

Room Booked Successfully!
```

### Customer Details

```text
Room Number: 101
Customer Name: Pawani
Days Stayed: 3
Total Bill: 6000.0
```

### Checkout

```text
Enter Room Number for Checkout: 101

Customer Checked Out Successfully!
```

---

## 🎯 Project Objectives

1. To understand the fundamentals of Java programming.
2. To implement Object-Oriented Programming concepts.
3. To learn how to use collections such as `ArrayList`.
4. To develop a menu-driven console application.
5. To understand how real-world problems can be converted into programming solutions.
6. To implement basic hotel room management operations.

---

## 🔮 Future Improvements

The project can be further improved by adding:

- 🔐 Admin and customer login
- 🗄️ MySQL database integration
- 🛏️ Multiple room types
- 💳 Online payment functionality
- 📅 Check-in and check-out dates
- 🧾 Printable invoices
- 🏨 Room availability management
- 📊 Admin dashboard
- 🖥️ GUI using Java Swing or JavaFX
- 💾 Permanent data storage

---

## 👩‍💻 Author

**Pawani Dhiman**

B.Tech – Artificial Intelligence & Machine Learning

GitHub: [pawanidhiman712](https://github.com/pawanidhiman712)

---

## 📄 License

This project is created for **educational and academic purposes**.
