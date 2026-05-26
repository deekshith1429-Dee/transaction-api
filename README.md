# Transaction API

## Overview

This is a focused Spring Boot REST API that loads transaction records from a JSON file into an in-memory store at startup. It exposes endpoints to search transactions by status and transaction ID prefix, and to retrieve a transaction by ID. The goal is to demonstrate API design, validation, layering, and tests without adding production-level complexity.

## How to Run

```bash
mvn spring-boot:run
```

The API runs at:

```text
http://localhost:8080
```

## How to Run Tests

```bash
mvn test
```

## Endpoints

### Search Transactions

```http
GET /api/transactions/search?status=PENDING&idPrefix=S
```

Rules:

- `status` is required.
- `idPrefix` is required.
- `status` must exactly match a supported value such as `PENDING`, `COMPLETED`, or `FAILED`.
- `transactionId` must start with the provided `idPrefix`.

### Get Transaction by ID

```http
GET /api/transactions/{transactionId}
```

## Sample curl Commands

### Search Success

```bash
curl "http://localhost:8080/api/transactions/search?status=PENDING&idPrefix=S"
```

Sample response:

```json
[
  {
    "transactionId": "S1001",
    "referenceId": "REF-2026-001",
    "amount": 125.50,
    "status": "PENDING",
    "type": "DEBIT"
  },
  {
    "transactionId": "S1002",
    "referenceId": "REF-2026-002",
    "amount": 450.00,
    "status": "PENDING",
    "type": "CREDIT"
  }
]
```

### Search 400: Missing Required Parameter

```bash
curl -i "http://localhost:8080/api/transactions/search?status=PENDING"
```

Sample response:

```json
{
  "message": "idPrefix is required"
}
```

### Search 400: Invalid Status

```bash
curl -i "http://localhost:8080/api/transactions/search?status=WAITING&idPrefix=S"
```

Sample response:

```json
{
  "message": "status has an invalid value: WAITING"
}
```

### Get by ID Success

```bash
curl "http://localhost:8080/api/transactions/S1001"
```

Sample response:

```json
{
  "transactionId": "S1001",
  "referenceId": "REF-2026-001",
  "amount": 125.50,
  "status": "PENDING",
  "type": "DEBIT"
}
```

### Get by ID 404

```bash
curl -i "http://localhost:8080/api/transactions/UNKNOWN"
```

Sample response:

```text
HTTP/1.1 404
```

## Scalability

This implementation loads all transactions into memory, which is fine for a small assignment but not the right approach for 100,000+ transactions or production workloads. For larger data, transactions should be stored in a database with indexes on fields used for filtering, such as `status` and `transactionId`. The search endpoint should support pagination so the API does not return a very large response in one request. Depending on traffic patterns, caching could also be added for common searches, and streaming or batch processing could be used for large exports or long-running reads.

## Known Limitations

- Data is loaded from a static JSON file at startup.
- No database is used.
- Changes to the JSON file require restarting the application.
- Search only supports exact status matching and transaction ID prefix matching.
- The API does not include authentication, authorization, pagination, or production monitoring.
- Error responses are intentionally simple and focused for this assignment.

## Hours Spent

Approximately 2 hours.
