 # 🛒 Product Catalog API

## 📌 Overview
This project is a REST API for managing a product catalog in an e-commerce platform.

The system supports multiple producers and allows products to have dynamic attributes (key-value pairs), making it flexible for handling different product types (e.g. phones, TVs, laptops, etc.).

This project was developed as part of a technical assessment for a Support Java Developer position.

<br>

## 🚀 Tech Stack

- **Java:** 21
- **Framework:** Spring Boot 3
- **ORM:** Spring Data JPA
- **Database Migrations:** Liquibase
- **Database:** H2 (in-memory)
- **Build Tool:** Maven

<br>

## 🧠 Features

### ✅ Core Functionality
- Create a product
- Get all products
- Update a product
- Delete a product

### ✅ Advanced Features (Bonus)
- Product filtering (by name, producer, price range)
- Producer management (create, list)
- Dynamic product attributes (flexible structure)
- Validation for incoming requests
- Global exception handling

<br>

## 📦 API Endpoints

### 📌 Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/products` | Get all products |
| `GET` | `/api/v1/products/search` | Search/filter products |
| `POST` | `/api/v1/products` | Create a new product |
| `PUT` | `/api/v1/products/{id}` | Update an existing product |
| `DELETE` | `/api/v1/products/{id}` | Delete a product |

<br>

### 📌 Producers

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/producers` | Get all producers |
| `POST` | `/api/v1/producers` | Create a new producer |

<br>

## 🔍 Example Requests

### ➕ Create Product

```http
POST /api/v1/products
Content-Type: application/json

{
  "name": "iPhone 15",
  "description": "Latest Apple phone",
  "price": 999.99,
  "producerId": 2,
  "attributes": [
    { "key": "color", "value": "black" },
    { "key": "memory", "value": "128GB" }
  ]
}

```
<br>


⚙️ Setup & Run
1. Clone repository
```Bash
git clone [https://github.com/your-username/product-catalog-api.git](https://github.com/your-username/product-catalog-api.git)
cd product-catalog-api
```
3. Run application
```Bash
mvn spring-boot:run
```
4. Access application
API base URL: http://localhost:8080
```H2 Console: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:productdb

User: sa

Password: (leave empty)
```

<br>

## 🗄️ Database

Database schema is managed via Liquibase.
On application startup:
Tables are created automatically.
Initial producers are inserted (e.g. Samsung, Apple).

<br>

## 🧪 Testing

You can test the API using:

Postman

cURL
 

<br>

## 📁 Project Structure

```Plaintext
src/main/java/com/marko/product_catalog/
├── controller/     # REST API Controllers
├── service/        # Business Logic
├── repository/     # Data Access Layer (Spring Data JPA)
├── model/          # JPA Entities
├── dto/            # Data Transfer Objects & Records
├── mapper/         # Object Mapping Logic
├── exception/      # Global Error Handling
└── specification/  # JPA Specifications for Filtering
```
