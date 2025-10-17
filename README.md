# Inventory Management API (Spring Boot)

A complete **Spring Boot REST API** for managing products, suppliers, warehouses, and stock movements.

---

## Features
- Manage **Suppliers** (Add, List, Update, Delete)
- Manage **Products** (Add, List, Update, Delete)
- Manage **Warehouses** (Add, List)
- Record **Stock Movements** (INWARD/OUTWARD)

---
## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Lombok
- Jakarta Validation
---

## API Endpoints

# Suppliers  
- POST /api/suppliers/add-supplier
- GET /api/suppliers/all-supplier
- GET /api/suppliers/supplier/{supplierId}
- PUT /api/suppliers/update-supplier/{supplierId}
- DELETE /api/suppliers/delete-supplier/{supplierId}
# Products
- POST /api/products/add-product
- GET /api/products/all-products
- GET /api/products/product/{productId}
- PUT /api/products/update-product/{productId}
- DELETE /api/products/delete-product/{productId}
# Warehouses
- POST /api/warehouses/add-warehouse
- GET /api/warehouses/all-warehouses

# Stock Movements
- POST /api/movements/record
- GET /api/movements/all
---
## See /docs/screenshots/ for Postman request and response screenshots.
---
## Folder Structure

inventory-management/
├── src/
│   └── main/
│       ├── java/com/example/inventory/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   └── service/impl/
│       └── resources/
│           ├── application.properties
├── docs/
│   └── screenshots/
│       └── (screenshots)
├── .gitignore
├── pom.xml
└── README.md
---

## Author
Shubham B.
