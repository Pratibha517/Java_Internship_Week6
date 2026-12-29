# Inventory Management System

## Project Description
The Inventory Management System is a console-based Java application developed to manage product records. It allows users to add, view, search, update and delete products. It also supports file storage and background inventory backup.

## Features
- Add new products
- Add electronics products with warranty
- View all products
- Search products by ID
- Update product price and quantity
- Delete products
- Save and load inventory data using files
- Create inventory backups using multithreading

## Technologies Used
- Java
- Object-Oriented Programming
- ArrayList
- File Handling
- Exception Handling
- Multithreading
- Git and GitHub
- Visual Studio Code

## Java Concepts Used
- Classes and Objects
- Constructors and `this` keyword
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction using Interface
- Exception Handling
- ArrayList Collection
- File Handling
- Multithreading using Thread and Runnable

## Project Structure
```text
Java_Internship_Week6/
│
├── InventoryManagementSystem/
│   ├── Main.java
│   ├── Product.java
│   ├── InventoryManager.java
│   ├── DataStorage.java
│   ├── FileDataStorage.java
│   ├── ElectronicsProduct.java
│   └── BackupTask.java
│
├── inventory.txt
└── .gitignore
```

## How to Run the Project

1. Install Java JDK.
2. Open the project folder in VS Code.
3. Open the terminal in the project root.
4. Compile the Java files:

```bash
javac InventoryManagementSystem/*.java
```

5. Run the application:

```bash
java InventoryManagementSystem.Main
```

## Future Improvements
- Add a graphical user interface.
- Add user login and authentication.
- Generate inventory reports.
- Add low-stock alerts.

## Conclusion
This project demonstrates the practical implementation of Java programming concepts through a simple Inventory Management System. It provides basic product management, permanent file storage and background backup functionality.