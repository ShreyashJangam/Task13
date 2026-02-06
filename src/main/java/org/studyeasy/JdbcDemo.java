package org.studyeasy;

import java.sql.*;

public class JdbcDemo {

    static final String URL = "jdbc:mysql://localhost:3306/jdbc_demo";
    static final String USER = "root";
    static final String PASSWORD = "Shreyash@03";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // INSERT
            String insertSQL = "INSERT INTO students(name,email) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);
            ps.setString(1, "Shreyash");
            ps.setString(2, "shreyash@gmail.com");
            ps.executeUpdate();

            // READ
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("email")
                );
            }

            // UPDATE
            String updateSQL = "UPDATE students SET name=? WHERE id=?";
            ps = con.prepareStatement(updateSQL);
            ps.setString(1, "Updated Name");
            ps.setInt(2, 1);
            ps.executeUpdate();

            // DELETE
            String deleteSQL = "DELETE FROM students WHERE id=?";
            ps = con.prepareStatement(deleteSQL);
            ps.setInt(1, 1);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
