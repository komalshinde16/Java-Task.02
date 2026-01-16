package com.itshaala.Service;

import com.itshaala.Model.StudentData;

import java.util.ArrayList;

public class ReportService {

    private ArrayList<StudentData> students = new ArrayList<>();
    private String[] subjects = {"Math", "Science", "English", "History", "Computer"};

    public void addStudent(StudentData s) {
        students.add(s);
    }

    public ArrayList<StudentData> getAllStudents() {
        return students;
    }

    public String[] getSubjects() {
        return subjects;
    }
}

