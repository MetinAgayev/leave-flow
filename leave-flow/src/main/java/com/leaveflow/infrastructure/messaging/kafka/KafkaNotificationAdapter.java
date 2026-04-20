package com.leaveflow.infrastructure.messaging.kafka;

import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.port.out.NotificationPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaNotificationAdapter implements NotificationPort {

    private static final Logger log = LoggerFactory.getLogger(KafkaNotificationAdapter.class);

    private final KafkaTemplate<String, LeaveEventMessage> kafkaTemplate;

    @Value("${kafka.topics.leave-submitted}")
    private String leaveSubmittedTopic;

    @Value("${kafka.topics.leave-approved}")
    private String leaveApprovedTopic;

    @Value("${kafka.topics.leave-rejected}")
    private String leaveRejectedTopic;

    public KafkaNotificationAdapter(KafkaTemplate<String, LeaveEventMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void notifyLeaveSubmitted(LeaveRequest leaveRequest) {
        LeaveEventMessage event = LeaveEventMessage.from(leaveRequest, "SUBMITTED");
        log.info("Publishing leave.submitted event for requestId={}", leaveRequest.getId());
        kafkaTemplate.send(leaveSubmittedTopic, leaveRequest.getId(), event);
    }

    @Override
    public void notifyLeaveApproved(LeaveRequest leaveRequest) {
        LeaveEventMessage event = LeaveEventMessage.from(leaveRequest, "APPROVED");
        log.info("Publishing leave.approved event for requestId={}", leaveRequest.getId());
        kafkaTemplate.send(leaveApprovedTopic, leaveRequest.getId(), event);
    }

    @Override
    public void notifyLeaveRejected(LeaveRequest leaveRequest) {
        LeaveEventMessage event = LeaveEventMessage.from(leaveRequest, "REJECTED");
        log.info("Publishing leave.rejected event for requestId={}", leaveRequest.getId());
        kafkaTemplate.send(leaveRejectedTopic, leaveRequest.getId(), event);
    }
}
