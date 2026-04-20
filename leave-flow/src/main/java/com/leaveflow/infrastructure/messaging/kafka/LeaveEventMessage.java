package com.leaveflow.infrastructure.messaging.kafka;

import com.leaveflow.domain.model.LeaveRequest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LeaveEventMessage(
        String requestId,
        String employeeId,
        String leaveType,
        LocalDate startDate,
        LocalDate endDate,
        int durationDays,
        String status,
        String eventType,
        LocalDateTime occurredAt
) {
    public static LeaveEventMessage from(LeaveRequest request, String eventType) {
        return new LeaveEventMessage(
                request.getId(),
                request.getEmployeeId(),
                request.getLeaveType().name(),
                request.getStartDate(),
                request.getEndDate(),
                request.getDurationInDays(),
                request.getStatus().name(),
                eventType,
                LocalDateTime.now()
        );
    }
}
