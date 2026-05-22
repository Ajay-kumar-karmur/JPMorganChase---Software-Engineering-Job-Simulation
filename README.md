# 🚀 Midas Transaction Processing System

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=for-the-badge\&logo=springboot)
![Kafka](https://img.shields.io/badge/Apache_Kafka-Event_Streaming-black?style=for-the-badge\&logo=apachekafka)
![SQL](https://img.shields.io/badge/Database-H2_SQL-blue?style=for-the-badge\&logo=h2database)
![Maven](https://img.shields.io/badge/Build-Maven-red?style=for-the-badge\&logo=apachemaven)
![REST API](https://img.shields.io/badge/API-RESTful-success?style=for-the-badge)

### ⚡ Real-Time Financial Transaction Processing Microservice

*A scalable backend system inspired by enterprise financial architectures and built during the JPMorgan Chase & Co. Forage Software Engineering Simulation.*

</div>

---

# 📌 Overview

The **Midas Transaction Processing System** is a Spring Boot-based backend microservice that simulates a real-world financial transaction workflow.

This project demonstrates:

* ⚡ Event-driven architecture using Apache Kafka
* 🏦 Real-time transaction processing
* 🔄 External REST API integration
* 🗄️ Relational database persistence using Spring Data JPA
* 🧩 Layered backend architecture
* 🧪 Automated testing with embedded Kafka

The application processes incoming transaction events, validates account balances, updates user records, calculates incentives through an external API, and exposes REST endpoints for balance queries.

---

# 🏗️ Architecture

```text
                +----------------+
                | Kafka Producer |
                +--------+-------+
                         |
                         v
                +----------------+
                | Kafka Consumer |
                | Spring Boot    |
                +--------+-------+
                         |
          +--------------+--------------+
          |                             |
          v                             v
+-------------------+        +-------------------+
| Transaction Logic |        | Incentive API     |
| Validation Engine |<------>| External REST API |
+-------------------+        +-------------------+
          |
          v
+-------------------+
| H2 SQL Database   |
| User Balances     |
+-------------------+
          |
          v
+-------------------+
| REST Controller   |
| Balance Endpoint  |
+-------------------+
```

---

# ✨ Features

## 🔥 Core Functionalities

* ✅ Real-time Kafka message consumption
* ✅ JSON transaction deserialization
* ✅ Transaction validation workflows
* ✅ Dynamic user balance updates
* ✅ Incentive processing via external REST API
* ✅ REST endpoint for balance retrieval
* ✅ Embedded Kafka integration testing
* ✅ Clean layered backend architecture

---

# 🛠️ Tech Stack

| Technology      | Purpose                    |
| --------------- | -------------------------- |
| Java 17         | Core Backend Development   |
| Spring Boot     | Microservice Framework     |
| Apache Kafka    | Event Streaming            |
| Spring Data JPA | ORM & Persistence          |
| H2 Database     | In-Memory SQL Database     |
| Maven           | Dependency Management      |
| RestTemplate    | External API Communication |
| JUnit           | Testing                    |

---

# 📂 Project Structure

```bash
src
 ┣ 📂 controller
 ┣ 📂 service
 ┣ 📂 repository
 ┣ 📂 entity
 ┣ 📂 dto
 ┣ 📂 exception
 ┣ 📂 kafka
 ┣ 📂 config
 ┗ 📂 test
```

---

# ⚙️ Workflow

## 📥 Transaction Processing Flow

1. Kafka receives transaction messages
2. Spring Boot consumer deserializes events
3. Transaction validation is performed
4. User balance is updated in SQL database
5. External Incentive API is called
6. Incentive response is processed
7. Updated balance becomes available through REST endpoint

---

# 📡 REST API

## 🔎 Get User Balance

```http
GET /balance/{userId}
```

### 📄 Sample Response

```json
{
  "userId": 101,
  "balance": 2500.75
}
```

---

# 🧪 Testing

The project includes:

* ✅ Embedded Kafka integration tests
* ✅ Transaction processing validation
* ✅ Database persistence verification
* ✅ External API interaction testing
* ✅ Maven-based automated test suites

Run tests using:

```bash
mvn test
```

---

# 🚀 Getting Started

## 📌 Prerequisites

* Java 17+
* Maven
* Kafka

## ▶️ Run the Application

```bash
# Clone repository
 git clone <repository-url>

# Navigate to project
 cd midas-transaction-system

# Build project
 mvn clean install

# Run application
 mvn spring-boot:run
```

---

# 📈 Learning Outcomes

This simulation strengthened practical experience in:

* Distributed Systems
* Event-Driven Architecture
* Backend API Development
* Microservices Communication
* Financial Transaction Processing
* Kafka-based Streaming Systems
* Enterprise Application Design

---

# 💡 Key Highlights

✨ Designed scalable backend architecture

✨ Integrated asynchronous messaging with Kafka

✨ Implemented transactional workflows with persistence

✨ Built RESTful APIs following clean architecture principles

✨ Improved debugging and testing skills using Maven & Embedded Kafka

---

# 👨‍💻 Author

### Ajay Kumar Karmur

Backend Developer | Java | Spring Boot | Kafka | Microservices

---

<div align="center">

### ⭐ If you found this project useful, consider giving it a star ⭐

</div>
