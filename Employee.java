package EmployeeAttendanceSystem.src;

import java.util.ArrayList;

public class Employee {
      int employeeID;
      String employeeName;
      String department;
      double monthlySalary;
      ArrayList<Attendance> attendanceList = new ArrayList<>();

      public Employee(int employeeID, String employeeName,
                  String department, double monthlySalary) {
            this.employeeID = employeeID;
            this.employeeName = employeeName;
            this.department = department;
            this.monthlySalary = monthlySalary;
      }

      public int getEmployeeID() {
            return employeeID;
      }

      public String getEmployeeName() {
            return employeeName;
      }

      public String getDepartment() {
            return department;
      }

      public double getMonthlySalary() {
            return monthlySalary;
      }

      public ArrayList<Attendance> getAttendanceList() {
            return attendanceList;
      }

      public void addAttendance(Attendance att) {
            attendanceList.add(att);
      }
}