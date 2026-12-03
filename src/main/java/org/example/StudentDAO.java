
package org.example;

import java.util.ArrayList;
import java.sql.*;

public class StudentDAO {

    String url = "jdbc:postgresql://localhost:5432/student_db";
    String username = "postgres";
    String password = "admin123";

    // ADD STUDENT
    public boolean addStudent(String name, int age, String email) {

        String sql = "INSERT INTO students (name, age, email) VALUES (?, ?, ?)";

        try (Connection connect = DriverManager.getConnection(url, username, password);
             PreparedStatement pre = connect.prepareStatement(sql)) {

            pre.setString(1, name);
            pre.setInt(2, age);
            pre.setString(3, email);

            int rows = pre.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
                return true;
            } else {
                System.out.println("Student was not added.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;

        }


    }



    // UPDATE STUDENT
    public boolean updateStudent(int id, String name, int age, String email) {

        String sql = "UPDATE students SET name = ?, age = ?, email = ? WHERE id = ?";

        try (Connection co = DriverManager.getConnection(url, username, password);
             PreparedStatement pre = co.prepareStatement(sql)) {

            pre.setString(1, name);
            pre.setInt(2, age);
            pre.setString(3, email);
            pre.setInt(4, id);

            int rows = pre.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
                return true;
            } else {
                System.out.println("Student not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    // DELETE STUDENT
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection connected = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = connected.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
                return true;
            } else {
                System.out.println("Student not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    // GET ALL STUDENTS
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String email = rs.getString("email");

                Student student = new Student(id, name, age, email);

                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return students;
    }
}
