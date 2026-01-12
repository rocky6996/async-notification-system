# Asynchronous Notification & Job Queue System

A scalable backend system designed to process notification jobs asynchronously using a queue-based architecture.  
The system decouples API request handling from background execution to improve reliability, performance, and scalability.

---

## 🚀 Overview

Modern applications should not perform time-consuming tasks (such as sending emails or notifications) during user requests.  
This project demonstrates an **industry-grade asynchronous processing system** using a **producer–consumer model**.

The API service accepts jobs and immediately responds to the client, while a separate worker service processes the jobs in the background.

---

## 🏗 Architecture

Client
↓
API Service (Spring Boot)
↓
Redis Queue
↓
Worker Service (Spring Boot)
↓
PostgreSQL Database

### job Lifecycle

QUEUED → PROCESSING → SUCCESS


---

## 🧩 Components

### 1️⃣ API Service
- Exposes REST APIs to submit notification jobs
- Validates incoming requests
- Persists job metadata in PostgreSQL
- Pushes job IDs into Redis queue

### 2️⃣ Worker Service
- Runs as a background service
- Continuously polls Redis for new jobs
- Processes jobs asynchronously
- Updates job status in PostgreSQL

### 3️⃣ Redis
- Acts as an in-memory job queue
- Enables decoupling between API and worker services

### 4️⃣ PostgreSQL
- Stores job details and status
- Enables tracking and monitoring of job lifecycle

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
- Queue-based system design
- Service decoupling
- Background worker execution
- Job lifecycle management
- Backend scalability fundamentals

---

## ▶️ How to Run Locally

### Prerequisites
- Java 17
- Maven
- Redis
- PostgreSQL

### Steps

1. Start PostgreSQL and Redis
2. Run API Service for both services:
   ```bash
   mvn spring-boot:run
3.Submit a job:
```bash
POST http://localhost:8080/api/jobs
```
4.Sample API Request
    ```bash
{
}
       
5.Sample Response
  ```bash
{
  "jobId": "uuid",
  "status": "QUEUED"
}
```
📊 Database Check
```bash
SELECT job_id, status FROM jobs ORDER BY created_at DESC;

```
QUEUED → PROCESSING → SUCCESS

## 🏗 Architecture Diagram


<img width="2242" height="742" alt="design" src="https://github.com/user-attachments/assets/dbe8355b-ac1b-4c50-b5af-e3ac133f0ac5" />

🔮 Future Enhancements

Retry mechanism with exponential backoff

Dead Letter Queue (DLQ)

Admin APIs for job monitoring and retry

Metrics and monitoring endpoints

Docker & Docker Compose setup

👤 Author

Ramit Kumar Sahoo
GitHub: https://github.com/rocky6996

