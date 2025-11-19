CREATE TABLE customers
(
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE accounts
(
    id          BIGSERIAL PRIMARY KEY,
    customer_id BIGINT    NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_customers FOREIGN KEY (customer_id) REFERENCES customers (id)
);

CREATE TABLE transactions
(
    id          BIGSERIAL PRIMARY KEY,
    account_id  BIGINT         NOT NULL,
    amount      NUMERIC(18, 2) NOT NULL,
    type        VARCHAR(20)    NOT NULL,
    description VARCHAR(255),
    created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_account FOREIGN KEY (account_id) REFERENCES accounts (id)
);
