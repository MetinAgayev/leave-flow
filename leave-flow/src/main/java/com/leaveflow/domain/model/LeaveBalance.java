package com.leaveflow.domain.model;

public class LeaveBalance {

    private final String employeeId;
    private final LeaveType leaveType;
    private int totalDays;
    private int usedDays;

    public LeaveBalance(String employeeId, LeaveType leaveType, int totalDays) {
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.totalDays = totalDays;
        this.usedDays = 0;
    }

    public int getRemainingDays() {
        return totalDays - usedDays;
    }

    public boolean hasSufficientBalance(int requestedDays) {
        return getRemainingDays() >= requestedDays;
    }

    public void deduct(int days) {
        if (!hasSufficientBalance(days)) {
            throw new IllegalStateException("Insufficient leave balance.");
        }
        this.usedDays += days;
    }

    public void restore(int days) {
        this.usedDays = Math.max(0, this.usedDays - days);
    }

    public String getEmployeeId() { return employeeId; }
    public LeaveType getLeaveType() { return leaveType; }
    public int getTotalDays() { return totalDays; }
    public int getUsedDays() { return usedDays; }
}
