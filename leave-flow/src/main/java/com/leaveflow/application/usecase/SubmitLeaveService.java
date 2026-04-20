package com.leaveflow.application.usecase;

import com.leaveflow.domain.model.LeaveBalance;
import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.port.in.SubmitLeaveUseCase;
import com.leaveflow.domain.port.out.LeaveBalanceRepositoryPort;
import com.leaveflow.domain.port.out.LeaveRequestRepositoryPort;
import com.leaveflow.domain.port.out.NotificationPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SubmitLeaveService implements SubmitLeaveUseCase {

    private final LeaveRequestRepositoryPort leaveRequestRepository;
    private final LeaveBalanceRepositoryPort leaveBalanceRepository;
    private final NotificationPort notificationPort;

    public SubmitLeaveService(LeaveRequestRepositoryPort leaveRequestRepository,
                               LeaveBalanceRepositoryPort leaveBalanceRepository,
                               NotificationPort notificationPort) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.notificationPort = notificationPort;
    }

    @Override
    public LeaveRequest submit(SubmitLeaveCommand command) {
        // 1. Build domain object
        LeaveRequest request = new LeaveRequest(
                command.employeeId(),
                command.leaveType(),
                command.startDate(),
                command.endDate(),
                command.reason()
        );

        // 2. Check balance
        LeaveBalance balance = leaveBalanceRepository
                .findByEmployeeIdAndLeaveType(command.employeeId(), command.leaveType())
                .orElseThrow(() -> new IllegalStateException("No leave balance found for this type."));

        if (!balance.hasSufficientBalance(request.getDurationInDays())) {
            throw new IllegalStateException("Insufficient leave balance. Remaining: "
                    + balance.getRemainingDays() + " days.");
        }

        // 3. Persist
        LeaveRequest saved = leaveRequestRepository.save(request);

        // 4. Notify (triggers Kafka event → Camunda workflow starts)
        notificationPort.notifyLeaveSubmitted(saved);

        return saved;
    }
}
