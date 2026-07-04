# Library Management System

A Spring Boot library management system with a REST API and a simple web UI
for managing a book catalogue (create, retrieve, update, delete).

## Run Locally

### Prerequisites
- JDK 21 or newer

### Steps
```bash
git clone https://github.com/elviscfj/group10-library-managemnt.git
cd group10-library-managemnt
./mvnw spring-boot:run
```
Then open **<http://localhost:8080>** in your browser for the **web UI**
(list, add, toggle availability, and delete books).

The REST API lives under `/api/books`. Read endpoints (`GET`) are public;
write endpoints (`POST`/`PUT`/`DELETE`) require HTTP Basic authentication —
username `admin`, password `password`.

```bash
# public read
curl http://localhost:8080/api/books

# authenticated write
curl -u admin:password -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert C. Martin","available":true}'
```

## Run with Docker (pull from Docker Hub)

### Prerequisites
- Docker

### Steps
- Open Docker Desktop
```bash
docker pull elvisfeng/library-management:latest
docker run -p 8080:8080 elvisfeng/library-management:latest
```
Then open **<http://localhost:8080>** for the web UI.

