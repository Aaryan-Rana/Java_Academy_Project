package com.techforge.jdbc;

import java.sql.*;

/** DAO class: all SQL operations for the students table. */
public class StudentDAO {
    public void displayAll() {
        String sql = "SELECT student_id,student_name,course_id,Interestedsubject FROM students ORDER BY student_id";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            System.out.printf(
                    "%-12s | %-22s | %-12s | %-25s%n",
                    "STUDENT ID",
                    "STUDENT NAME",
                    "COURSE ID",
                    "INTERESTED SUBJECT");

            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf(
                        "%-12d | %-22s | %-12s | %-25s%n",
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("course_id"),
                        rs.getString("Interestedsubject"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    public void add(int student_id, String student_name, String course_id, String Interestedsubject) {
        String sql = "INSERT INTO students(student_id,full_name,email,age,course,Interestedsubject) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, student_id);
            ps.setString(2, student_name);
            ps.setString(5, course_id);
            ps.setString(5, Interestedsubject);
            System.out.println(ps.executeUpdate() + " student row(s) inserted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void updateCourse(int id, String course) {
        String sql = "UPDATE students SET course=? WHERE student_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, course);
            ps.setInt(2, id);
            int n = ps.executeUpdate();
            System.out.println(n + " student row(s) updated.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            System.out.println(ps.executeUpdate() + " student row(s) deleted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}