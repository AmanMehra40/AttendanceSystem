package EmployeeAttendanceSystem.src;
import java.util.*;
public class AttendanceSystem {
      Scanner sc = new Scanner(System.in);
      ArrayList<Employee> employeeList = new ArrayList<>();

      void addEmployee() {
            System.out.print("Enter Employee ID : ");
            int id = sc.nextInt();
            sc.nextLine();
            if (findEmployee(id) != null) {
                  System.out.println("Employee ID already exists!");
                  return;
            }
            System.out.print("Enter Employee Name : ");
            String name = sc.nextLine();
            System.out.print("Enter Department : ");
            String dept = sc.nextLine();
            System.out.print("Enter Monthly Salary : ");
            double salary = sc.nextDouble();
            Employee emp = new Employee(id, name, dept, salary);
            employeeList.add(emp);
            System.out.println("Employee added successfully");
            System.out.println("-----------------------------------------");
      }                            
      void addAttendance() {
            System.out.print("Enter Employee ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            Employee emp = findEmployee(id);
            if (emp == null) {
                  System.out.println("Employee Not Found!");
                  return;
            }
            System.out.print("Enter Date (dd-mm-yyyy) : ");
            String date = sc.nextLine();
            System.out.print("Enter Shift : ");
            String shift = sc.nextLine();
            System.out.print("Enter In Time (HH:mm) : ");
            String inTime = sc.nextLine();
            System.out.print("Enter Out Time (HH:mm) : ");
            String outTime = sc.nextLine();
            System.out.print("Enter Status (Present/Absent) : ");
            String status = sc.nextLine();
            Attendance att = new Attendance(date, shift, inTime, outTime, status);
            emp.addAttendance(att);
            System.out.println("Attendance added successfully");
            System.out.println("-----------------------------------------");                       
      }
      void checkEmployeeReport() {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            Employee emp = findEmployee(id);
            
            if (emp == null) {
                  System.out.println("Employee Not Found!");
                  return;
            }
            int present = 0;
            int absent = 0;
            for (Attendance a : emp.getAttendanceList()) {
                  if (a.getStatus().equalsIgnoreCase("Present"))
                        present++;
                  else
                        absent++;
            }
      
            double finalSalary = emp.getMonthlySalary() * present;
            System.out.println("\n------ Employee Report ------");
            System.out.println("Employee ID : " + emp.getEmployeeID());
            System.out.println("Employee Name : " + emp.getEmployeeName());
            System.out.println("Department : " + emp.getDepartment());
            System.out.println("Monthly Salary : " + emp.getMonthlySalary());
            System.out.println("Present Days : " + present);
            System.out.println("Absent Days : " + absent);
            System.out.println("Final Salary : " + finalSalary);
            System.out.println("-----------------------------------------");
      }

      void viewAllEmployees() {
            if (employeeList.isEmpty()) {
                  System.out.println("No Employees Found.");
                  return;
            }
            System.out.printf("%-6s %-15s %-12s %-8s %-8s %-10s\n",
                        "ID", "Name", "Dept", "Present", "Absent", "Salary");
            for (Employee emp : employeeList) {
                  int present = 0;
                  int absent = 0;
                  for (Attendance a : emp.getAttendanceList()) {
                        if (a.getStatus().equalsIgnoreCase("Present"))
                              present++;
                        else
                              absent++;
                  }
                  double salary = emp.getMonthlySalary() * present;
                  System.out.printf("%-6d %-15s %-12s %-8d %-8d %-10.2f\n",
                              emp.getEmployeeID(), emp.getEmployeeName(), emp.getDepartment(),
                              present, absent, salary);
                  System.out.println();
            }
            System.out.println("-----------------------------------------");
      }

      Employee findEmployee(int id) {
            for (Employee e : employeeList) {
                  if (e.getEmployeeID() == id)
                        return e;
            }
            return null;
      }
      public static void main(String[] args) {
            AttendanceSystem system = new AttendanceSystem();
            Scanner sc = new Scanner(System.in);
            int choice;
            do {
                  System.out.println("=========================================");
                  System.out.println("EMPLOYEE ATTENDANCE MANAGEMENT SYSTEM");
                  System.out.println("=========================================");
                  System.out.println("\n1. Add Employee");
                  System.out.println("2. Add Attendance");
                  System.out.println("3. Check Employee Report");
                  System.out.println("4. View All Employees");
                  System.out.println("5. Exit");
                  System.out.println("-----------------------------------------");
                  System.out.print("\nEnter Choice : ");
                  choice = sc.nextInt();
                  switch (choice) {
                        case 1:
                              system.addEmployee();
                              break;
                        case 2:
                              system.addAttendance();
                              break;
                        case 3:
                              system.checkEmployeeReport();
                              break;
                        case 4:
                              system.viewAllEmployees();
                              break;
                        case 5:
                              System.out.println("Thank You for Using the System \nProgram Terminated");
                              return;
                        default:
                              System.out.println("Your choice is invalid , please try again");
                              break;
                  }
            } while (true);
      }
}