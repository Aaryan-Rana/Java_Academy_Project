package com.techforge.jdbc;

import java.sql.Connection;
import java.util.Scanner;

/** Console JDBC CRUD application for classroom demonstrations. */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO students = new StudentDAO();
    private static final CourseDAO courses = new CourseDAO();

    public static void main(String[] args) {
        try (Connection c = DBConnection.getConnection()) {
            System.out.println("Connected to database: " + c.getCatalog());
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            System.out.println("Check MySQL service, database and db.properties.");
            return;
        }
        boolean run = true;
        while (run) {
            System.out.println("\n===== ACADEMY JDBC MENU =====");
            System.out.println("1. Display students\n2. Add student\n3. Update student's course\n4. Delete student");
            System.out.println("5. Display courses\n6. Add course\n7. Update course fee\n8. Delete course\n0. Exit");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> students.displayAll();
                case 2 -> {
                    int student_id = readInt("Student ID: ");
                    String student_name = readText("Full name: ");
                    String course_id = readText("Course: ");
                    String Interestedsubject = readText("Interestedsubject: ");
                    students.add(student_id, student_name, course_id, Interestedsubject);
                }
                case 3 -> {
                    int id = readInt("Student ID: ");
                    String course = readText("New course: ");
                    students.updateCourse(id, course);
                }
                case 4 -> students.delete(readInt("Student ID to delete: "));
                case 5 -> courses.displayAll();
                case 6 -> {
                    int id = readInt("Course ID: ");
                    String name = readText("Course name: ");
                    double fee = readDouble("Fee: ");
                    String course_description = readText("Course description: ");
                    String class_name = readText("Class name: ");
                    courses.add(id, name, fee, course_description, class_name);
                }
                case 7 -> {
                    int id = readInt("Course ID: ");
                    double fee = readDouble("New fee: ");
                    courses.updateFee(id, fee);
                }
                case 8 -> courses.delete(readInt("Course ID to delete: "));
                case 0 -> {
                    run = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid menu choice.");
            }
        }
        sc.close();
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(readText(prompt));
                if (v >= 0 && Double.isFinite(v))
                    return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Enter a valid non-negative number.");
        }
    }
}
