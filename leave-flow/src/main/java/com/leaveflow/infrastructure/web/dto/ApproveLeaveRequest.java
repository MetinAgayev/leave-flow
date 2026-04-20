package com.leaveflow.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record ApproveLeaveRequest(
        @NotBlank(message = "Manager ID is required")
        String managerId
) {}
