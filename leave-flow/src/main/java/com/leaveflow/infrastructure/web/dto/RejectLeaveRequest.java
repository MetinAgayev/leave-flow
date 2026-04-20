package com.leaveflow.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record RejectLeaveRequest(
        @NotBlank(message = "Manager ID is required")
        String managerId,

        @NotBlank(message = "Rejection reason is required")
        String reason
) {}
