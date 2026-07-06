Hostel Food Ordering System – Spring Boot Backend

The system allows users to view food items, place orders, and manage food menus through a REST API.

The main goal of this project was to learn how to build a real backend application using Spring Boot, implement authentication, and work with relational databases.

Tech Stack

Java
Spring Boot
Spring Security
JWT Authentication
Spring Data JPA (Hibernate)
MySQL
Maven
Swagger (OpenAPI)
Postman (for API testing)

Features

User Authentication
User registration
User login
JWT based authentication
Role based access (Admin / User)

Food Management

Add food items (Admin only)
Update food items
Delete food items
View available food items
Order Management

Place food orders

Automatic order price calculation
View all orders
View orders by user
Project Structure

The project follows a layered architecture:

controller → service → repository → database

Main packages:

com.hostel.foodorder

controller   → REST API endpoints
service      → Business logic
repository   → Database access using JPA
entity       → Database entities
dto          → Request/Response objects
security     → JWT authentication logic
config       → Swagger configuration
exception    → Global exception handling
Database Design

Main tables used in this project:

Users

Stores registered users.

id
name
email
password
role
created_at
Food Items

Stores food menu items.

id
name
description
price
category
available
Orders

Stores order details.

id
user_id
total_price
status
created_at
Order Items

Stores items inside an order.

id
order_id
food_item_id
quantity
price
API Endpoints
Authentication

Register User
POST /api/auth/register

Login
POST /api/auth/login
Food APIs

Get all food items
GET /api/foods

Add food item (Admin)
POST /api/foods

Update food item
PUT /api/foods/{id}

Delete food item
DELETE /api/foods/{id}

Order APIs
Place order
POST /api/orders

Get all orders
GET /api/orders

Get orders by user
GET /api/orders/user/{userId}
API Testing

The APIs were tested using Postman.
Steps followed during testing:

Register a user
Login to receive JWT token
Add the token in Authorization header
Add food items
Place order
View orders

Swagger API Documentation

Swagger UI is available at:
http://localhost:8080/swagger-ui/index.html
Swagger provides an interactive interface to test all APIs.

What I Learned From This Project

Through this project I learned:
Building REST APIs using Spring Boot
Understanding Spring MVC architecture
Working with JPA and Hibernate
Designing entity relationships
Implementing JWT based authentication
Handling API requests using Postman
Documenting APIs using Swagger
