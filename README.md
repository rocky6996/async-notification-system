# Asynchronous Notification & Job Queue System

A scalable backend system that processes notification jobs asynchronously using a queue-based architecture.  
The system decouples API request handling from background job execution to improve performance, reliability, and scalability.

---

## 🚀 Overview

In real-world applications, time-consuming operations such as sending emails, notifications, or background processing should not block user requests.

This project demonstrates an **industry-grade asynchronous processing system** using a **producer–consumer model**, where:
- The API service handles client requests.
- A Redis queue buffers jobs.
- A worker service processes jobs asynchronously in the background.

---

## 🏗 Architecture

### Architecture Diagram
<img width="2242" height="742" alt="design" src="https://github.com/user-attachments/assets/b366d3ff-c2df-47cd-a921-2f4903e2d420" />




### Flow Explanation
1. Client submits a job request to the API service.
2. API service validates the request and stores job metadata in PostgreSQL.
3. Job ID is pushed to Redis queue.
4. Worker service consumes jobs from Redis asynchronously.
5. Worker processes the job and updates job status in PostgreSQL.

### Job Lifecycle
QUEUED → PROCESSING → SUCCESS

yaml
Copy code

---

## 🧩 System Components

### 1️⃣ API Service
- Exposes REST APIs for job submission
- Validates incoming requests
- Persists job details in PostgreSQL
- Pushes job IDs into Redis queue

### 2️⃣ Worker Service
- Runs independently as a background service
- Polls Redis queue continuously
- Processes jobs asynchronously
- Updates job status in PostgreSQL

### 3️⃣ Redis
- Acts as an in-memory message queue
- Enables decoupling between API and worker services

### 4️⃣ PostgreSQL
- Stores job metadata and lifecycle state
- Enables monitoring and auditing of jobs

---

## 🛠 Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot
- **Queue:** Redis
- **Database:** PostgreSQL
- **Build Tool:** Maven
- **Architecture Pattern:** Producer–Consumer

---

## 🔑 Key Concepts Demonstrated

- Asynchronous job processing
- Queue-based backend design
- Background worker execution
- Service decoupling
- Scalable system architecture
- Job lifecycle management

---

## ▶️ How to Run Locally

### Prerequisites
- Java 17
- Maven
- Redis
- PostgreSQL

### Steps

1. Start Redis server
2. Start PostgreSQL and create database:
   ```sql
   CREATE DATABASE notification_db;
Configure database credentials in application.yml

Run API Service:

bash

mvn spring-boot:run
Run Worker Service:

```bash

mvn spring-boot:run
📌 Sample API Request
```
POST /api/jobs


```
{
  "type": "EMAIL",
  "payload": "Hello user@gmail.com",
  "priority": "HIGH"
}
```
Sample Response
```
{
  "jobId": "uuid",
  "status": "QUEUED"
}
```
📊 Database Verification
sql
```
SELECT job_id, status FROM jobs ORDER BY created_at DESC;
Expected status transitions:

```

```
QUEUED → PROCESSING → SUCCESS
```
🔮 Future Enhancements
Retry mechanism with exponential backoff

Dead Letter Queue (DLQ)

Admin APIs for job monitoring and manual retries

Metrics and monitoring endpoints

Docker & Docker Compose support

👤 Author
Ramit Kumar Sahoo
GitHub: https://github.com/rocky6996
