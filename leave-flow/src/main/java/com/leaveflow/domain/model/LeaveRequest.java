package com.leaveflow.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class LeaveRequest {

    private final String id;
    private final String employeeId;
    private final LeaveType leaveType;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String reason;
    private LeaveStatus status;
    private String managerId;
    private String rejectionReason;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public LeaveRequest(String employeeId, LeaveType leaveType,
                        LocalDate startDate, LocalDate endDate, String reason) {
        this.id = UUID.randomUUID().toString();
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = LeaveStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Business logic lives here — not in the service layer
    public int getDurationInDays() {
        return (int) (endDate.toEpochDay() - startDate.toEpochDay()) + 1;
    }

    public boolean isOverlapping(LocalDate otherStart, LocalDate otherEnd) {
        return !startDate.isAfter(otherEnd) && !endDate.isBefore(otherStart);
    }

    public void approve(String managerId) {
        if (this.status != LeaveStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be approved.");
        }
        this.status = LeaveStatus.APPROVED;
        this.managerId = managerId;
        this.updatedAt = LocalDateTime.now();
    }

    public void reject(String managerId, String rejectionReason) {
        if (this.status != LeaveStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be rejected.");
        }
        this.status = LeaveStatus.REJECTED;
        this.managerId = managerId;
        this.rejectionReason = rejectionReason;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public String getEmployeeId() { return employeeId; }
    public LeaveType getLeaveType() { return leaveType; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getReason() { return reason; }
    public LeaveStatus getStatus() { return status; }
    public String getManagerId() { return managerId; }
    public String getRejectionReason() { return rejectionReason; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
