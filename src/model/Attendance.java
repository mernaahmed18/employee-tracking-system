package src.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Attendance {

    private int id;
    private int employeeId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;

    public Attendance(int id, int empId,
                      LocalDateTime in, LocalDateTime out) {
        this.id = id;
        this.employeeId = empId;
        this.checkIn  = in;
        this.checkOut = out;
    }

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }

    public double workedHours() {
        return Duration.between(checkIn, checkOut)
                .toMinutes() / 60.0;
    }
}

