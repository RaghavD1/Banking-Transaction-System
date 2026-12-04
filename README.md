
# Banking Transaction System

A banking application developed using Java, Spring Boot, Spring Data JPA, and PostgreSQL. It supports customer and account management, deposits, withdrawals, fund transfers, transaction history, and concurrent transaction handling.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5 and Mockito
- Git and GitHub

## Features

- Customer registration and account creation
- Deposit and withdrawal operations
- Money transfer between accounts
- Transaction history
- Duplicate transaction prevention
- Account balance validation
- Failed transaction recording
- Transaction audit records
- Concurrent transaction testing
- Performance simulation with multiple workers
- SQL reports and query performance analysis

## Project Structure

```text
Banking-System/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── database/
│   └── reports.sql
├── docs/
│   ├── Architecture-Diagram.md
│   └── ER-Diagram.md
├── pom.xml
└── README.md
```

## Requirements

Make sure the following are installed:

- Java 21 or later
- PostgreSQL
- Git

## Database Setup

1. Install PostgreSQL.
2. Open pgAdmin.
3. Create a database named `banking_system`.
4. Open `src/main/resources/application.properties`.
5. Configure your database username and password.

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_system
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8082
```

Replace `YOUR_PASSWORD` with your PostgreSQL password.

## Run the Application

Clone the repository:

```bash
git clone https://github.com/RaghavD1/Banking-Transaction-System.git
```

Move into the project directory:

```bash
cd Banking-Transaction-System
```

Run the application on Windows:

```bash
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8082`

## API Endpoints

### Customers

| Method | Endpoint |
|---|---|
| POST | `/api/customers` |
| GET | `/api/customers` |
| GET | `/api/customers/{id}` |

### Accounts

| Method | Endpoint |
|---|---|
| POST | `/api/accounts` |
| GET | `/api/accounts` |
| GET | `/api/accounts/{id}` |
| GET | `/api/accounts/{accountNumber}/balance` |

### Transactions

| Method | Endpoint |
|---|---|
| POST | `/api/transactions/deposit` |
| POST | `/api/transactions/withdraw` |
| POST | `/api/transactions/transfer` |
| GET | `/api/transactions/history/{accountNumber}` |

### Additional APIs

| Method | Endpoint |
|---|---|
| GET | `/api/failed-transactions` |
| POST | `/api/concurrency/withdrawals` |
| POST | `/api/concurrency/duplicate-deposits` |
| POST | `/api/simulation/run` |

## Running Tests

Execute the following command:

```bash
.\mvnw.cmd clean test
```

The project includes unit and controller tests for the banking operations.

## SQL Reports

The `database/reports.sql` file contains queries for:

1. Top 10 accounts by transaction volume.
2. Failed transactions grouped by failure reason.
3. Daily transaction amount by transaction type.
4. Accounts with more than a specified number of transactions.
5. Complete transaction history for a customer.

The queries were also examined using PostgreSQL EXPLAIN ANALYZE.

## Documentation

The `docs` directory contains:

- System architecture diagram
- Database ER diagram and SQL performance report

## Author

Developed as a Banking Transaction System assignment using Java, Spring Boot, and PostgreSQL.
```
