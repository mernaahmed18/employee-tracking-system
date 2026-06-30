package src.model;

import java.time.LocalDate;

public class LeaveRequest {

    private int employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String status;     // PENDING / APPROVED / REJECTED

    public LeaveRequest(int id, int emp, LocalDate s, LocalDate e, String reason, String status) {
        this.id=id;
        this.employeeId=emp;
        this.startDate=s;
        this.endDate=e;
        this.reason=reason;
        this.status=status;
    }

    private int id;

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setId(int id) {
        this.id = id;
    }
}
