erDiagram
    CUSTOMER ||--o{ ACCOUNT : owns
    ACCOUNT ||--o{ BANK_TRANSACTION : has

    CUSTOMER {
        bigint id PK
        varchar name
        varchar email
        varchar phone
        timestamp created_at
    }

    ACCOUNT {
        bigint id PK
        varchar account_number
        numeric balance
        varchar status
        bigint customer_id FK
        timestamp created_at
    }

    BANK_TRANSACTION {
        bigint id PK
        numeric amount
        varchar type
        varchar status
        varchar transaction_id
        varchar failure_reason
        bigint account_id FK
        timestamp created_at
    }

    FAILED_TRANSACTION {
        bigint id PK
        varchar account_number
        numeric amount
        varchar operation
        varchar transaction_id
        text failure_reason
        timestamp created_at
    }

    TRANSACTION_AUDIT {
        bigint id PK
        varchar operation
        varchar result
        varchar transaction_id
        varchar details
        timestamp created_at
    }