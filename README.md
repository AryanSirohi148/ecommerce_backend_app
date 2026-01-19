# Minimal E-Commerce Backend API

This is a Spring Boot application that implements a minimal e-commerce backend with the following features:
- Product Management
- Cart Management
- Order Management
- Payment Integration (Mock with async webhook)

## Prerequisites
- Java 17
- MongoDB (running on default port 27017)
- Maven

## Setup
1.  Ensure MongoDB is running locally.
2.  Import the project into your IDE or run via command line.
3.  The application uses `server.port=8080`.

## Running the Application
```bash
# If using mvn wrapper (not included in this generated set, assuming system maven)
mvn spring-boot:run
```
Or run the `EcommerceApplication` class from your IDE.

## API Endpoints (Postman)
See the assignment details for full request/response formats.

### Products
- `POST /api/products` - Create product
- `GET /api/products` - List products

### Cart
- `POST /api/cart/add` - Add to cart
- `GET /api/cart/{userId}` - View cart
- `DELETE /api/cart/{userId}/clear` - Clear cart

### Orders
- `POST /api/orders` - Create order from cart
- `GET /api/orders/{orderId}` - Get order details

### Payments
- `POST /api/payments/create` - Initiate payment (Mock)
    - Automatically triggers webhook after 3 seconds to set status to SUCCESS.

## Sample Data
On startup, if no products exist, 3 sample products (Laptop, Mouse, Keyboard) are automatically created.

## Notes
- Validation is minimal as per assignment scope.
- `userId` is plain string, no authentication implemented as it was not explicitly requested in the "Minimal" scope beyond having a USER entity.
