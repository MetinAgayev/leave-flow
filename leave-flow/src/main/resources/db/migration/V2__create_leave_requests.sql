CREATE TABLE leave_requests (
    id               VARCHAR(36)  PRIMARY KEY,
    employee_id      VARCHAR(36)  NOT NULL REFERENCES employees(id),
    leave_type       VARCHAR(50)  NOT NULL,
    start_date       DATE         NOT NULL,
    end_date         DATE         NOT NULL,
    duration_days    INT          NOT NULL,
    reason           TEXT,
    status           VARCHAR(20)  NOT NULL DEFAULT 'PENDING',
    manager_id       VARCHAR(36),
    rejection_reason TEXT,
    created_at       TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_leave_requests_employee_id ON leave_requests(employee_id);
CREATE INDEX idx_leave_requests_status      ON leave_requests(status);
CREATE INDEX idx_leave_requests_manager_id  ON leave_requests(manager_id);
