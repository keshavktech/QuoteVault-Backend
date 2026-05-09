<img width="1490" height="646" alt="Screenshot 2026-05-09 224408" src="https://github.com/user-attachments/assets/249184f1-a5e5-45e4-a937-f84f0e786881" />
# QuoteVault Backend 🔐

A secure, scalable REST API for a quote sharing platform built with Spring Boot.

## Tech Stack
- **Framework:** Spring Boot 3.4
- **Security:** Spring Security + JWT
- **Database:** MySQL + Spring Data JPA
- **Cache:** Redis
- **Storage:** Cloudinary
- **Docs:** Swagger UI (SpringDoc OpenAPI)

## Features
- ✅ User Registration & Login with JWT
- ✅ BCrypt password hashing
- ✅ Role-based access (USER/ADMIN)
- ✅ Quote CRUD with image upload
- ✅ AI image moderation (OpenAI)
- ✅ Save/unsave quotes
- ✅ Redis caching for posts
- ✅ Global exception handling
- ✅ Input validation
- ✅ Swagger API documentation
- ✅ CORS configured

## Project Structure
```
src/main/java/com/example/QuoteVault/
├── config/          # Security, JWT, Cloudinary, CORS config
├── controller/      # REST controllers
├── dto/             # Request/Response DTOs
├── entity/          # JPA entities
├── exception/       # Global exception handler
├── repository/      # JPA repositories
└── service/         # Business logic
```

## Setup

### Prerequisites
- Java 17+
- MySQL 8+
- Redis

### Steps

**1. Clone the repo**
```bash
git clone https://github.com/keshavktech/QuoteVault-Backend
cd QuoteVault-Backend
```

**2. Create MySQL database**
```sql
CREATE DATABASE quotevault;
```

**3. Create `src/main/resources/application.properties`**
```properties
spring.application.name=QuoteVault

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/quotevault
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

# JWT
jwt.secret=your_secret_key_minimum_32_characters
jwt.expiration=86400000

# File Upload
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB

# Cloudinary
cloudinary.cloud-name=your_cloud_name
cloudinary.api-key=your_api_key
cloudinary.api-secret=your_api_secret

# OpenAI (optional)
openai.api.key=your_openai_key
openai.api.url=https://api.openai.com/v1/moderations

# Springdoc
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true
springdoc.api-docs.enabled=true
```

**4. Run**
```bash
./mvnw spring-boot:run
```

## API Documentation
```
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/auth/register` | No | Register user |
| POST | `/auth/login` | No | Login, returns JWT |
| GET | `/auth/me` | Yes | Get current user |
| GET | `/posts` | Yes | Get all quotes |
| POST | `/posts` | Yes | Create quote |
| GET | `/posts/{id}` | Yes | Get quote by id |
| DELETE | `/posts/{id}` | Yes | Delete quote |
| POST | `/saved/{postId}/save` | Yes | Save a quote |
| DELETE | `/saved/{postId}/save` | Yes | Unsave a quote |
| GET | `/saved` | Yes | Get saved quotes |

## Scalability Notes
- **Stateless JWT** — horizontally scalable, no server-side sessions
- **Redis caching** — reduces DB load on frequently accessed posts
- **Modular service layer** — ready for microservices migration
- **Cloudinary** — cloud-based image storage, no local dependencies
- **DTO pattern** — clean separation between API layer and database layer
- **Global exception handling** — consistent error responses

## Frontend Repo
https://github.com/keshavktech/QuoteVault-Frontend
