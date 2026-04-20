CREATE TABLE employees (
    id          VARCHAR(36)  PRIMARY KEY,
    full_name   VARCHAR(255) NOT NULL,
    email       VARCHAR(255) NOT NULL UNIQUE,
    manager_id  VARCHAR(36),
    department  VARCHAR(100),
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);
