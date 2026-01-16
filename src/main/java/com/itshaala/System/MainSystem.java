package com.itshaala.System;

import com.itshaala.Controller.GradeController;
import java.util.Scanner;


    public class MainSystem {
        public static void main(String[] args) {
            GradeController controller = new GradeController();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
                System.out.println("1. Add Student Marks");
                System.out.println("2. View All Students");
                System.out.println("3. Calculate Averages");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> controller.addStudentMarks();
                    case 2 -> controller.viewAllStudents();
                    case 3 -> controller.showAverages();
                    case 4 -> {
                        System.out.println("Program Closed.");
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }
            }
        }
    }
