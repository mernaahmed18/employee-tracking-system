package src.model;

import java.time.LocalDateTime;

public class Employee extends Person {
    private int dept_id;
    private double hourlyRate;
    private int deduction;

    public Employee(int id, String username, String password, String name, int dept_id, double hourlyRate, int deduction ) {
        super(id, username, password, name, Role.EMPLOYEE);
        this.dept_id = dept_id;
        this.hourlyRate = hourlyRate;
        this.deduction  = deduction;
    }

    public int getDept_id() {
        return dept_id;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getDeduction() {
        return deduction;
    }

}