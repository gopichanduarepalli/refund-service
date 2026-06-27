# Refund Service API

## Overview

Refund Service is a Spring Boot + Kotlin REST API that manages payment refunds with support for:

* Full and partial refunds
* Idempotent refund requests
* Multi-currency refunds
* Currency conversion
* Refund reporting
* Filtering and querying refunds
* PostgreSQL persistence
* Docker deployment
* Cloud deployment on Render

---

## Tech Stack

* Kotlin
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* Docker
* Maven
* Render

---

## Architecture

```
Controller
      │
      ▼
 Service Layer
      │
      ▼
 Repository Layer
      │
      ▼
 PostgreSQL
```

The application follows a layered architecture:

* Controller → REST APIs
* Service → Business logic
* Repository → Database access
* DTO → Request/Response models
* Entity → Persistence models
* Exception → Centralized exception handling

---

## Features

### Refund Processing

* Create refund
* Partial refund support
* Remaining refundable amount validation
* Duplicate request prevention using idempotency key
* Refund status tracking

---

### Multi Currency Support

Supported currencies include:

* SGD
* USD
* EUR
* INR
* AUD
* PHP
* VND

Features:

* Currency conversion
* Original amount tracking
* Original currency tracking
* Exchange rate recording

---

### Reporting

Refund report includes:

* Total refunds
* Pending refunds
* Completed refunds
* Failed refunds
* Cancelled refunds
* Success rate
* Total refunded amount

---

### Filtering

Supports filtering by:

* Status
* Currency
* Refund Reason

Filters can also be combined.

Example:

```
GET /refunds?status=PENDING&currency=SGD
```

---

## REST APIs

### Transactions

Get all transactions

```
GET /transactions
```

---

### Create Refund

```
POST /refunds
```

Request

```json
{
  "transactionId": "TXN1000",
  "refundAmount": 100,
  "currency": "SGD",
  "reason": "FLIGHT_CANCELLED",
  "idempotencyKey": "refund-001"
}
```

---

### Get Refund

```
GET /refunds/{refundId}
```

---

### Get Refunds by Transaction

```
GET /refunds/transaction/{transactionId}
```

---

### Filter Refunds

```
GET /refunds?status=PENDING
```

```
GET /refunds?currency=SGD
```

```
GET /refunds?reason=FLIGHT_CANCELLED
```

```
GET /refunds?status=PENDING&currency=SGD
```

---

### Refund Report

```
GET /refunds/report
```

---

## Validation

The application validates:

* Transaction exists
* Refund amount > 0
* Refund amount does not exceed remaining refundable amount
* Duplicate idempotency key
* Supported currencies

---

## Exception Handling

Centralized exception handling using `@RestControllerAdvice`.

Returns proper HTTP status codes.

Examples:

* 400 Bad Request
* 404 Not Found
* 409 Conflict

---

## Running Locally

Clone the repository

```
git clone <repository-url>
```

Run

```
mvn clean install
```

```
mvn spring-boot:run
```

---

## Environment Variables

```
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
PORT
```

---

## Deployment

Application is containerized using Docker and deployed on Render.

---

## Live API

Replace with your deployed Render URL:

```
https://refund-service-14z6.onrender.com
```

---

## Repository

Replace with your GitHub repository URL.

---

## Author

Gopi Chandu Arepalli
