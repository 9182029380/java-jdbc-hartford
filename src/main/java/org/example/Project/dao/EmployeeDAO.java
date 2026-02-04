package org.example.Project.dao;
import org.example.Project.model.Employee;
import org.example.Project.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // Create
    public void addEmployee(Employee employee) {
        String sql = "INSERT INTO employee (empid, name, email, phone, github_link, project_details, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getPhoneNumber());
            ps.setString(5, employee.getGithubLink());
            ps.setString(6, employee.getProjectDetails());
            ps.setString(7, employee.getStatus());

            ps.executeUpdate();
            System.out.println("Employee added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read All
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpId(rs.getInt("empid"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhoneNumber(rs.getString("phone"));
                emp.setGithubLink(rs.getString("github_link"));
                emp.setProjectDetails(rs.getString("project_details"));
                emp.setStatus(rs.getString("status"));

                employees.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }

    // Read By ID
    public Employee getEmployeeById(int empId) {
        String sql = "SELECT * FROM employee WHERE empid = ?";
        Employee emp = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee();
                emp.setEmpId(rs.getInt("empid"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhoneNumber(rs.getString("phone"));
                emp.setGithubLink(rs.getString("github_link"));
                emp.setProjectDetails(rs.getString("project_details"));
                emp.setStatus(rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emp;
    }

    // Update
    public void updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET name = ?, email = ?, phone = ?, github_link = ?, " +
                "project_details = ?, status = ? WHERE empid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPhoneNumber());
            ps.setString(4, employee.getGithubLink());
            ps.setString(5, employee.getProjectDetails());
            ps.setString(6, employee.getStatus());
            ps.setInt(7, employee.getEmpId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete
    public void deleteEmployee(int empId) {
        String sql = "DELETE FROM employee WHERE empid = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

