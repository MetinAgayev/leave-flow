package com.leaveflow.domain.port.in;

import com.leaveflow.domain.model.LeaveRequest;
import org.springframework.stereotype.Service;

@Service
public interface RejectLeaveUseCase {

    record RejectLeaveCommand(String requestId, String managerId, String reason) {}

    LeaveRequest reject(RejectLeaveCommand command);
}
