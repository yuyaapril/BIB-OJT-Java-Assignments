package main.java.Assignment5_Student_Management_System;

import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        while (running) {
            System.out.println("\n==========================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM - Main App  ");
            System.out.println("==========================================");
            System.out.println("1. Add New Student");
            System.out.println("2. Remove Student by ID");
            System.out.println("3. Find Student by ID");
            System.out.println("4. Display All Students");
            System.out.println("5. Calculate Average GPA");
            System.out.println("6. Modify Student GPA/Enrollment");
            System.out.println("7. Exit");
            System.out.println("------------------------------------------");
            System.out.print("Enter your choice (1-7): ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("--- ADD STUDENT ---");
                    System.out.print("Enter Student ID (int): ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter First Name: ");
                    String fname = input.nextLine();
                    System.out.print("Enter Last Name: ");
                    String lname = input.nextLine();
                    System.out.print("Enter GPA (double): ");
                    double gpa = input.nextDouble();
                    Student newStudent = new Student(id, fname, lname, gpa);
                    manager.addStudent(newStudent);
                    break;

                case 2:
                    System.out.print("Enter Student ID to remove: ");
                    int removeId = input.nextInt();
                    manager.removeStudent(removeId);
                    break;

                case 3:
                    System.out.print("Enter Student ID to find: ");
                    int findId = input.nextInt();
                    Student found = manager.findStudent(findId);
                    if (found != null) {
                        System.out.println("Student found: " + found.getStudentFullName());
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    manager.printAllStudents();
                    break;

                case 5:
                    double avg = manager.getAverageGpa();
                    System.out.println("Average GPA of all students: " + avg);
                    break;

                case 6:
                    System.out.print("Enter Student ID to modify: ");
                    int modId = input.nextInt();
                    Student modify = manager.findStudent(modId);
                    if (modify != null) {
                        System.out.print("Enter new GPA: ");
                        double newGpa = input.nextDouble();
                        modify.setGpa(newGpa);
                        System.out.print("Is Enrolled? (true/false): ");
                        boolean enrolled = input.nextBoolean();
                        modify.setIsEnrolled(enrolled);
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        input.close();
    }
}

