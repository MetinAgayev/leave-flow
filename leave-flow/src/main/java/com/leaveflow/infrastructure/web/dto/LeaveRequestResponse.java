package com.leaveflow.infrastructure.web.dto;

import com.leaveflow.domain.model.LeaveStatus;
import com.leaveflow.domain.model.LeaveType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LeaveRequestResponse(
        String id,
        String employeeId,
        LeaveType leaveType,
        LocalDate startDate,
        LocalDate endDate,
        int durationDays,
        String reason,
        LeaveStatus status,
        String managerId,
        String rejectionReason,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
