# Spring Security + H2 Demo

Educational Spring Boot project demonstrating how Spring Security works
using H2 database and HTTP Basic authentication.

## Tech Stack
- Java 17+
- Spring Boot 3+
- Spring Security 6+
- Spring Data JPA
- H2 Database

## Features
- Public and protected endpoints
- User authentication with Spring Security
- Password encryption using BCrypt
- H2 in-memory database
- Modern SecurityFilterChain configuration (no deprecated APIs)

## Endpoints

### Public
GET api/public
POST api
http://localhost:8080/h2-console

### Private
GET api/private

```json
{
  "username": "username",
  "password": "password",
  "role": "ADMIN"
}
