package com.student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

   public boolean addStudent(String name, int age, String email) {
    String sql = "INSERT INTO students(name, age, email) VALUES (?, ?, ?)";

    try (
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)
    ) {
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, email);

        ps.executeUpdate();
        return true;

    } catch (Exception e) {

        if (e.getMessage().contains("unique_email")) {
            System.out.println("❌ Email already exists!");
        } else {
            e.printStackTrace();
        }

        return false;
    }
}

    public List<Object[]> getAllStudents() {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Object[]> students = new ArrayList<>();

        try (
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                students.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("email")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean updateStudent(int id, String name, int age, String email) {
        String sql = "UPDATE students SET name = ?, age = ?, email = ? WHERE id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, email);
            ps.setInt(4, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Object[] getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email")
                    };
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}