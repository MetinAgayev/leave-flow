package com.leaveflow.domain.port.out;

import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.model.LeaveStatus;

import java.util.List;
import java.util.Optional;

public interface LeaveRequestRepositoryPort {
    LeaveRequest save(LeaveRequest leaveRequest);
    Optional<LeaveRequest> findById(String id);
    List<LeaveRequest> findByEmployeeId(String employeeId);
    List<LeaveRequest> findByStatus(LeaveStatus status);
    List<LeaveRequest> findByManagerId(String managerId);
}
