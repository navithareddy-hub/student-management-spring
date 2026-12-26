package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Register student
    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) != null) {
            throw new IllegalArgumentException(
                "Student ID already exists!"
            );
        }

        repository.save(student);
        System.out.println("Student registered successfully!");
    }

    // Display all students
    public void displayStudents() {

        List<Student> students = repository.findAll();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student
    public Student searchStudent(int id) {

        Student student = repository.findById(id);

        if (student == null) {
            System.out.println("Student not found!");
        }

        return student;
    }

    // Update student
    public void updateStudent(Student student) {

        validateStudent(student);

        boolean updated = repository.update(student);

        if (updated) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Delete student
    public void deleteStudent(int id) {

        boolean deleted = repository.deleteById(id);

        if (deleted) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Student validation
    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                "Student cannot be null!"
            );
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive!"
            );
        }

        if (student.getFullName() == null ||
            student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty!"
            );
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException(
                "Age must be between 16 and 100!"
            );
        }

        if (student.getCourse() == null ||
            student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Course cannot be empty!"
            );
        }

        if (student.getEmail() == null ||
            !student.getEmail().contains("@")) {
            throw new IllegalArgumentException(
                "Invalid email address!"
            );
        }
    }
}