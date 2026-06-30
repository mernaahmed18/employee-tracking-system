package src.model;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class HR extends Person {


    public HR(int id, String username, String password, String name) {
        super(id, username, password, name, Role.ADMIN);
    }

//    public List<src.Employee> getEmployeeList() {
//        return employeeList;
//    }

//    public void addEmployee(src.Employee employee) {
////        for (src.Employee emp : employeeList) {
////            if (emp.getId() == employee.getId()) {
////                System.out.println("Employee with this ID already exists.");
////                return;
////            }
////        }
////        employeeList.add(employee);
//    }
//
//    public void addEmployeeInteractive(Scanner scanner) {
//        System.out.print("Enter ID: ");
//        int id = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter Name: ");
//        String name = scanner.nextLine();
//        System.out.print("Enter Email: ");
//        String email = scanner.nextLine();
//        System.out.print("Enter Department: ");
//        String department = scanner.nextLine();
//        System.out.print("Enter Job Role: ");
//        String role = scanner.nextLine();
//
//        // Ensure valid hourly rate input
//        System.out.print("Enter Hourly Rate: ");
//        while (!scanner.hasNextDouble()) {
//            System.out.println("Invalid input. Please enter a valid hourly rate.");
//            scanner.next(); // Consume the invalid input
//        }
//        double rate = scanner.nextDouble();
//        scanner.nextLine();
//
//        System.out.print("Enter Work Schedule (e.g., Mon-Fri 9AM-5PM): ");
//        String schedule = scanner.nextLine();
//
//        System.out.print("Enter Deduction Rate: ");
//        while (!scanner.hasNextDouble()) {
//            System.out.println("Invalid input. Please enter a valid deduction rate.");
//            scanner.next(); // Consume the invalid input
//        }
//        double deductionRate = scanner.nextDouble();
//        scanner.nextLine();
//
//        src.Employee newEmp = new src.Employee(id, name, email, department, role, schedule, rate, "empPassword", deductionRate);
//        addEmployee(newEmp);
//        System.out.println("Employee added.");
//    }
//
//    public void removeEmployeeInteractive(Scanner scanner) {
//        System.out.print("Enter Employee ID to remove: ");
//        int empId = scanner.nextInt();
//        employeeList.removeIf(emp -> emp.getId() == empId);
//        System.out.println("Employee removed.");
//    }
//
//    public void listEmployees() {
//        if (employeeList.isEmpty()) {
//            System.out.println("No employees registered.");
//            return;
//        }
//        for (src.Employee emp : employeeList) {
//            System.out.println(emp.getId() + ": " + emp.getName() + " - " + emp.getDepartment() + " - " + emp.getJobRole());
//        }
//    }
//
//    public void listEmployeesByDepartment(String dept) {
//        for (src.Employee emp : employeeList) {
//            if (emp.getDepartment().equalsIgnoreCase(dept)) {
//                System.out.println(emp.getId() + ": " + emp.getName() + " - " + emp.getJobRole());
//            }
//        }
//    }
//
//    public src.Employee getEmployeeById(int id) {
//        for (src.Employee emp : employeeList) {
//            if (emp.getId() == id) return emp;
//        }
//        return null;
//    }
//
//    public void addLeaveRequest(LeaveRequest leaveRequest) {
//        leaveRequests.add(leaveRequest);
//    }
//
//    public void viewLeaveRequests() {
//        if (leaveRequests.isEmpty()) {
//            System.out.println("لا توجد طلبات إجازة حالياً.");
//        } else {
//            for (LeaveRequest req : leaveRequests) {
//                System.out.println(req.getEmployee().getName() + ": " + req.getReason() + " - Status: " + req.getStatus());
//            }
//        }
//    }
//
//    public LeaveRequest getLeaveRequestByEmployeeId(int id) {
//        for (LeaveRequest req : leaveRequests) {
//            if (req.getEmployee().getId() == id) return req;
//        }
//        return null;
//    }
//
//    public void approveLeave(LeaveRequest req) {
//        req.setStatus("Approved");
//        System.out.println("Leave request approved.");
//    }
//
//    public void rejectLeave(LeaveRequest req) {
//        req.setStatus("Rejected");
//        System.out.println("Leave request rejected.");
//    }
//
//    public void calculatePayroll(src.Employee emp, double hoursWorked) {
//        Payroll payroll = emp.getPayroll();
//        payroll.calculateSalary(hoursWorked, emp.getHourlyRate(), emp.getDeductionRate());
//        System.out.println("Payroll for " + emp.getName() + ":");
//        payroll.displayPayroll();
//    }
//
//    public void viewAttendanceReport(List<src.Employee> employees, LocalDate date) {
//        System.out.println("\nAttendance Report for " + date + ":");
//        for (src.Employee emp : employees) {
//            System.out.println(emp.getName() + ": ");
//            if (!emp.getAttendance().getAttendanceRecords().isEmpty()) {
//                for (String record : emp.getAttendance().getAttendanceRecords()) {
//                    String[] parts = record.split(" at ");
//                    if (parts.length == 2) {
//                        System.out.println(parts[0] + " at " + parts[1]);
//                    }
//                }
//            } else {
//                System.out.println("Absent");
//            }
//        }
//    }
//
//    public void viewEmployeeDetailsById(int empId) {
//        src.Employee emp = getEmployeeById(empId);
//        if (emp != null) {
//            System.out.println("Employee Details for ID: " + emp.getId());
//            System.out.println("Name: " + emp.getName());
//            System.out.println("Email: " + emp.getEmail());
//            System.out.println("Department: " + emp.getDepartment());
//            System.out.println("Job Role: " + emp.getJobRole());
//            System.out.println("Work Schedule: " + emp.getWorkSchedule());
//            System.out.println("Hourly Rate: " + emp.getHourlyRate());
//            System.out.println("Deduction Rate: " + emp.getDeductionRate());
//            System.out.println("Attendance Records:");
//            displayAttendance(emp);
//            System.out.println("Payroll Information:");
//            emp.viewPayroll();
//        } else {
//            System.out.println("Employee not found.");
//        }
//    }
//
//    // Helper method to display attendance
//    private void displayAttendance(Employee emp) {
//        if (!emp.getAttendance().getAttendanceRecords().isEmpty()) {
//            for (String record : emp.getAttendance().getAttendanceRecords()) {
//                System.out.println(record);
//            }
//        } else {
//            System.out.println("No attendance records available.");
//        }
//    }
}

