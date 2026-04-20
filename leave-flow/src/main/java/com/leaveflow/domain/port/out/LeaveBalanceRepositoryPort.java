package com.leaveflow.domain.port.out;

import com.leaveflow.domain.model.LeaveBalance;
import com.leaveflow.domain.model.LeaveType;

import java.util.List;
import java.util.Optional;

public interface LeaveBalanceRepositoryPort {
    Optional<LeaveBalance> findByEmployeeIdAndLeaveType(String employeeId, LeaveType leaveType);
    List<LeaveBalance> findByEmployeeId(String employeeId);
    LeaveBalance save(LeaveBalance leaveBalance);
}
