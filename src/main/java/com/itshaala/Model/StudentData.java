package com.itshaala.Model;

public class StudentData {
    public String name;
    public int[] marks;

    public StudentData(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public double average() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / 5.0;
    }

    public char grade() {
        double avg = average();
        if (avg >= 80) return 'A';
        else if (avg >= 65) return 'B';
        else if (avg >= 50) return 'C';
        else if (avg >= 40) return 'D';
        else return 'F';
    }
}

