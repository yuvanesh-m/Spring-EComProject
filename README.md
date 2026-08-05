# 🛒 Spring Boot E-Commerce Project

A backend E-Commerce application developed using **Spring Boot** following a layered architecture. The application exposes REST APIs, integrates with MySQL using Spring Data JPA, and is fully **Dockerized** using Docker and Docker Compose.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 4.1.0
- Spring MVC
- Spring Data JPA
- MySQL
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
- Dependency Injection
- Dockerized Spring Boot Application
- Multi-container deployment using Docker Compose
- Automatic MySQL container initialization
- Persistent MySQL storage using Docker Volumes
- Health Check support for MySQL container
- Spring Boot DevTools support during development

---

## 🐳 Docker Support

This project is fully containerized.

### Docker Components

- Dockerfile for packaging the Spring Boot application.
- Docker Compose for orchestrating multiple containers.
- MySQL 8.0 container.
- Spring Boot application container.
- Docker Network for container communication.
- Docker Volume for persistent MySQL data.
- Health Check to ensure MySQL starts before the application.

### Build Docker Image

```bash
mvn clean package

docker build -t spring-ecom-app .
```

### Run Using Docker Compose

```bash
docker compose up --build
```

or

```bash
docker-compose up --build
```

### Stop Containers

```bash
docker compose down
```

---

## 🏗 Docker Architecture

```
                    Docker Compose
                           │
        ┌──────────────────┴──────────────────┐
        │                                     │
        ▼                                     ▼
 Spring Boot Container              MySQL Container
      (ecom-app)                       (mysql-db)
            │                               │
            └──────── ecom-network ─────────┘
                         │
                   Docker Volume
                    (mysql-data)
```

---

## 🛠 Project Structure

```
SpringBootProject
│
├── src/
├── target/
│     └── ecom-app.jar
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---


---

## 👨‍💻 Author

**Yuvanesh M**

GitHub: https://github.com/yuvanesh-m
