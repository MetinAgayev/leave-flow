CREATE TABLE leave_balances (
    id          VARCHAR(36) PRIMARY KEY,
    employee_id VARCHAR(36) NOT NULL REFERENCES employees(id),
    leave_type  VARCHAR(50) NOT NULL,
    total_days  INT         NOT NULL DEFAULT 0,
    used_days   INT         NOT NULL DEFAULT 0,
    CONSTRAINT uq_employee_leave_type UNIQUE (employee_id, leave_type)
);

-- Seed default annual leave for all employees
INSERT INTO leave_balances (id, employee_id, leave_type, total_days, used_days)
SELECT gen_random_uuid(), id, 'ANNUAL', 21, 0 FROM employees;
