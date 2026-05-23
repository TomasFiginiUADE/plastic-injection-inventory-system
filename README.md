# Plastic Injection Inventory System

Inventory management system developed in Java and MySQL based on real industrial processes from a plastic injection factory.

---

## Features

- Product management
- Inventory visualization
- Add new products
- Update stock
- Delete products
- Console interaction system
- MySQL database integration
- JDBC connection
- DAO architecture implementation

---

## Technologies Used

- Java 17
- MySQL
- JDBC
- Maven
- IntelliJ IDEA

---

## Project Structure

```text
src/main/java

├── model
│   └── Product.java

├── dao
│   └── ProductDAO.java

├── database
│   └── DatabaseConnection.java

└── Main.java
```

---

## Database Model

The system manages industrial plastic injection products including:

- Tarugo 6mm
- Tarugo 8mm
- Tarugo 10mm
- Tarugo 12mm

Each product contains:

- Product ID
- Product name
- Size in millimeters
- Type (Con Tope / Sin Tope)
- Units per bag
- Stock quantity
- Price in ARS

---

## CRUD Operations Implemented

### CREATE
Add new products to the database.

### READ
Display inventory information directly from MySQL.

### UPDATE
Update stock quantity for existing products.

### DELETE
Delete products from the database.

---

## Technical Concepts Applied

- Object-Oriented Programming (OOP)
- DAO Pattern
- JDBC Integration
- SQL Queries
- PreparedStatement usage
- Database Persistence
- Console Input Handling
- Layered Architecture

---


## Screenshots

### Main Menu

![Main Menu](screenshots/menu.jpeg)

### Product List

![Main Menu](screenshots/ProductList.jpeg)
### CRUD Operations

![Main Menu](screenshots/UpdateTest.jpeg)
![Main Menu](screenshots/UpdateResult.jpeg)
---
## Database Setup

1. Install MySQL Server
2. Open MySQL Workbench
3. Run the SQL script located in:

```text
sql/setup.sql
```

This will automatically create:
- the database
- the products table
- sample inventory data

---
## Author

Developed by Tomas Figini