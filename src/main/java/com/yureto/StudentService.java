package com.yureto;

import java.util.LinkedHashMap;
import java.util.Map;

public class StudentService {
    private Map<String, Student> students = new LinkedHashMap<>();

    public void addStudent(String name, int score) {
        students.put(name, new Student(name, score));
    }

    public boolean removeStudent(String name) {
        return students.remove(name) != null;
    }

    public boolean updateScore(String name, int newScore) {
        Student student = students.get(name);
        if (student != null) {
            student.setScore(newScore);
            return true;
        }
        return false;
    }

    public double calculateAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        int totalScore = 0;
        for (Student student : students.values()) {
            totalScore += student.getScore();
        }
        return (double) totalScore / students.size();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("学生が登録されていません。");
        } else {
            for (Student student : students.values()) {
                System.out.println(student.getName() + ": " + student.getScore() + "点") ;
            }
        }
    }
    public boolean hasStudents() {
        return !students.isEmpty();
    }

    public boolean exists(String name) {
        return students.containsKey(name);
    }
}
