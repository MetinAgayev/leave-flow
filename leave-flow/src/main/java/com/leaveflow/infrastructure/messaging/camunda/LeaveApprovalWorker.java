package com.leaveflow.infrastructure.messaging.camunda;

import com.leaveflow.domain.port.in.ApproveLeaveUseCase;
import com.leaveflow.domain.port.in.RejectLeaveUseCase;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.spring.client.annotation.Variable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LeaveApprovalWorker {

    private static final Logger log = LoggerFactory.getLogger(LeaveApprovalWorker.class);

    private final ApproveLeaveUseCase approveLeaveUseCase;
    private final RejectLeaveUseCase rejectLeaveUseCase;

    public LeaveApprovalWorker(ApproveLeaveUseCase approveLeaveUseCase,
                                RejectLeaveUseCase rejectLeaveUseCase) {
        this.approveLeaveUseCase = approveLeaveUseCase;
        this.rejectLeaveUseCase = rejectLeaveUseCase;
    }

    @JobWorker(type = "approve-leave")
    public void handleApprove(@Variable String requestId,
                               @Variable String managerId) {
        log.info("Camunda worker: approving leave requestId={}", requestId);
        approveLeaveUseCase.approve(new ApproveLeaveUseCase.ApproveLeaveCommand(requestId, managerId));
    }

    @JobWorker(type = "reject-leave")
    public void handleReject(@Variable String requestId,
                              @Variable String managerId,
                              @Variable String rejectionReason) {
        log.info("Camunda worker: rejecting leave requestId={}", requestId);
        rejectLeaveUseCase.reject(new RejectLeaveUseCase.RejectLeaveCommand(requestId, managerId, rejectionReason));
    }

    @JobWorker(type = "notify-employee")
    public void handleNotifyEmployee(@Variable String requestId,
                                      @Variable String status) {
        log.info("Camunda worker: notifying employee for requestId={} status={}", requestId, status);
        // Notification logic handled via Kafka in NotificationPort
    }
}
