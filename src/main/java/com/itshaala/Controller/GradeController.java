package com.itshaala.Controller;

import com.itshaala.Model.StudentData;
import com.itshaala.Service.ReportService;

import java.util.Scanner;

public class GradeController {
    private ReportService service = new ReportService();
    private Scanner sc = new Scanner(System.in);

    public void addStudentMarks() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];
        String[] subjects = service.getSubjects();

        System.out.println("\nEnter marks for subjects:");

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print(subjects[i] + ": ");
                int m = sc.nextInt();
                if (m >= 0 && m <= 100) {
                    marks[i] = m;
                    break;
                }
                System.out.println("Invalid marks!");
            }
        }
        sc.nextLine();

        service.addStudent(new StudentData(name, marks));
        System.out.println("✅ Student marks added successfully!");
    }

    public void viewAllStudents() {
        System.out.println("\n=== ALL STUDENTS ===");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "Name", "Math", "Science", "English", "History", "Computer", "Average");

        for (StudentData s : service.getAllStudents()) {
            System.out.printf("%-15s %-10d %-10d %-10d %-10d %-10d %-10.2f\n",
                    s.name, s.marks[0], s.marks[1], s.marks[2],
                    s.marks[3], s.marks[4], s.average());
        }
    }

    public void showAverages() {
        System.out.println("\n=== STUDENT AVERAGES ===");
        for (StudentData s : service.getAllStudents()) {
            System.out.println(s.name + " : Average = " +
                    String.format("%.2f", s.average()) +
                    ", Grade = " + s.grade());
        }
    }
}