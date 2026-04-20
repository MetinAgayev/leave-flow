package com.leaveflow.infrastructure.web.controller;

import com.leaveflow.domain.model.LeaveRequest;
import com.leaveflow.domain.port.in.ApproveLeaveUseCase;
import com.leaveflow.domain.port.in.RejectLeaveUseCase;
import com.leaveflow.domain.port.in.SubmitLeaveUseCase;
import com.leaveflow.infrastructure.web.dto.ApproveLeaveRequest;
import com.leaveflow.infrastructure.web.dto.LeaveRequestResponse;
import com.leaveflow.infrastructure.web.dto.RejectLeaveRequest;
import com.leaveflow.infrastructure.web.dto.SubmitLeaveRequest;
import com.leaveflow.infrastructure.web.mapper.LeaveRequestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/leave-requests")
@Tag(name = "Leave Requests", description = "Submit, approve, and reject leave requests")
public class LeaveRequestController {

    private final SubmitLeaveUseCase submitLeaveUseCase;
    private final ApproveLeaveUseCase approveLeaveUseCase;
    private final RejectLeaveUseCase rejectLeaveUseCase;
    private final LeaveRequestMapper mapper;

    public LeaveRequestController(SubmitLeaveUseCase submitLeaveUseCase,
                                   ApproveLeaveUseCase approveLeaveUseCase,
                                   RejectLeaveUseCase rejectLeaveUseCase,
                                   LeaveRequestMapper mapper) {
        this.submitLeaveUseCase = submitLeaveUseCase;
        this.approveLeaveUseCase = approveLeaveUseCase;
        this.rejectLeaveUseCase = rejectLeaveUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Submit a new leave request")
    public ResponseEntity<LeaveRequestResponse> submit(@Valid @RequestBody SubmitLeaveRequest request) {
        LeaveRequest result = submitLeaveUseCase.submit(
                new SubmitLeaveUseCase.SubmitLeaveCommand(
                        request.employeeId(),
                        request.leaveType(),
                        request.startDate(),
                        request.endDate(),
                        request.reason()
                )
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(result));
    }

    @PutMapping("/{id}/approve")
    @Operation(summary = "Approve a leave request")
    public ResponseEntity<LeaveRequestResponse> approve(@PathVariable String id,
                                                         @Valid @RequestBody ApproveLeaveRequest request) {
        LeaveRequest result = approveLeaveUseCase.approve(
                new ApproveLeaveUseCase.ApproveLeaveCommand(id, request.managerId())
        );
        return ResponseEntity.ok(mapper.toResponse(result));
    }

    @PutMapping("/{id}/reject")
    @Operation(summary = "Reject a leave request")
    public ResponseEntity<LeaveRequestResponse> reject(@PathVariable String id,
                                                        @Valid @RequestBody RejectLeaveRequest request) {
        LeaveRequest result = rejectLeaveUseCase.reject(
                new RejectLeaveUseCase.RejectLeaveCommand(id, request.managerId(), request.reason())
        );
        return ResponseEntity.ok(mapper.toResponse(result));
    }
}
