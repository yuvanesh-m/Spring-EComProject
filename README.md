# 🛒 Spring Boot E-Commerce Project

A backend E-Commerce application developed using **Spring Boot** following a layered architecture. The application exposes REST APIs, integrates with **MySQL** using Spring Data JPA, improves performance with **Redis Caching**, secures APIs using **Spring Security & JWT Authentication**, and is fully containerized using **Docker** and **Docker Compose**.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 4.1.0
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- JJWT
- BCrypt Password Encoder
- MySQL 8.0
- Redis
- Maven
- Lombok
- Docker
- Docker Compose

---

## ✨ Features

- RESTful API Development
- Layered Architecture (Controller → Service → Repository)
- CRUD Operations
- Spring Data JPA Integration
- MySQL Database Connectivity
- Redis Caching
- Spring Cache Abstraction
- Dependency Injection
- Spring Security Integration
- JWT-based Stateless Authentication
- BCrypt Password Encryption
- User Registration & Authentication
- Custom JWT Authentication Filter
- Protected REST APIs
- Dockerized Spring Boot Application
- Multi-container deployment using Docker Compose
- Persistent MySQL & Redis storage using Docker Volumes
- Health Check support for MySQL and Redis containers
- Spring Boot DevTools support during development

---

## 🔐 JWT Authentication

The application uses **Spring Security** with **JWT (JSON Web Token)** to secure REST APIs.

### Authentication Workflow

- User credentials are securely stored using **BCrypt Password Encoding**.
- Users are authenticated using **Spring Security AuthenticationManager**.
- Upon successful authentication, a signed **JWT Token** is generated.
- Every secured request must include the JWT in the **Authorization** header.
- A custom **JWT Filter** validates the token before allowing access to protected resources.
- Stateless authentication eliminates the need for server-side sessions.

### Security Features

- Spring Security Filter Chain
- Stateless Authentication
- JWT Token Generation & Validation
- Custom JWT Filter
- Custom UserDetailsService
- BCrypt Password Encoding

---

## 🚀 Redis Caching

Redis is integrated to cache frequently accessed product data and reduce database queries.

### Cache Annotations Used

- `@Cacheable` – Stores frequently accessed product data in Redis.
- `@CachePut` – Updates the cached product after modification.
- `@CacheEvict` – Removes product data from the cache after deletion.

### Benefits

- Faster API responses
- Reduced MySQL load
- In-memory data access
- Automatic cache expiration (TTL configured)

---

## 🐳 Docker Support

The application is fully containerized.

### Docker Components

- Dockerfile for packaging the Spring Boot application
- Docker Compose for orchestrating multiple containers
- Spring Boot Application Container
- MySQL 8.0 Container
- Redis Container
- Docker Network for inter-container communication
- Persistent Docker Volumes for MySQL and Redis
- Health Checks for MySQL and Redis

---

## 📦 Docker Containers

| **Container** | **Purpose** |
|--------------|-------------|
| ecom-app | Spring Boot Application |
| mysql-db | MySQL Database |
| redis-cache | Redis Cache |

---

## 🏗 Docker Architecture

```text
                    Docker Compose
                           │
      ┌────────────────────┼────────────────────┐
      │                    │                    │
      ▼                    ▼                    ▼
 Spring Boot          MySQL Server          Redis Cache
 (ecom-app)            (mysql-db)         (redis-cache)
      │                    │                    │
      └────────────── ecom-network ─────────────┘
                           │
          ┌────────────────┴────────────────┐
          ▼                                 ▼
     mysql-data                       redis-data
```

---

## ⚙️ Build the Project

```bash
mvn clean package
```

---

## 🐳 Build Docker Image

```bash
docker build -t spring-ecom-app .
```

---

## ▶️ Run Using Docker Compose

```bash
docker compose up --build
```

Run in detached mode:

```bash
docker compose up -d --build
```

---

## ⏹ Stop Containers

```bash
docker compose down
```

Remove containers and volumes:

```bash
docker compose down -v
```

---

## 👨‍💻 Author

**Yuvanesh M**

GitHub: https://github.com/yuvanesh-m
