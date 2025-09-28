# Bookstore Management System – REST API (Spring Boot)

Tech: Spring Boot, Spring Data JPA, Spring Security + JWT, MySQL, Swagger, JUnit

## How to Run
1. Update `src/main/resources/application.properties` with your MySQL username/password.
2. `mvn spring-boot:run`
3. Open Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Auth Flow
- Register: `POST /api/register` (body: name, email, password, role=CUSTOMER/ADMIN)
- Login: `POST /api/login` → returns JWT
- Use JWT as `Authorization: Bearer <token>` for protected APIs

## Books API
- GET `/api/books` (public, with pagination & search `?q=`)
- GET `/api/books/{id}`
- POST `/api/books` (ADMIN)
- PUT `/api/books/{id}` (ADMIN)
- DELETE `/api/books/{id}` (ADMIN)

## Orders API
- POST `/api/orders` (CUSTOMER/ADMIN)
- GET `/api/orders` (ADMIN)
- GET `/api/orders/{id}` (CUSTOMER/ADMIN)
- PUT `/api/orders/{id}/status?status=SHIPPED` (ADMIN)
