package com.leaveflow;

import io.camunda.zeebe.spring.client.annotation.Deployment;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Deployment(resources = "classpath:processes/leave-approval.bpmn")
public class LeaveFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeaveFlowApplication.class, args);
    }
}
