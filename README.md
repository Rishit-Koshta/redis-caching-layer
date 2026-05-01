# 🚀 Spring Boot Notes API with Redis Caching

A high-performance Notes Management REST API built using Spring Boot and Redis.  
This project demonstrates how to optimize database performance by caching frequently accessed data using Redis.

---

## 📌 Project Overview

This application provides REST APIs to:

- Create a note  
- Get a note by ID  
- Get all notes  
- Update a note  
- Delete a note  

Redis is used as a caching layer to reduce repeated database hits and improve response time.

---

## ⚙️ Tech Stack

- Java  
- Spring Boot  
- Spring Data JPA  
- Redis (In-memory cache)  
- MySQL (or any relational DB)  
- Maven  

---

## 🧠 Caching Strategy

This project uses Spring Cache abstraction:

- @Cacheable → Caches data on first fetch  
- @CachePut → Updates cache when data is modified  
- @CacheEvict → Removes cache when data is deleted  

This ensures:
- Faster response times  
- Reduced database load  
- Better scalability  

---

## 🔄 API Endpoints

| Method | Endpoint           | Description        |
|--------|-------------------|--------------------|
| POST   | /note/save        | Create a note      |
| GET    | /note/{noteId}    | Get note by ID     |
| GET    | /note/getAll      | Get all notes      |
| PUT    | /note/{noteId}    | Update a note      |
| DELETE | /note/{noteId}    | Delete a note      |

---

## 🧪 How Caching Works

1. First request → data fetched from DB and cached  
2. Subsequent requests → served directly from Redis  
3. Update/Delete → cache is updated or evicted  

---

## ▶️ How to Run

### 1. Start Redis
```bash
redis-server
```

### 2. Configure application.properties
```properties
spring.redis.host=localhost
spring.redis.port=6379
```

### 3. Run Spring Boot App
```bash
mvn spring-boot:run
```

---

## 🔍 Verify Redis Caching

```bash
redis-cli
keys *
```

You should see keys like:
```
notes::<noteId>
```

---

## 📈 Key Learnings

- Implementing caching in Spring Boot  
- Using Redis for performance optimization  
- Handling cache consistency with updates and deletes  
- Understanding real-world backend optimization  

---

## 🚀 Future Improvements

- Add TTL (cache expiry)  
- Add authentication (JWT)  
- Add monitoring and logging  
- Dockerize the application  

---

## 👨‍💻 Author

Rishit Koshta

---

⭐ If you like this project, consider giving it a star!
