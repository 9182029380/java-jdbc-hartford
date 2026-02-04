package org.example.Project;



import java.sql.*;

public class JdbcExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company1";
        String username = "root";
        String password = "root"; // change as per your DB

        try {
            // 1. Get Connection
            Connection connection = DriverManager.getConnection(url, username, password);

            // 2. Create PreparedStatement (Insert)
            String insertSql = "INSERT INTO employee (id, name, salary) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = connection.prepareStatement(insertSql);
            insertStmt.setInt(1, 101);
            insertStmt.setString(2, "Sharath");
            insertStmt.setDouble(3, 75000);
            insertStmt.executeUpdate();

            System.out.println("Record inserted successfully!");

            // 3. Create Statement (Select)
            String selectSql = "SELECT * FROM employee";
            Statement selectStmt = connection.createStatement();
            ResultSet rs = selectStmt.executeQuery(selectSql);

            // 4. Process ResultSet
            System.out.println("Employee Records:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("salary")
                );
            }

            // 5. Close resources
            rs.close();
            selectStmt.close();
            insertStmt.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

