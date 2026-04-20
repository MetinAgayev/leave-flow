package com.leaveflow.domain.port.out;

import com.leaveflow.domain.model.LeaveRequest;

public interface NotificationPort {
    void notifyLeaveSubmitted(LeaveRequest leaveRequest);
    void notifyLeaveApproved(LeaveRequest leaveRequest);
    void notifyLeaveRejected(LeaveRequest leaveRequest);
}
