
# Banking Transaction System - Architecture

## 1. Introduction

The Banking Transaction System is a Java Spring Boot application developed to manage basic banking operations such as creating customers and accounts, depositing money, withdrawing money, and transferring funds between accounts.

The application uses PostgreSQL to store customer, account, and transaction details. The code is divided into different layers so that each part has a clear responsibility.

## 2. System Architecture

```mermaid
flowchart TD
    A[Client / Postman] --> B[Controller Layer]
    B --> C[Service Layer]
    C --> D[Repository Layer]
    D --> E[(PostgreSQL Database)]

    B --> B1[Customer Controller]
    B --> B2[Account Controller]
    B --> B3[Transaction Controller]
    B --> B4[Failed Transaction Controller]
    B --> B5[Concurrency and Simulation Controllers]

    C --> C1[Customer Service]
    C --> C2[Account Service]
    C --> C3[Transaction Service]
    C --> C4[Failed Transaction Service]
    C --> C5[Concurrency Test Service]
    C --> C6[Transaction Simulation Service]

    E --> E1[Customer]
    E --> E2[Account]
    E --> E3[Bank Transaction]
    E --> E4[Failed Transaction]
    E --> E5[Transaction Audit]
```

## 3. Explanation of Each Layer

### Controller Layer

This layer handles requests coming from the client through REST APIs. It receives the input, calls the appropriate service method, and returns the response.

The application has separate controllers for customers, accounts, transactions, failed transactions, and concurrency testing.

### Service Layer

This layer contains the main logic of the application.

It handles operations such as:
- Creating customers and bank accounts.
- Depositing and withdrawing money.
- Transferring money between accounts.
- Checking account status and available balance.
- Preventing duplicate transactions.
- Handling failed transactions.
- Testing multiple transactions running at the same time.

### Repository Layer

The repository layer connects the application with the database using Spring Data JPA.

It is responsible for saving, updating, deleting, and retrieving records. It also supports database locking where required.

### Database Layer

PostgreSQL is used to store all application data. The database contains five main tables:

1. Customer
2. Account
3. Bank Transaction
4. Failed Transaction
5. Transaction Audit

## 4. How a Transaction Works

For example, when a customer withdraws money:

1. The client sends a withdrawal request through the API.
2. The transaction controller receives the request.
3. The service checks the transaction ID, account status, and withdrawal amount.
4. The account is locked before updating its balance.
5. The service checks whether the account has sufficient balance.
6. If the checks pass, the balance is updated and the transaction is saved.
7. The application returns the transaction result to the client.

If the withdrawal cannot be completed, the failure is recorded with its reason.

## 5. Important Features

- **Transaction Management:** Keeps database operations consistent.
- **Account Locking:** Prevents incorrect balance updates when multiple requests access the same account.
- **Duplicate Prevention:** Avoids processing the same transaction ID more than once.
- **Failure Handling:** Stores details of unsuccessful transactions.
- **Audit Records:** Keeps track of transaction operations and their results.
- **Concurrency Testing:** Checks how the application behaves when multiple transactions are submitted together.
