package com.example.demodevika.exception;

public class EmployeeNotFoundException extends RuntimeException {

    private Long employeeId;

    public EmployeeNotFoundException(Long employeeId) {
        super("Employee not found with id: " + employeeId);
        this.employeeId = employeeId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }
}
