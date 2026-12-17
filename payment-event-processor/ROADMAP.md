
# Payment Event Processing System

## 1. Business Objective

Build an event-driven Java backend application that receives
payment notifications, prevents duplicate processing, handles
failures and processes events asynchronously.

## 2. Target Architecture

Payment Gateway Simulator
          |
          v
Spring Boot REST API
          |
          v
RabbitMQ Message Queue
          |
          v
Payment Event Processor
    |
    +-- PostgreSQL (persistent records and idempotency)
    +-- Redis (caching)
    +-- Dead Letter Queue (failed messages)

Infrastructure:
- Docker
- CI/CD
- Logging and monitoring
- Targeted testing

## 3. Business Requirements

- Receive payment notifications.
- Validate incoming payment events.
- Detect duplicate events using eventId.
- Prevent repeated processing.
- Handle SUCCESS, FAILED and PENDING statuses.
- Support concurrent event processing.
- Persist processing results.
- Cache frequently accessed payment status.
- Process events asynchronously using RabbitMQ.
- Handle failures, retries and dead-letter messages.

## 4. Original Learning Syllabus

### Core Java

- [ ] Classes, objects, records and enums
- [ ] Collections, HashMap and HashSet
- [ ] Streams and Optional
- [ ] Exception handling
- [ ] Interfaces, SOLID and design patterns
- [ ] Multithreading and concurrency

### Spring Boot and Database

- [ ] REST APIs and dependency injection
- [ ] Validation and exception handling
- [ ] PostgreSQL and Spring Data JPA
- [ ] Transactions and locking
- [ ] Persistent idempotency

### Advanced Backend

- [ ] Redis caching
- [ ] RabbitMQ and asynchronous processing
- [ ] Retry mechanisms and dead-letter queues
- [ ] Logging and monitoring
- [ ] Docker and CI/CD
- [ ] System design and targeted testing

## 5. Implementation Roadmap

- [ ] Day 1: Payment event model
- [ ] Day 2: Duplicate detection and processor
- [ ] Day 3: Validation and exception handling
- [ ] Day 4: Interfaces, SOLID and modern Java
- [ ] Day 5: Multithreading and concurrency
- [ ] Day 6: Streams, Optional and reporting
- [ ] Day 7: Spring Boot REST APIs
- [ ] Day 8: PostgreSQL, JPA and transactions
- [ ] Day 9: Persistent idempotency and Redis
- [ ] Day 10: RabbitMQ integration
- [ ] Day 11: Retries, DLQ, logging and monitoring
- [ ] Day 12: Docker, CI/CD and testing

