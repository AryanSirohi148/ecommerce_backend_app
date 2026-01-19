# E-Commerce Backend API (Spring Boot)

This project is a Spring Boot–based backend application that provides core e-commerce functionality.
It is designed as a minimal and clean backend system focusing on API flow and backend architecture.

---

## Features

- Product Management
- Cart Management
- Order Processing
- Mock Payment Integration with asynchronous webhook simulation

---

## Tech Stack

- Java 17
- Spring Boot
- MongoDB
- Maven

---

## Prerequisites

Before running the project, make sure you have:

- Java 17 installed
- MongoDB running on port 27017
- Maven installed

---

## Setup

1. Start MongoDB locally.
2. Import the project into your IDE or open it in terminal.
3. The application runs on port `8080`.

---

## Running the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or directly run the `EcommerceApplication` class from your IDE.

Application will start at:

```
http://localhost:8080
```

---

## API Endpoints

### Products
- `POST /api/products` → Create a product
- `GET /api/products` → Fetch all products

### Cart
- `POST /api/cart/add` → Add item to cart
- `GET /api/cart/{userId}` → View user cart
- `DELETE /api/cart/{userId}/clear` → Clear cart

### Orders
- `POST /api/orders` → Create order from cart
- `GET /api/orders/{orderId}` → View order details

### Payments
- `POST /api/payments/create` → Initiate mock payment

After payment creation, the system automatically triggers a webhook after 3 seconds to update payment status to **SUCCESS**.

---

## Sample Data

If no products are present at startup, the application automatically inserts sample items:

- Laptop
- Mouse
- Keyboard

---

## Notes

- Authentication is not implemented in this project.
- `userId` is handled as a simple string for demonstration purposes.
- Input validation is intentionally kept minimal to focus on backend workflow.
- This project is intended for learning and backend practice.

---

## Project Purpose

This application was built to understand:

- REST API design
- Spring Boot layered architecture
- MongoDB integration
- Cart → Order → Payment flow
- Asynchronous processing using mock webhooks
