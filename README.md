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

## Future Improvements

- Product search filters
- Authentication system
- Graphical user interface
- REST API with Spring Boot
- Production reports
- Export inventory reports

---

## Screenshots

### Main Menu

(Add screenshot here)

### Product List

(Add screenshot here)

### CRUD Operations

(Add screenshot here)

---

## Author

Developed by YOUR NAME