package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        // Start Spring container
        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class)) {

            // Get StudentService bean from Spring
            StudentService service = context.getBean(StudentService.class);

            // 1. Register three students
            System.out.println("===== REGISTER STUDENTS =====");

            service.registerStudent(
                new Student(101, "Rahul", "rahul@gmail.com", "Java", 21)
            );

            service.registerStudent(
                new Student(102, "Priya", "priya@gmail.com", "Angular", 22)
            );

            service.registerStudent(
                new Student(103, "Arjun", "arjun@gmail.com", "Spring", 20)
            );

            // 2. Display all students
            System.out.println("\n===== ALL STUDENTS =====");
            service.displayStudents();

            // 3. Search existing student
            System.out.println("\n===== SEARCH STUDENT ID 102 =====");
            Student found = service.searchStudent(102);

            if (found != null) {
                System.out.println(found);
            }

            // 4. Search missing student
            System.out.println("\n===== SEARCH STUDENT ID 999 =====");
            service.searchStudent(999);

            // 5. Update student
            System.out.println("\n===== UPDATE STUDENT =====");

            service.updateStudent(
                new Student(102, "Priya", "priya@gmail.com", "Spring Framework", 22)
            );

            service.displayStudents();

            // 6. Delete student
            System.out.println("\n===== DELETE STUDENT ID 103 =====");

            service.deleteStudent(103);

            service.displayStudents();

            // 7. Test invalid input
            System.out.println("\n===== INVALID STUDENT TEST =====");

            try {
                service.registerStudent(
                    new Student(104, "", "test@gmail.com", "Java", 21)
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Validation error: " + e.getMessage());
            }

            System.out.println("\n===== PROGRAM COMPLETED =====");
        }
    }
}