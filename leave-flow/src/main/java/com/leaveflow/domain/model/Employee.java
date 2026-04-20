package com.leaveflow.domain.model;

public class Employee {

    private final String id;
    private final String fullName;
    private final String email;
    private final String managerId;
    private final String department;

    public Employee(String id, String fullName, String email,
                    String managerId, String department) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.managerId = managerId;
        this.department = department;
    }

    public boolean hasManager() {
        return managerId != null && !managerId.isBlank();
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getManagerId() { return managerId; }
    public String getDepartment() { return department; }
}
