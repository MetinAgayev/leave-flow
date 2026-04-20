package com.leaveflow.domain.port.in;

import com.leaveflow.domain.model.LeaveRequest;
import org.springframework.stereotype.Service;

@Service
public interface ApproveLeaveUseCase {

    record ApproveLeaveCommand(String requestId, String managerId) {}

    LeaveRequest approve(ApproveLeaveCommand command);
}
