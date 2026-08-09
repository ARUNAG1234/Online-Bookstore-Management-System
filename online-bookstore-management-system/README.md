# Online Bookstore Management System

A full-stack online bookstore application built with Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate, MySQL and Thymeleaf.

## Features

- User registration and database-backed authentication
- Login and logout
- USER and ADMIN roles
- Search books by title, author or category
- Admin book CRUD
- Add books to cart
- Update cart quantity
- Remove cart items
- Stock validation
- Checkout and order creation
- Order history
- Payment simulation with payment records
- MySQL persistence
- Form validation
- Responsive UI

## Technologies

- Java 17
- Spring Boot 3
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- Maven
- HTML5
- CSS3

## Database Setup

Create the database:

```sql
CREATE DATABASE bookstore_db;
```

Then update:

`src/main/resources/application.properties`

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Never commit your real password.

## Run

```bash
mvn clean install
mvn spring-boot:run
```

Open:

`http://localhost:8080`

## First User

Register a new account from the registration page. New accounts receive the USER role.

To create an ADMIN account for a local/demo installation, you can change the role in the database after registration:

```sql
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

Do this only for a local/demo account.

## Main URLs

- `/login`
- `/register`
- `/books`
- `/cart`
- `/orders`
- `/books/new` (ADMIN)
- `/books/edit/{id}` (ADMIN)
- `/books/delete/{id}` (ADMIN)

## Payment

The payment module is intentionally a simulation. It stores the selected payment method and marks the payment as SUCCESS. No real card, UPI or banking credentials are collected.

For production, integrate a real payment provider and never store sensitive payment credentials.

## Author

Aruna G.
