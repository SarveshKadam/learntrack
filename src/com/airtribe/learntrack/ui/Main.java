package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.Status;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n========== LearnTrack Console UI ==========");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> handleStudentMenu();
                    case 2 -> handleCourseMenu();
                    case 3 -> handleEnrollmentMenu();
                    case 0 -> {
                        exit = true;
                        System.out.println("Exiting LearnTrack. Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Please select 0-3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid numerical menu option.");
            }
        }
    }

    private static void handleStudentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.print("Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    System.out.print("First Name: ");
                    String firstName = scanner.nextLine().trim();
                    System.out.print("Last Name: ");
                    String lastName = scanner.nextLine().trim();
                    System.out.print("Email (leave blank for default): ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Batch: ");
                    String batch = scanner.nextLine().trim();

                    if (email.isEmpty()) {
                        studentService.addStudent(firstName, lastName, batch);
                    } else {
                        studentService.addStudent(firstName, lastName, email, batch);
                    }
                    System.out.println("Student added successfully!");
                }
                case 2 -> {
                    List<Student> students = studentService.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        students.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Student ID: ");
                    long id = Long.parseLong(scanner.nextLine().trim());
                    Student s = studentService.findStudent(id);
                    System.out.println(s);
                }
                case 4 -> {
                    System.out.print("Enter Student ID to deactivate: ");
                    long id = Long.parseLong(scanner.nextLine().trim());
                    studentService.removeStudent(id);
                    System.out.println("Student deactivated successfully.");
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numerical input.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= COURSE MENU =================
    private static void handleCourseMenu() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Change Course Active Status");
        System.out.print("Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    System.out.print("Course Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine().trim();
                    System.out.print("Duration (in weeks): ");
                    int duration = Integer.parseInt(scanner.nextLine().trim());

                    courseService.addNewCourse(name, desc, duration);
                    System.out.println("Course added successfully!");
                }
                case 2 -> {
                    List<Course> courses = courseService.viewAllCourse();
                    if (courses.isEmpty()) {
                        System.out.println("No courses found.");
                    } else {
                        courses.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Course ID: ");
                    long id = Long.parseLong(scanner.nextLine().trim());
                    System.out.print("Activate (true/false): ");
                    boolean status = Boolean.parseBoolean(scanner.nextLine().trim());

                    courseService.updateCourseStatus(id, status);
                    System.out.println("Course status updated.");
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numerical input.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= ENROLLMENT MENU =================
    private static void handleEnrollmentMenu() {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. Update Enrollment Status");
        System.out.print("Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Student ID: ");
                    long studentId = Long.parseLong(scanner.nextLine().trim());
                    // Validate student exists before proceeding
                    studentService.findStudent(studentId);

                    System.out.print("Enter Course ID: ");
                    long courseId = Long.parseLong(scanner.nextLine().trim());
                    // Validate course exists before proceeding
                    courseService.getCourse(courseId);

                    enrollmentService.addEnrollment(studentId, courseId, LocalDate.now());
                    System.out.println("Student enrolled successfully!");
                }
                case 2 -> {
                    System.out.print("Enter Student ID: ");
                    long studentId = Long.parseLong(scanner.nextLine().trim());
                    List<Enrollment> enrollments = enrollmentService.getEnrollmentforStudent(studentId);
                    if (enrollments.isEmpty()) {
                        System.out.println("No enrollments found for this student.");
                    } else {
                        enrollments.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Enrollment ID: ");
                    long enrollmentId = Long.parseLong(scanner.nextLine().trim());
                    System.out.print("Enter Status (ACTIVE, COMPLETED, CANCELLED): ");
                    String statusInput = scanner.nextLine().trim().toUpperCase();

                    Status status = Status.valueOf(statusInput);
                    enrollmentService.updateEnrollmentStatus(enrollmentId, status);
                    System.out.println("Enrollment status updated.");
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid number format or invalid Enum status entered.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}