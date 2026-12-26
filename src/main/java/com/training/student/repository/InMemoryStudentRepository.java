package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;

import com.training.student.model.Student;

public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    // Add a student
    @Override
    public void save(Student student) {
        students.add(student);
    }

    // Display all students
    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    // Search student by ID
    @Override
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Update student details
    @Override
    public boolean update(Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == updatedStudent.getId()) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    // Delete student by ID
    @Override
    public boolean deleteById(int id) {
        return students.removeIf(student -> student.getId() == id);
    }
}