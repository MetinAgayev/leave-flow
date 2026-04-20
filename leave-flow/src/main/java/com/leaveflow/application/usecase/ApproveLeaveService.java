package com.leaveflow.application.usecase;

import com.leaveflow.domain.model.LeaveBalance;
import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.port.in.ApproveLeaveUseCase;
import com.leaveflow.domain.port.out.LeaveBalanceRepositoryPort;
import com.leaveflow.domain.port.out.LeaveRequestRepositoryPort;
import com.leaveflow.domain.port.out.NotificationPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ApproveLeaveService implements ApproveLeaveUseCase {

    private final LeaveRequestRepositoryPort leaveRequestRepository;
    private final LeaveBalanceRepositoryPort leaveBalanceRepository;
    private final NotificationPort notificationPort;

    public ApproveLeaveService(LeaveRequestRepositoryPort leaveRequestRepository,
                                LeaveBalanceRepositoryPort leaveBalanceRepository,
                                NotificationPort notificationPort) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.notificationPort = notificationPort;
    }

    @Override
    public LeaveRequest approve(ApproveLeaveCommand command) {
        LeaveRequest request = leaveRequestRepository.findById(command.requestId())
                .orElseThrow(() -> new IllegalArgumentException("Leave request not found: " + command.requestId()));

        // Approve in domain
        request.approve(command.managerId());

        // Deduct balance
        LeaveBalance balance = leaveBalanceRepository
                .findByEmployeeIdAndLeaveType(request.getEmployeeId(), request.getLeaveType())
                .orElseThrow(() -> new IllegalStateException("Balance not found."));

        balance.deduct(request.getDurationInDays());
        leaveBalanceRepository.save(balance);

        LeaveRequest saved = leaveRequestRepository.save(request);
        notificationPort.notifyLeaveApproved(saved);

        return saved;
    }
}
