package com.leaveflow.infrastructure.web.mapper;

import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.infrastructure.web.dto.LeaveRequestResponse;
import org.springframework.stereotype.Component;

@Component
public class LeaveRequestMapper {

    public LeaveRequestResponse toResponse(LeaveRequest domain) {
        return new LeaveRequestResponse(
                domain.getId(),
                domain.getEmployeeId(),
                domain.getLeaveType(),
                domain.getStartDate(),
                domain.getEndDate(),
                domain.getDurationInDays(),
                domain.getReason(),
                domain.getStatus(),
                domain.getManagerId(),
                domain.getRejectionReason(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }
}
