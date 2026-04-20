package com.leaveflow.domain.port.in;

import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.model.LeaveType;

import java.time.LocalDate;

public interface SubmitLeaveUseCase {

    record SubmitLeaveCommand(
            String employeeId,
            LeaveType leaveType,
            LocalDate startDate,
            LocalDate endDate,
            String reason
    ) {}

    LeaveRequest submit(SubmitLeaveCommand command);
}
