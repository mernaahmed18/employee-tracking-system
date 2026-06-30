# Employee Tracking System (EMS)

A comprehensive Java Swing-based application designed to manage employee records, track attendance, process leave requests, and calculate payroll efficiently. 

## Features
- **Role-Based Access Control**: Separate dashboards for Administrators (HR) and standard Employees.
- **Employee Management**: Admins can add, edit, and remove employee details and assign them to departments.
- **Attendance Tracking**: Shift-based check-in and check-out tracking for accurate working hour calculations.
- **Leave Requests**: Employees can request leave; Administrators can approve or reject pending requests.
- **Payroll Processing**: Automatic calculation of gross and net salary based on hourly rates, standard deductions, and total hours worked in the current month.

## Prerequisites
To run this application, you will need:
- **Java Development Kit (JDK)**: Version 17 or higher recommended.
- **MySQL Server**: Used as the relational database.
- **MySQL Connector/J**: The JDBC driver (`mysql-connector-j-9.3.0.jar`) is already included in the `lib/` directory.

## Database Setup
Before running the application, you must initialize the database schema.
1. Make sure your MySQL Server is running (the application expects port `33061` by default, but this can be adjusted in the code).
2. Open your MySQL client (e.g., MySQL Workbench or Command Line).
3. Import and execute the provided `setup.sql` file. This script will:
   - Create a database named `employee_system`.
   - Create all necessary tables (`department`, `employees`, `attendance`, `leave_requests`).
   - Insert a default Administrator account.

If your MySQL credentials differ from `root` / `password`, please update the constants inside `src/dao/DBHelper.java` accordingly before compiling.

## Compilation and Execution
Open a terminal in the root directory of this project (where this `README.md` is located) and run the following commands:

**1. Compile the Source Code:**
```bash
javac -d out -cp "lib/*" src/Main.java src/dao/*.java src/model/*.java src/ui/*.java
```

**2. Run the Application:**
```bash
java -cp "out;lib/*" src.Main
```

*(Note: On Linux or macOS, replace the semicolon `;` with a colon `:` in the classpath `-cp` argument).*

## Default Administrator Credentials
Once the application launches, you can log in using the default admin account created by the `setup.sql` script:
- **Username**: `admin`
- **Password**: `admin`

## Project Structure
- `src/model/`: Contains all data models and entity classes (Employee, HR, Person, Attendance, etc.).
- `src/dao/`: Contains Data Access Objects responsible for executing SQL queries and bridging Java logic with the MySQL database.
- `src/ui/`: Contains all Java Swing GUI components (Frames, Panels, TableModels, Dialogs).
- `lib/`: Third-party dependencies (MySQL JDBC connector).
- `setup.sql`: Database initialization script.
- `src/Main.java`: The main entry point to launch the application.
