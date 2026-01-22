# Bank Transaction System (Spring Boot)

## Overview
A production-quality bank transaction system built using Spring Boot and JPA.
The application supports account creation, deposits, withdrawals, and transfers
with full transactional safety and concurrency control.

## Features
- Create bank accounts
- Deposit and withdraw money
- Transfer funds between accounts
- Atomic transactions using @Transactional
- Pessimistic locking to prevent double-spend
- H2 in-memory database
- JUnit 5 test coverage

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit 5

## Project Structure
src/main/java
├── controller
├── service
├── repository
├── entity
└── exception

src/test/java
└── service
