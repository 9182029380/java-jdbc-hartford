package org.example.Project.app;



import org.example.Project.dao.EmployeeDAO;
import org.example.Project.model.Employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeApp {

    private static final EmployeeDAO employeeDAO = new EmployeeDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> viewEmployeeById();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> {
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addEmployee() {
        System.out.print("Enter Emp ID: ");
        int empId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter GitHub Link: ");
        String github = scanner.nextLine();

        System.out.print("Enter Project Details: ");
        String projectDetails = scanner.nextLine();

        System.out.print("Enter Status: ");
        String status = scanner.nextLine();

        Employee emp = new Employee(empId, name, email, phone, github, projectDetails, status);
        employeeDAO.addEmployee(emp);
    }

    private static void viewAllEmployees() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        System.out.println("\n--- Employee List ---");
        for (Employee emp : employees) {
            printEmployee(emp);
        }
    }

    private static void viewEmployeeById() {
        System.out.print("Enter Emp ID: ");
        int empId = scanner.nextInt();
        scanner.nextLine();

        Employee emp = employeeDAO.getEmployeeById(empId);
        if (emp != null) {
            printEmployee(emp);
        } else {
            System.out.println("Employee not found!");
        }
    }

    private static void updateEmployee() {
        System.out.print("Enter Emp ID to update: ");
        int empId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter New Phone Number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter New GitHub Link: ");
        String github = scanner.nextLine();

        System.out.print("Enter New Project Details: ");
        String projectDetails = scanner.nextLine();

        System.out.print("Enter New Status: ");
        String status = scanner.nextLine();

        Employee emp = new Employee(empId, name, email, phone, github, projectDetails, status);
        employeeDAO.updateEmployee(emp);
    }

    private static void deleteEmployee() {
        System.out.print("Enter Emp ID to delete: ");
        int empId = scanner.nextInt();
        scanner.nextLine();

        employeeDAO.deleteEmployee(empId);
    }

    private static void printEmployee(Employee emp) {
        System.out.println("--------------------------------");
        System.out.println("Emp ID: " + emp.getEmpId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Email: " + emp.getEmail());
        System.out.println("Phone: " + emp.getPhoneNumber());
        System.out.println("GitHub: " + emp.getGithubLink());
        System.out.println("Project Details: " + emp.getProjectDetails());
        System.out.println("Status: " + emp.getStatus());
    }
}

