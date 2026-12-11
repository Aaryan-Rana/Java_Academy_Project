package com.techforge.jdbc;

import java.sql.*;
import java.math.BigDecimal;

/** DAO class: all SQL operations for the courses table. */
public class CourseDAO {
    public void displayAll() {
        String sql = "SELECT course_id,course_name,fee,course_description,class_name FROM courses ORDER BY course_id";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            System.out.printf("%-12s %-25s %-12s %-30s %-20s%n", "COURSE ID", "COURSE NAME", "FEE","course_description","class_name");
            while (rs.next())
                System.out.printf("%-12d %25s %-12s %-30s %-20s%n", rs.getInt("course_id"), rs.getString("course_name"),
                        rs.getBigDecimal("fee"),rs.getString("course_description"), rs.getString("class_name"));
        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void add(int id, String name, double fee, String description, String className) {
        String sql = "INSERT INTO courses(course_id,course_name,fee,course_description,class_name) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setBigDecimal(3, BigDecimal.valueOf(fee));
            ps.setString(4, description);
            ps.setString(5, className);
            System.out.println(ps.executeUpdate() + " course row(s) inserted.");
        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void updateFee(int id, double fee) {
        String sql = "UPDATE courses SET fee=? WHERE course_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBigDecimal(1, BigDecimal.valueOf(fee));
            ps.setInt(2, id);
            System.out.println(ps.executeUpdate() + " course row(s) updated.");
        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM courses WHERE course_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            System.out.println(ps.executeUpdate() + " course row(s) deleted.");
        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }
}